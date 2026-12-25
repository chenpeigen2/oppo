package com.coui.appcompat.seekbar.effect;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ConicLightEffectRenderer$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConicLightEffectRenderer f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        ConicLightEffectRenderer conicLightEffectRenderer = this.f$0;
        switch (i) {
            case 0:
                if (!z) {
                    conicLightEffectRenderer.mBaseConicHeight = conicLightEffectRenderer.mShapeToBaseHeight;
                    conicLightEffectRenderer.mBaseConicHeightFalloff = conicLightEffectRenderer.mShapeToBaseHeightFalloff;
                    conicLightEffectRenderer.mConicConeK = conicLightEffectRenderer.mShapeToConeK;
                    conicLightEffectRenderer.mConicSecondConeK = conicLightEffectRenderer.mShapeToSecondConeK;
                    conicLightEffectRenderer.mConicW0 = conicLightEffectRenderer.mShapeToW0;
                    conicLightEffectRenderer.applyParamsToDrawer();
                    conicLightEffectRenderer.checkTransitionEnd();
                    break;
                }
                break;
            default:
                if (!z) {
                    conicLightEffectRenderer.mConicAlpha1 = conicLightEffectRenderer.mAlphaToAlpha1;
                    conicLightEffectRenderer.mConicAlpha2 = conicLightEffectRenderer.mAlphaToAlpha2;
                    conicLightEffectRenderer.applyParamsToDrawer();
                    conicLightEffectRenderer.checkTransitionEnd();
                    break;
                }
                break;
        }
    }
}
