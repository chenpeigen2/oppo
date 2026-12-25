package com.android.systemui.keyguard;

import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.keyguard.KeyguardViewController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1 implements Runnable {
    public /* synthetic */ IRemoteAnimationFinishedCallback $finishedCallback;
    public /* synthetic */ RemoteAnimationTarget $target;
    public /* synthetic */ WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1 this$0;
    public /* synthetic */ WindowManagerOcclusionManager this$1;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.$target.leash.isValid()) {
            Log.w(WindowManagerOcclusionManager.Companion.getTAG(), "Occlude by dream animation skipped: leash is invalid.");
            this.this$0.finishAnimation(this.$finishedCallback, 64);
            return;
        }
        SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((KeyguardViewController) this.this$1.getKeyguardViewController().get()).getViewRootImpl().getView());
        WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1 windowManagerOcclusionManager$occludeByDreamAnimationRunner$1 = this.this$0;
        RemoteAnimationTarget remoteAnimationTarget = this.$target;
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.$finishedCallback;
        WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1$$ExternalSyntheticLambda0 windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1$$ExternalSyntheticLambda0 = new WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1$$ExternalSyntheticLambda0();
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1$$ExternalSyntheticLambda0.f$0 = windowManagerOcclusionManager$occludeByDreamAnimationRunner$1;
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1$$ExternalSyntheticLambda0.f$1 = iRemoteAnimationFinishedCallback;
        VarHandle.storeStoreFence();
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1.startDreamFadeInAnimation(remoteAnimationTarget, syncRtSurfaceTransactionApplier, windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1$$ExternalSyntheticLambda0);
    }
}
