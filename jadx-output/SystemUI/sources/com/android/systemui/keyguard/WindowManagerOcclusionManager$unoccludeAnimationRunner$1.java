package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.os.RemoteException;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.keyguard.WindowManagerOcclusionManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowManagerOcclusionManager$unoccludeAnimationRunner$1 extends IRemoteAnimationRunner.Stub {
    final /* synthetic */ Executor $executor;
    final /* synthetic */ WindowManagerOcclusionManager this$0;
    private ValueAnimator unoccludeAnimator;
    private final Matrix unoccludeMatrix = new Matrix();

    public WindowManagerOcclusionManager$unoccludeAnimationRunner$1(WindowManagerOcclusionManager windowManagerOcclusionManager, Executor executor) {
        this.this$0 = windowManagerOcclusionManager;
        this.$executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishAnimation() {
        try {
            try {
                IRemoteAnimationFinishedCallback unoccludeAnimationFinishedCallback = this.this$0.getUnoccludeAnimationFinishedCallback();
                if (unoccludeAnimationFinishedCallback != null) {
                    unoccludeAnimationFinishedCallback.onAnimationFinished();
                }
            } catch (RemoteException e) {
                Log.e(WindowManagerOcclusionManager.Companion.getTAG(), "Failed to call onAnimationFinished", e);
            }
        } finally {
            this.this$0.getInteractionJankMonitor().end(64);
        }
    }

    public final ValueAnimator getUnoccludeAnimator() {
        return this.unoccludeAnimator;
    }

    public final Matrix getUnoccludeMatrix() {
        return this.unoccludeMatrix;
    }

    public void onAnimationCancelled() {
        WindowManagerOcclusionManager.Companion companion = WindowManagerOcclusionManager.Companion;
        Log.d(companion.getTAG(), "unoccludeAnimationRunner#onAnimationCancelled");
        Executor mainExecutor = this.this$0.getContext().getMainExecutor();
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1 windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1 = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1(0);
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1.this$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor.execute(windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1);
        Log.d(companion.getTAG(), "Unocclude animation cancelled.");
        this.this$0.getInteractionJankMonitor().cancel(64);
    }

    public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        WindowManagerOcclusionManager.Companion companion = WindowManagerOcclusionManager.Companion;
        Log.d(companion.getTAG(), "unoccludeAnimationRunner#onAnimationStart");
        WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
        final WindowManagerOcclusionManager windowManagerOcclusionManager2 = this.this$0;
        windowManagerOcclusionManager.setUnoccludeAnimationFinishedCallback(new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$1
            public void onAnimationFinished() {
                IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2 = iRemoteAnimationFinishedCallback;
                if (iRemoteAnimationFinishedCallback2 != null) {
                    iRemoteAnimationFinishedCallback2.onAnimationFinished();
                }
                windowManagerOcclusionManager2.setUnoccludeAnimationFinishedCallback(null);
            }
        });
        KeyguardOcclusionInteractor keyguardOcclusionInteractor = this.this$0.getKeyguardOcclusionInteractor();
        RemoteAnimationTarget remoteAnimationTarget = (RemoteAnimationTarget) ArraysKt___ArraysKt.firstOrNull(remoteAnimationTargetArr);
        keyguardOcclusionInteractor.setOccludedFromRemoteAnimation(false, remoteAnimationTarget != null ? remoteAnimationTarget.taskInfo : null);
        this.this$0.getInteractionJankMonitor().begin(InteractionJankMonitor.Configuration.Builder.withView(64, ((KeyguardViewController) this.this$0.keyguardViewController.get()).getViewRootImpl().getView()).setTag("UNOCCLUDE"));
        if (remoteAnimationTargetArr.length == 0) {
            Log.w(companion.getTAG(), "No apps provided to unocclude runner; skipping animation and unoccluding.");
            finishAnimation();
            return;
        }
        RemoteAnimationTarget remoteAnimationTarget2 = remoteAnimationTargetArr[0];
        Executor executor = this.$executor;
        WindowManagerOcclusionManager windowManagerOcclusionManager3 = this.this$0;
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2 windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2 = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2();
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2.this$0 = this;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2.$target = remoteAnimationTarget2;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2.this$1 = windowManagerOcclusionManager3;
        VarHandle.storeStoreFence();
        executor.execute(windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2);
    }

    public final void setUnoccludeAnimator(ValueAnimator valueAnimator) {
        this.unoccludeAnimator = valueAnimator;
    }
}
