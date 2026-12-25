package com.oplusos.systemui.common.blurability.platformblur;

import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BlurConfigsProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    Map<Integer, BlurConfig> createBlurConfigs();

    BlurMixConfig createPlatformMixConfig(int i);

    default GradientStrokeLineParams resolveGradientStrokeLineParams(int i) {
        return null;
    }

    default InnerShadowParams resolveInnerShadowParams(int i) {
        return null;
    }
}
