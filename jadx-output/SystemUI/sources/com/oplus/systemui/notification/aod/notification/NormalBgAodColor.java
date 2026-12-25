package com.oplus.systemui.notification.aod.notification;

import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColor;
import com.oplusos.systemui.common.blurability.MixColorWithShader;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.util.ShaderBlendParamHelper;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NormalBgAodColor extends AodColor {
    private BgAodData curr;
    private final BgAodData end;
    private final Set<PlatformBlurDrawable> firstStackCache;
    private final BgAodData start;
    public int state;

    public NormalBgAodColor(int i, BgAodData bgAodData, BgAodData bgAodData2, BgAodData bgAodData3, Set<PlatformBlurDrawable> set) {
        super(i);
        this.state = i;
        this.curr = bgAodData;
        this.start = bgAodData2;
        this.end = bgAodData3;
        this.firstStackCache = set;
    }

    public final BgAodData getColor(float f) {
        boolean z = this.start.getOrigin() instanceof BlurMixConfig.BlurMixMultiWithShader;
        BgAodData bgAodData = this.start;
        if (!z) {
            MixColor mixColor = bgAodData.getMixColor();
            int mode = mixColor.getMode();
            ArgbEvaluatorCompat argbEvaluatorCompat = ArgbEvaluatorCompat.getInstance();
            Integer numValueOf = Integer.valueOf(mixColor.getTopLayerColor());
            Integer numValueOf2 = Integer.valueOf(this.end.getMixColor().getTopLayerColor());
            argbEvaluatorCompat.getClass();
            int iIntValue = ArgbEvaluatorCompat.evaluate(f, numValueOf, numValueOf2).intValue();
            ArgbEvaluatorCompat argbEvaluatorCompat2 = ArgbEvaluatorCompat.getInstance();
            Integer numValueOf3 = Integer.valueOf(mixColor.getBottomLayerColor());
            Integer numValueOf4 = Integer.valueOf(this.end.getMixColor().getBottomLayerColor());
            argbEvaluatorCompat2.getClass();
            return BgAodData.copy$default(bgAodData, 0, new MixColor(mode, iIntValue, ArgbEvaluatorCompat.evaluate(f, numValueOf3, numValueOf4).intValue()), null, 13);
        }
        ShaderBlendParamHelper.INSTANCE.updateMixMultiShaderParams((BlurMixConfig.BlurMixMultiWithShader) bgAodData.getOrigin(), 1.0f);
        BgAodData bgAodData2 = this.start;
        MixColorWithShader foregroundShaderParam = this.start.getBlurMixMultiWithShader().getForegroundShaderParam();
        ArgbEvaluatorCompat argbEvaluatorCompat3 = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf5 = Integer.valueOf(this.start.getBlurMixMultiWithShader().getForegroundShaderParam().getTopLayerColor());
        Integer numValueOf6 = Integer.valueOf(this.end.getBlurMixMultiWithShader().getForegroundShaderParam().getTopLayerColor());
        argbEvaluatorCompat3.getClass();
        int iIntValue2 = ArgbEvaluatorCompat.evaluate(f, numValueOf5, numValueOf6).intValue();
        ArgbEvaluatorCompat argbEvaluatorCompat4 = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf7 = Integer.valueOf(this.start.getBlurMixMultiWithShader().getForegroundShaderParam().getBottomLayerColor());
        Integer numValueOf8 = Integer.valueOf(this.end.getBlurMixMultiWithShader().getForegroundShaderParam().getBottomLayerColor());
        argbEvaluatorCompat4.getClass();
        MixColorWithShader mixColorWithShaderCopy = foregroundShaderParam.copy(foregroundShaderParam.topMode, iIntValue2, foregroundShaderParam.bottomMode, ArgbEvaluatorCompat.evaluate(f, numValueOf7, numValueOf8).intValue());
        MixColorWithShader backgroundShaderParam = this.start.getBlurMixMultiWithShader().getBackgroundShaderParam();
        ArgbEvaluatorCompat argbEvaluatorCompat5 = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf9 = Integer.valueOf(this.start.getBlurMixMultiWithShader().getBackgroundShaderParam().getTopLayerColor());
        Integer numValueOf10 = Integer.valueOf(this.end.getBlurMixMultiWithShader().getBackgroundShaderParam().getTopLayerColor());
        argbEvaluatorCompat5.getClass();
        int iIntValue3 = ArgbEvaluatorCompat.evaluate(f, numValueOf9, numValueOf10).intValue();
        ArgbEvaluatorCompat argbEvaluatorCompat6 = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf11 = Integer.valueOf(this.start.getBlurMixMultiWithShader().getBackgroundShaderParam().getBottomLayerColor());
        Integer numValueOf12 = Integer.valueOf(this.end.getBlurMixMultiWithShader().getBackgroundShaderParam().getBottomLayerColor());
        argbEvaluatorCompat6.getClass();
        return BgAodData.copy$default(bgAodData2, 0, null, new BlurMixConfig.BlurMixMultiWithShader(mixColorWithShaderCopy, backgroundShaderParam.copy(backgroundShaderParam.topMode, iIntValue3, backgroundShaderParam.bottomMode, ArgbEvaluatorCompat.evaluate(f, numValueOf11, numValueOf12).intValue())), 7);
    }

    public final BgAodData getCurr() {
        return this.curr;
    }

    public final BgAodData getEnd() {
        return this.end;
    }

    public final Set<PlatformBlurDrawable> getFirstStackCache() {
        return this.firstStackCache;
    }

    public final BgAodData getStart() {
        return this.start;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodColor
    public int getState() {
        return this.state;
    }

    public final void setCurr(BgAodData bgAodData) {
        this.curr = bgAodData;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodColor
    public void setState(int i) {
        this.state = i;
    }
}
