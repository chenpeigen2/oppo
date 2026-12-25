package com.android.wm.shell.windowdecor;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.windowdecor.FullscreenTaskIndicatorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2 implements DynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenTaskIndicatorManager.SpringDragManager f$0;

    public /* synthetic */ FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        FullscreenTaskIndicatorManager.SpringDragManager springDragManager = this.f$0;
        switch (i) {
            case 0:
                springDragManager.lambda$startDragMaskAlphaAnimation$6(dynamicAnimation, f, f2);
                break;
            case 1:
                springDragManager.lambda$initSpringAnimationOnVertical$3(dynamicAnimation, f, f2);
                break;
            default:
                springDragManager.lambda$initSpringAnimationOnHorizontal$1(dynamicAnimation, f, f2);
                break;
        }
    }
}
