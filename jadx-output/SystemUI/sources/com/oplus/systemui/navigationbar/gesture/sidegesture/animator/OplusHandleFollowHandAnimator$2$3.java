package com.oplus.systemui.navigationbar.gesture.sidegesture.animator;

import androidx.dynamicanimation.animation.DynamicAnimation;
import com.oplus.systemui.navigationbar.gesture.sidegesture.animator.OplusHandleFollowHandAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHandleFollowHandAnimator$2$3 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusHandleFollowHandAnimator this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        OplusHandleFollowHandAnimator oplusHandleFollowHandAnimator = this.this$0;
        if (oplusHandleFollowHandAnimator.isTouchUp) {
            oplusHandleFollowHandAnimator.setCurrentState(OplusHandleFollowHandAnimator.State.STOPPED);
        }
    }
}
