package com.coui.appcompat.animation.touchanimation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIPressAnimatorUnit$$ExternalSyntheticLambda2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ COUIPressAnimatorUnit f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        COUIPressAnimatorUnit cOUIPressAnimatorUnit = this.f$0;
        boolean z2 = COUIPressAnimatorUnit.DEBUG;
        cOUIPressAnimatorUnit.unScheduleAnimation(cOUIDynamicAnimation);
    }
}
