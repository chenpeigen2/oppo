package com.coui.appcompat.animation.touchanimation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIDeformAnimatorUnit$$ExternalSyntheticLambda2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUIDeformAnimatorUnit f$0;

    public /* synthetic */ COUIDeformAnimatorUnit$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        COUIDeformAnimatorUnit cOUIDeformAnimatorUnit = this.f$0;
        switch (i) {
            case 0:
                int i2 = COUIDeformAnimatorUnit.$r8$clinit;
                cOUIDeformAnimatorUnit.unScheduleAnimation(cOUIDynamicAnimation);
                break;
            default:
                int i3 = COUIDeformAnimatorUnit.$r8$clinit;
                cOUIDeformAnimatorUnit.unScheduleAnimation(cOUIDynamicAnimation);
                break;
        }
    }
}
