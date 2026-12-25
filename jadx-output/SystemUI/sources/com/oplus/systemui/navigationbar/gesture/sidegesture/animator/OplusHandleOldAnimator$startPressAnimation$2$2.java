package com.oplus.systemui.navigationbar.gesture.sidegesture.animator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusHandleOldAnimator$startPressAnimation$2$2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ OplusHandleOldAnimator this$0;

    public /* synthetic */ OplusHandleOldAnimator$startPressAnimation$2$2(OplusHandleOldAnimator oplusHandleOldAnimator, int i) {
        this.$r8$classId = i;
        this.this$0 = oplusHandleOldAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                OplusHandleOldAnimator.access$startPressRestoreAnimation(this.this$0);
                break;
            default:
                OplusHandleOldAnimator.access$longPressReset(this.this$0);
                break;
        }
    }
}
