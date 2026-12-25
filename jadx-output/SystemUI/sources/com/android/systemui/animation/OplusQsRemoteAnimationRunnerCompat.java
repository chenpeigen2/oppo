package com.android.systemui.animation;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.util.Preconditions;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.TransitionUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusQsRemoteAnimationRunnerCompat extends IRemoteAnimationRunner.Stub {
    private static final int LAYER_SIZE = 3;
    private static final String TAG = "OplusQsRemoteAnimationRunnerCompat";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.OplusQsRemoteAnimationRunnerCompat$1, reason: invalid class name */
    class AnonymousClass1 extends RemoteTransitionStub {
        final ArrayMap<IBinder, Runnable> mFinishRunnables = new ArrayMap<>();
        final /* synthetic */ ActivityTransitionAnimator.Controller val$animatorController;
        final /* synthetic */ IRemoteAnimationRunner val$runner;

        public AnonymousClass1(ActivityTransitionAnimator.Controller controller, IRemoteAnimationRunner iRemoteAnimationRunner) {
            this.val$animatorController = controller;
            this.val$runner = iRemoteAnimationRunner;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$startAnimation$0(CounterRotator counterRotator, CounterRotator counterRotator2, TransitionInfo transitionInfo, ArrayMap arrayMap, ActivityTransitionAnimator.Controller controller, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            SurfaceControl shadeSurfaceControl;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Log.i(OplusQsRemoteAnimationRunnerCompat.TAG, "animationFinishedCallback start");
            counterRotator.cleanUp(transaction);
            counterRotator2.cleanUp(transaction);
            transitionInfo.releaseAllSurfaces();
            arrayMap.clear();
            Log.i(OplusQsRemoteAnimationRunnerCompat.TAG, "animationFinishedCallback, end animation");
            if (controller != null) {
                try {
                    if (controller.getShadeSurfaceControl() != null && (shadeSurfaceControl = controller.getShadeSurfaceControl()) != null && shadeSurfaceControl.isValid()) {
                        transaction.setAlpha(shadeSurfaceControl, 0.0f);
                        Log.i(OplusQsRemoteAnimationRunnerCompat.TAG, "animationFinishedCallback, surfacecontrol alpha 0f");
                    }
                } catch (RemoteException e) {
                    Log.e(OplusQsRemoteAnimationRunnerCompat.TAG, "Failed to call app controlled animation finished callback", e);
                    return;
                }
            }
            iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
            Log.i(OplusQsRemoteAnimationRunnerCompat.TAG, "animationFinishedCallback, onTransitionFinished");
        }

        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Runnable runnableRemove;
            Log.i(OplusQsRemoteAnimationRunnerCompat.TAG, "mergeAnimation called, canceling animation");
            synchronized (this.mFinishRunnables) {
                runnableRemove = this.mFinishRunnables.remove(iBinder2);
            }
            transaction.close();
            transitionInfo.releaseAllSurfaces();
            if (runnableRemove == null) {
                return;
            }
            this.val$runner.onAnimationCancelled();
            runnableRemove.run();
            Log.i(OplusQsRemoteAnimationRunnerCompat.TAG, "mergeAnimation runnable run");
        }

        public void onTransitionConsumed(IBinder iBinder, boolean z) {
            Log.i(OplusQsRemoteAnimationRunnerCompat.TAG, "onTransitionConsumed called, canceling animation");
            synchronized (this.mFinishRunnables) {
                this.mFinishRunnables.remove(iBinder);
            }
            this.val$runner.onAnimationCancelled();
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x017a  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x026f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void startAnimation(final android.os.IBinder r25, android.window.TransitionInfo r26, android.view.SurfaceControl.Transaction r27, android.window.IRemoteTransitionFinishedCallback r28) {
            /*
                Method dump skipped, instructions count: 644
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.OplusQsRemoteAnimationRunnerCompat.AnonymousClass1.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.window.IRemoteTransitionFinishedCallback):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAnimationStart$0(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        try {
            iRemoteAnimationFinishedCallback.onAnimationFinished();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to call app controlled animation finished callback", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void resetLauncherAlphaOnDesktopExit(TransitionInfo transitionInfo, TransitionInfo.Change change, ArrayMap<SurfaceControl, SurfaceControl> arrayMap, SurfaceControl.Transaction transaction) {
        Log.i(TAG, "resetLauncherAlphaOnDesktopExit called");
        Preconditions.checkArgument(TransitionUtil.isOpeningMode(change.getMode()));
        for (int size = transitionInfo.getChanges().size() - 1; size >= 0; size--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(size);
            if (arrayMap.containsKey(change2.getLeash()) && change2.getTaskInfo() != null && ((change2.getTaskInfo().isFreeform() || change2.hasFlags(268435456)) && TransitionUtil.isClosingMode(change2.getMode()))) {
                transaction.setAlpha(arrayMap.get(change.getLeash()), 0.0f);
                return;
            }
        }
    }

    public static RemoteTransitionStub wrap(IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller) {
        return new AnonymousClass1(controller, iRemoteAnimationRunner);
    }

    public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        OplusQsRemoteAnimationRunnerCompat$$ExternalSyntheticLambda0 oplusQsRemoteAnimationRunnerCompat$$ExternalSyntheticLambda0 = new OplusQsRemoteAnimationRunnerCompat$$ExternalSyntheticLambda0();
        oplusQsRemoteAnimationRunnerCompat$$ExternalSyntheticLambda0.f$0 = iRemoteAnimationFinishedCallback;
        VarHandle.storeStoreFence();
        onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, oplusQsRemoteAnimationRunnerCompat$$ExternalSyntheticLambda0);
    }

    public abstract void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, Runnable runnable);

    public IRemoteTransition toRemoteTransition() {
        return wrap(this, null);
    }
}
