package com.coui.appcompat.animation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUISpringDragHelper$$ExternalSyntheticLambda4 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUISpringDragHelper f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        COUISpringDragHelper cOUISpringDragHelper = this.f$0;
        switch (i) {
            case 0:
                int i2 = cOUISpringDragHelper.mStatus;
                if ((i2 & 1) != 0) {
                    cOUISpringDragHelper.onStateChange(i2 & (-2));
                    break;
                }
                break;
            default:
                int i3 = cOUISpringDragHelper.mStatus;
                if ((i3 & 2) != 0) {
                    cOUISpringDragHelper.onStateChange(i3 & (-3));
                    break;
                }
                break;
        }
    }
}
