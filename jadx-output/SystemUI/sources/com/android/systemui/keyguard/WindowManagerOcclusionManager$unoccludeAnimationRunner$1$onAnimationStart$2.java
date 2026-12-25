package com.android.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.Log;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.app.animation.Interpolators;
import com.android.keyguard.KeyguardViewController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2 implements Runnable {
    public /* synthetic */ RemoteAnimationTarget $target;
    public /* synthetic */ WindowManagerOcclusionManager$unoccludeAnimationRunner$1 this$0;
    public /* synthetic */ WindowManagerOcclusionManager this$1;

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator unoccludeAnimator = this.this$0.getUnoccludeAnimator();
        if (unoccludeAnimator != null) {
            unoccludeAnimator.cancel();
        }
        if (!this.$target.leash.isValid()) {
            Log.w(WindowManagerOcclusionManager.Companion.getTAG(), "Unocclude animation skipped: leash is invalid.");
            this.this$0.finishAnimation();
            return;
        }
        SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((KeyguardViewController) this.this$1.getKeyguardViewController().get()).getViewRootImpl().getView());
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1 windowManagerOcclusionManager$unoccludeAnimationRunner$1 = this.this$0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        RemoteAnimationTarget remoteAnimationTarget = this.$target;
        final WindowManagerOcclusionManager$unoccludeAnimationRunner$1 windowManagerOcclusionManager$unoccludeAnimationRunner$12 = this.this$0;
        WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$1;
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.TOUCH_RESPONSE);
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1 windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1 = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1();
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1.$target = remoteAnimationTarget;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1.this$0 = windowManagerOcclusionManager$unoccludeAnimationRunner$12;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1.this$1 = windowManagerOcclusionManager;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1.$applier = syncRtSurfaceTransactionApplier;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                windowManagerOcclusionManager$unoccludeAnimationRunner$12.finishAnimation();
                windowManagerOcclusionManager$unoccludeAnimationRunner$12.setUnoccludeAnimator(null);
            }
        });
        valueAnimatorOfFloat.start();
        windowManagerOcclusionManager$unoccludeAnimationRunner$1.setUnoccludeAnimator(valueAnimatorOfFloat);
    }
}
