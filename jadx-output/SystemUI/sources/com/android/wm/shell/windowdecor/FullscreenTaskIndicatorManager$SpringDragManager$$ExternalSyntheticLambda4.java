package com.android.wm.shell.windowdecor;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.windowdecor.FullscreenTaskIndicatorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4 implements DynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenTaskIndicatorManager.SpringDragManager f$0;

    public /* synthetic */ FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        FullscreenTaskIndicatorManager.SpringDragManager springDragManager = this.f$0;
        switch (i) {
            case 0:
                springDragManager.lambda$initSpringAnimationOnVertical$4(dynamicAnimation, z, f, f2);
                break;
            default:
                springDragManager.lambda$initSpringAnimationOnHorizontal$2(dynamicAnimation, z, f, f2);
                break;
        }
    }
}
