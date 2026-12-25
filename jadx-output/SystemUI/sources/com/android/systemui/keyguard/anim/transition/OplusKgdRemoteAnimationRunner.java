package com.android.systemui.keyguard.anim.transition;

import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.window.TransitionInfo;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.keyguard.KeyguardViewMediator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusKgdRemoteAnimationRunner extends IRemoteAnimationRunner.Stub {
    public static final int $stable = 8;
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKgdRemoteAnimationRunner";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IRemoteAnimationRunner validatingRemoteAnimationRunner(IRemoteAnimationRunner iRemoteAnimationRunner, KeyguardViewMediator keyguardViewMediator, KeyguardViewController keyguardViewController) {
            return new OplusKgdValidatingRemoteAnimationRunner(iRemoteAnimationRunner, keyguardViewMediator, keyguardViewController);
        }
    }

    public static final IRemoteAnimationRunner validatingRemoteAnimationRunner(IRemoteAnimationRunner iRemoteAnimationRunner, KeyguardViewMediator keyguardViewMediator, KeyguardViewController keyguardViewController) {
        return Companion.validatingRemoteAnimationRunner(iRemoteAnimationRunner, keyguardViewMediator, keyguardViewController);
    }

    public void onAnimationStart(TransitionInfo transitionInfo, int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusKgdValidatingRemoteAnimationRunner extends OplusKgdRemoteAnimationRunner {
        public static final int $stable = 8;
        private final KeyguardViewController keyguardViewController;
        private final KeyguardViewMediator keyguardViewMediator;
        private final IRemoteAnimationRunner originRunner;

        public OplusKgdValidatingRemoteAnimationRunner(IRemoteAnimationRunner iRemoteAnimationRunner, KeyguardViewMediator keyguardViewMediator, KeyguardViewController keyguardViewController) {
            this.originRunner = iRemoteAnimationRunner;
            this.keyguardViewMediator = keyguardViewMediator;
            this.keyguardViewController = keyguardViewController;
        }

        public void onAnimationCancelled() {
            this.originRunner.onAnimationCancelled();
        }

        @Override // com.android.systemui.keyguard.anim.transition.OplusKgdRemoteAnimationRunner
        public void onAnimationStart(TransitionInfo transitionInfo, int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (this.keyguardViewController.getViewRootImpl() == null) {
                Log.w(OplusKgdRemoteAnimationRunner.TAG, "Skipping remote animation - view root not ready");
                KeyguardViewMediator keyguardViewMediator = this.keyguardViewMediator;
                if (keyguardViewMediator.mSystemReady) {
                    return;
                }
                keyguardViewMediator.mOplusKeyguardViewMediator.handleAnimationFinished(iRemoteAnimationFinishedCallback);
                return;
            }
            OplusKgdRemoteAnimationRunner oplusKgdRemoteAnimationRunner = this.originRunner;
            if (oplusKgdRemoteAnimationRunner instanceof OplusKgdRemoteAnimationRunner) {
                oplusKgdRemoteAnimationRunner.onAnimationStart(transitionInfo, i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
            } else {
                oplusKgdRemoteAnimationRunner.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
            }
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            this.originRunner.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
        }
    }
}
