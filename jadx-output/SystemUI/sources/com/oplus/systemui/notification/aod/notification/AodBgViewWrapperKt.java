package com.oplus.systemui.notification.aod.notification;

import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColor;
import com.oplusos.systemui.common.blurability.MixColorWithShader;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.util.ShaderBlendParamHelper;
import java.util.Set;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AodBgViewWrapperKt {
    public static final NormalBgAodColor access$createBgAodColor(BgAodData bgAodData, Pair pair, int i, Set set) {
        return new NormalBgAodColor(2, bgAodData, bgAodData, BgAodData.copy$default(bgAodData, i, new MixColor(bgAodData.getMixColor().getMode(), ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue()), new BlurMixConfig.BlurMixMultiWithShader(new MixColorWithShader(5, ((Number) pair.getFirst()).intValue(), 4, ((Number) pair.getSecond()).intValue()), MixColorWithShader.Companion.getEMPTY()), 4), set);
    }

    public static final BgAodData access$readBgAodData(PlatformBlurDrawable platformBlurDrawable, int i) {
        BlurMixConfig currentBlurMixConfig = platformBlurDrawable.getCurrentBlurMixConfig();
        if (currentBlurMixConfig instanceof BlurMixConfig.BlurMixSingle) {
            return new BgAodData(i, ((BlurMixConfig.BlurMixSingle) currentBlurMixConfig).getMixColor(), currentBlurMixConfig);
        }
        if (currentBlurMixConfig instanceof BlurMixConfig.BlurMixMulti) {
            return new BgAodData(i, ((BlurMixConfig.BlurMixMulti) currentBlurMixConfig).getForegroundMixColor(), currentBlurMixConfig);
        }
        if (!(currentBlurMixConfig instanceof BlurMixConfig.BlurMixMultiWithShader)) {
            return AodBgConstants.INSTANCE.getEMPTY();
        }
        BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader = (BlurMixConfig.BlurMixMultiWithShader) currentBlurMixConfig;
        ShaderBlendParamHelper.INSTANCE.updateMixMultiShaderParams(blurMixMultiWithShader, 1.0f);
        return new BgAodData(i, MixColor.Companion.getEMPTY(), currentBlurMixConfig, BlurMixConfig.BlurMixMultiWithShader.copy$default(blurMixMultiWithShader, null, null, 31));
    }

    public static final void writeBgAodData(PlatformBlurDrawable platformBlurDrawable, BgAodData bgAodData) {
        BlurMixConfig origin = bgAodData.getOrigin();
        if (origin instanceof BlurMixConfig.BlurMixSingle) {
            BlurMixConfig.BlurMixSingle blurMixSingleCopy = ((BlurMixConfig.BlurMixSingle) origin).copy(bgAodData.getMixColor());
            PlatformBlurDrawable.Companion companion = PlatformBlurDrawable.Companion;
            platformBlurDrawable.changeBlurColor(blurMixSingleCopy, false);
        } else {
            if (origin instanceof BlurMixConfig.BlurMixMulti) {
                BlurMixConfig.BlurMixMulti blurMixMulti = (BlurMixConfig.BlurMixMulti) origin;
                BlurMixConfig.BlurMixMulti blurMixMultiCopy = blurMixMulti.copy(bgAodData.getMixColor(), blurMixMulti.backgroundMixColor);
                PlatformBlurDrawable.Companion companion2 = PlatformBlurDrawable.Companion;
                platformBlurDrawable.changeBlurColor(blurMixMultiCopy, false);
                return;
            }
            if (!(origin instanceof BlurMixConfig.BlurMixMultiWithShader)) {
                AodBgConstants.INSTANCE.getEMPTY();
                return;
            }
            BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader = bgAodData.getBlurMixMultiWithShader();
            PlatformBlurDrawable.Companion companion3 = PlatformBlurDrawable.Companion;
            platformBlurDrawable.changeBlurColor(blurMixMultiWithShader, false);
        }
    }
}
