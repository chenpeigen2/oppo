package com.coui.appcompat.lockview;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LightEffectHelper$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LightEffectHelper f$0;

    public /* synthetic */ LightEffectHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        LightEffectHelper lightEffectHelper = this.f$0;
        switch (i) {
            case 0:
                lightEffectHelper.lambda$ensureLightEffectAnimator$0(cOUIDynamicAnimation, f, f2);
                break;
            default:
                lightEffectHelper.lambda$ensureLightEffectAnimator$1(cOUIDynamicAnimation, f, f2);
                break;
        }
    }
}
