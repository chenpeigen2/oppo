package com.coui.appcompat.seekbar.effect;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ConicLightEffectRenderer$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConicLightEffectRenderer f$0;

    public /* synthetic */ ConicLightEffectRenderer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        ConicLightEffectRenderer conicLightEffectRenderer = this.f$0;
        switch (i) {
            case 0:
                ConicLightEffectRenderer.$r8$lambda$j8_3buPSUiXtgoDnzYC4Q2lbUjs(conicLightEffectRenderer, f);
                break;
            default:
                ConicLightEffectRenderer.m8925$r8$lambda$rybb_OcDvlIyrLqfhchvEA77w4(conicLightEffectRenderer, f);
                break;
        }
    }
}
