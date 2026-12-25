package com.android.wm.shell.back;

import android.annotation.NonNull;
import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.IOnBackInvokedCallback;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BackAnimationRunner {
    private static final int NO_CUJ = -1;
    private static final String TAG = "ShellBackPreview";
    private boolean mAnimationCancelled;
    private RemoteAnimationTarget[] mApps;
    private final IOnBackInvokedCallback mCallback;
    private final Context mContext;
    private final int mCujType;
    private Runnable mFinishedCallback;

    @ShellMainThread
    private final Handler mHandler;
    private RemoteAnimationFinishedStub mRemoteCallback;
    private final IRemoteAnimationRunner mRunner;
    private boolean mWaitingAnimation;

    public BackAnimationRunner(@NonNull IOnBackInvokedCallback iOnBackInvokedCallback, @NonNull IRemoteAnimationRunner iRemoteAnimationRunner, @NonNull Context context, int i, @ShellMainThread Handler handler) {
        this.mCallback = iOnBackInvokedCallback;
        this.mRunner = iRemoteAnimationRunner;
        this.mCujType = i;
        this.mContext = context;
        this.mHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAnimationFinish$0(RemoteAnimationFinishedStub remoteAnimationFinishedStub) {
        RemoteAnimationFinishedStub remoteAnimationFinishedStub2 = this.mRemoteCallback;
        if (remoteAnimationFinishedStub2 != null && remoteAnimationFinishedStub != remoteAnimationFinishedStub2) {
            Log.w(TAG, "onAnimationFinish return mRemoteCallback: " + this.mRemoteCallback + ", finished: " + remoteAnimationFinishedStub + ", mRemoteCallback: " + this.mRemoteCallback);
            return;
        }
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.mApps;
        if (remoteAnimationTargetArr == null || this.mFinishedCallback == null) {
            Log.w(TAG, "onAnimationFinish return as already called");
            return;
        }
        if (shouldMonitorCUJ(remoteAnimationTargetArr)) {
            InteractionJankMonitor.getInstance().end(this.mCujType);
        }
        this.mFinishedCallback.run();
        for (int length = this.mApps.length - 1; length >= 0; length--) {
            SurfaceControl surfaceControl = this.mApps[length].leash;
            if (surfaceControl != null && surfaceControl.isValid()) {
                surfaceControl.release();
            }
        }
        this.mApps = null;
        this.mFinishedCallback = null;
        this.mRemoteCallback = null;
    }

    public void cancelAnimation() {
        this.mWaitingAnimation = false;
        this.mAnimationCancelled = true;
    }

    public void finishTransition(RemoteAnimationFinishedStub remoteAnimationFinishedStub) {
        onAnimationFinish(remoteAnimationFinishedStub);
    }

    public IOnBackInvokedCallback getCallback() {
        return this.mCallback;
    }

    public RemoteAnimationFinishedStub getRemoteCallback() {
        return this.mRemoteCallback;
    }

    public IRemoteAnimationRunner getRunner() {
        return this.mRunner;
    }

    public boolean isAnimationCancelled() {
        return this.mAnimationCancelled;
    }

    public boolean isWaitingAnimation() {
        return this.mWaitingAnimation;
    }

    public void onAnimationCancelled() {
        if (getRunner() == null || this.mApps == null) {
            return;
        }
        try {
            getRunner().onAnimationCancelled();
            Log.d(TAG, "onAnimationCancelled!");
        } catch (RemoteException e) {
            Log.w(TAG, "Failed call onAnimationCancelled", e);
        }
    }

    public void onAnimationFinish(RemoteAnimationFinishedStub remoteAnimationFinishedStub) {
        Handler handler = this.mHandler;
        BackAnimationRunner$$ExternalSyntheticLambda0 backAnimationRunner$$ExternalSyntheticLambda0 = new BackAnimationRunner$$ExternalSyntheticLambda0();
        backAnimationRunner$$ExternalSyntheticLambda0.f$0 = this;
        backAnimationRunner$$ExternalSyntheticLambda0.f$1 = remoteAnimationFinishedStub;
        VarHandle.storeStoreFence();
        handler.post(backAnimationRunner$$ExternalSyntheticLambda0);
    }

    public void removeFinishedCallback() {
        if (this.mFinishedCallback != null) {
            this.mFinishedCallback = null;
            Log.w(TAG, "removeFinishedCallback");
        }
    }

    public void resetWaitingAnimation() {
        this.mWaitingAnimation = false;
    }

    @VisibleForTesting
    public boolean shouldMonitorCUJ(RemoteAnimationTarget[] remoteAnimationTargetArr) {
        return remoteAnimationTargetArr.length > 0 && this.mCujType != -1;
    }

    public void startAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, Runnable runnable) {
        RemoteAnimationFinishedStub remoteAnimationFinishedStub = this.mRemoteCallback;
        if (remoteAnimationFinishedStub != null) {
            remoteAnimationFinishedStub.abandon();
            this.mRemoteCallback = null;
        }
        this.mRemoteCallback = new RemoteAnimationFinishedStub(0, this);
        this.mFinishedCallback = runnable;
        this.mApps = remoteAnimationTargetArr;
        this.mWaitingAnimation = false;
        if (shouldMonitorCUJ(remoteAnimationTargetArr)) {
            InteractionJankMonitor.getInstance().begin(remoteAnimationTargetArr[0].leash, this.mContext, this.mHandler, this.mCujType);
        }
        try {
            getRunner().onAnimationStart(-1, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, this.mRemoteCallback);
        } catch (Exception e) {
            Log.w(TAG, "Failed call onAnimationStart", e);
        }
    }

    public void startGesture() {
        this.mWaitingAnimation = true;
        this.mAnimationCancelled = false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class RemoteAnimationFinishedStub extends IRemoteAnimationFinishedCallback.Stub {
        private boolean mAbandoned;
        private final WeakReference<BackAnimationRunner> mRunnerRef;

        private RemoteAnimationFinishedStub(BackAnimationRunner backAnimationRunner) {
            this.mRunnerRef = new WeakReference<>(backAnimationRunner);
        }

        public void abandon() {
            synchronized (this) {
                try {
                    this.mAbandoned = true;
                    BackAnimationRunner backAnimationRunner = this.mRunnerRef.get();
                    if (backAnimationRunner == null) {
                        return;
                    }
                    if (backAnimationRunner.shouldMonitorCUJ(backAnimationRunner.mApps)) {
                        InteractionJankMonitor.getInstance().end(backAnimationRunner.mCujType);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void onAnimationFinished() {
            synchronized (this) {
                try {
                    if (this.mAbandoned) {
                        Log.w(BackAnimationRunner.TAG, "onAnimationFinished return as abandoned, this:" + this);
                        return;
                    }
                    BackAnimationRunner backAnimationRunner = this.mRunnerRef.get();
                    if (backAnimationRunner != null) {
                        backAnimationRunner.onAnimationFinish(this);
                        return;
                    }
                    Log.w(BackAnimationRunner.TAG, "onAnimationFinished return as runner is null, this:" + this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ RemoteAnimationFinishedStub(int i, BackAnimationRunner backAnimationRunner) {
            this(backAnimationRunner);
        }
    }

    public BackAnimationRunner(@NonNull IOnBackInvokedCallback iOnBackInvokedCallback, @NonNull IRemoteAnimationRunner iRemoteAnimationRunner, @NonNull Context context, @ShellMainThread Handler handler) {
        this(iOnBackInvokedCallback, iRemoteAnimationRunner, context, -1, handler);
    }

    @Deprecated
    public BackAnimationRunner(@NonNull IOnBackInvokedCallback iOnBackInvokedCallback, @NonNull IRemoteAnimationRunner iRemoteAnimationRunner, @NonNull Context context) {
        this(iOnBackInvokedCallback, iRemoteAnimationRunner, context, -1, context.getMainThreadHandler());
    }
}
