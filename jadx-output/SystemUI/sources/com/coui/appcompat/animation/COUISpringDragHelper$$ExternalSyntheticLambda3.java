package com.coui.appcompat.animation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUISpringDragHelper$$ExternalSyntheticLambda3 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUISpringDragHelper f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        COUISpringDragHelper cOUISpringDragHelper = this.f$0;
        switch (i) {
            case 0:
                if (f != cOUISpringDragHelper.mCurX) {
                    cOUISpringDragHelper.mCurX = f;
                    cOUISpringDragHelper.mSpringChangeObserver.onSizeChange(f, cOUISpringDragHelper.mCurY);
                }
                int i2 = cOUISpringDragHelper.mStatus;
                if ((i2 & 1) == 0) {
                    cOUISpringDragHelper.onStateChange(i2 | 1);
                    break;
                }
                break;
            default:
                if (f != cOUISpringDragHelper.mCurY) {
                    cOUISpringDragHelper.mCurY = f;
                    cOUISpringDragHelper.mSpringChangeObserver.onSizeChange(cOUISpringDragHelper.mCurX, f);
                }
                int i3 = cOUISpringDragHelper.mStatus;
                if ((i3 & 2) == 0) {
                    cOUISpringDragHelper.onStateChange(i3 | 2);
                    break;
                }
                break;
        }
    }
}
