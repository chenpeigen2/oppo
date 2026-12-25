package com.coui.appcompat.animation.touchanimation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIRubberAnimatorUnit$$ExternalSyntheticLambda2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUIRubberAnimatorUnit f$0;

    public /* synthetic */ COUIRubberAnimatorUnit$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        COUIRubberAnimatorUnit cOUIRubberAnimatorUnit = this.f$0;
        switch (i) {
            case 0:
                boolean z2 = COUIRubberAnimatorUnit.DEBUG;
                cOUIRubberAnimatorUnit.unScheduleAnimation(cOUIDynamicAnimation);
                break;
            default:
                boolean z3 = COUIRubberAnimatorUnit.DEBUG;
                cOUIRubberAnimatorUnit.unScheduleAnimation(cOUIDynamicAnimation);
                break;
        }
    }
}
