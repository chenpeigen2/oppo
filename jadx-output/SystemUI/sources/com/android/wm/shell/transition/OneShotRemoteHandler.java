package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import com.oplus.splitscreen.SplitToggleHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OneShotRemoteHandler implements Transitions.TransitionHandler {
    private final ShellExecutor mMainExecutor;
    private RemoteTransition mRemote;
    private IBinder mTransition = null;
    private final TransitionLeashManager mTransitionLeashManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.transition.OneShotRemoteHandler$1, reason: invalid class name */
    class AnonymousClass1 extends IRemoteTransitionFinishedCallback.Stub {
        final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
        final /* synthetic */ TransitionInfo val$info;
        final /* synthetic */ SurfaceControl.Transaction val$startT;

        public AnonymousClass1(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.val$info = transitionInfo;
            this.val$startT = transaction;
            this.val$finishCallback = transitionFinishCallback;
        }

        public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -705170416625176567L, 4L, String.valueOf(OneShotRemoteHandler.this.mRemote), Long.valueOf(this.val$info.getDebugId()));
            }
            this.val$startT.clear();
            ShellExecutor shellExecutor = OneShotRemoteHandler.this.mMainExecutor;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
            OneShotRemoteHandler$1$$ExternalSyntheticLambda0 oneShotRemoteHandler$1$$ExternalSyntheticLambda0 = new OneShotRemoteHandler$1$$ExternalSyntheticLambda0();
            oneShotRemoteHandler$1$$ExternalSyntheticLambda0.f$0 = transitionFinishCallback;
            oneShotRemoteHandler$1$$ExternalSyntheticLambda0.f$1 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneShotRemoteHandler$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.transition.OneShotRemoteHandler$2, reason: invalid class name */
    class AnonymousClass2 extends IRemoteTransitionFinishedCallback.Stub {
        final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
        final /* synthetic */ SurfaceControl.Transaction val$finishTransaction;
        final /* synthetic */ TransitionInfo val$info;
        final /* synthetic */ IBinder.DeathRecipient val$remoteDied;

        public AnonymousClass2(TransitionInfo transitionInfo, IBinder.DeathRecipient deathRecipient, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.val$info = transitionInfo;
            this.val$remoteDied = deathRecipient;
            this.val$finishTransaction = transaction;
            this.val$finishCallback = transitionFinishCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTransitionFinished$0(Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
            OneShotRemoteHandler.this.mRemote = null;
        }

        public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1920116838089606609L, 4L, String.valueOf(OneShotRemoteHandler.this.mRemote), Long.valueOf(this.val$info.getDebugId()));
            }
            if (OneShotRemoteHandler.this.mRemote.asBinder() != null) {
                OneShotRemoteHandler.this.mRemote.asBinder().unlinkToDeath(this.val$remoteDied, 0);
            }
            SurfaceControl.Transaction transaction2 = this.val$finishTransaction;
            if (transaction2 != null && transaction != null) {
                transaction2.merge(transaction);
            }
            SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
            OneShotRemoteHandler.this.mTransition;
            splitToggleHelper.getClass();
            ShellExecutor shellExecutor = OneShotRemoteHandler.this.mMainExecutor;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
            OneShotRemoteHandler$2$$ExternalSyntheticLambda0 oneShotRemoteHandler$2$$ExternalSyntheticLambda0 = new OneShotRemoteHandler$2$$ExternalSyntheticLambda0();
            oneShotRemoteHandler$2$$ExternalSyntheticLambda0.f$0 = this;
            oneShotRemoteHandler$2$$ExternalSyntheticLambda0.f$1 = transitionFinishCallback;
            oneShotRemoteHandler$2$$ExternalSyntheticLambda0.f$2 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneShotRemoteHandler$2$$ExternalSyntheticLambda0);
        }
    }

    public OneShotRemoteHandler(@NonNull ShellExecutor shellExecutor, @NonNull TransitionLeashManager transitionLeashManager, @NonNull RemoteTransition remoteTransition) {
        this.mMainExecutor = shellExecutor;
        this.mTransitionLeashManager = transitionLeashManager;
        this.mRemote = remoteTransition;
    }

    private IBinder.DeathRecipient createDeathRecipient(Transitions.TransitionFinishCallback transitionFinishCallback) {
        OneShotRemoteHandler$$ExternalSyntheticLambda0 oneShotRemoteHandler$$ExternalSyntheticLambda0 = new OneShotRemoteHandler$$ExternalSyntheticLambda0();
        oneShotRemoteHandler$$ExternalSyntheticLambda0.f$0 = this;
        oneShotRemoteHandler$$ExternalSyntheticLambda0.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        return oneShotRemoteHandler$$ExternalSyntheticLambda0;
    }

    private IRemoteTransitionFinishedCallback createFinishedCallback(@NonNull TransitionInfo transitionInfo, @Nullable SurfaceControl.Transaction transaction, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull IBinder.DeathRecipient deathRecipient) {
        return new AnonymousClass2(transitionInfo, deathRecipient, transaction, transitionFinishCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createDeathRecipient$2(Transitions.TransitionFinishCallback transitionFinishCallback) {
        Log.e("ShellTransitions", "Remote transition died, finishing");
        ShellExecutor shellExecutor = this.mMainExecutor;
        OneShotRemoteHandler$$ExternalSyntheticLambda1 oneShotRemoteHandler$$ExternalSyntheticLambda1 = new OneShotRemoteHandler$$ExternalSyntheticLambda1();
        oneShotRemoteHandler$$ExternalSyntheticLambda1.f$0 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        shellExecutor.execute(oneShotRemoteHandler$$ExternalSyntheticLambda1);
    }

    private /* synthetic */ void lambda$takeOverAnimation$0(Transitions.TransitionFinishCallback transitionFinishCallback, IBinder iBinder, WindowContainerTransaction windowContainerTransaction) {
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        this.mTransitionLeashManager.cleanUp(iBinder);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    @Nullable
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
        RemoteTransition remoteTransition = transitionRequestInfo.getRemoteTransition();
        if (remoteTransition == null || remoteTransition.getRemoteTransition() != this.mRemote.getRemoteTransition()) {
            return null;
        }
        this.mTransition = iBinder;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7971331547267873781L, 0L, String.valueOf(iBinder), String.valueOf(remoteTransition));
        }
        return new WindowContainerTransaction();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8058552917378778392L, 4L, String.valueOf(this.mRemote), Long.valueOf(transitionInfo.getDebugId()));
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(transitionInfo, transaction, transitionFinishCallback);
        try {
            SurfaceControl.Transaction transactionCopyIfLocal = RemoteTransitionHandler.copyIfLocal(transaction, this.mRemote.getRemoteTransition());
            if (transactionCopyIfLocal != transaction) {
                transitionInfo = transitionInfo.localRemoteCopy();
            }
            this.mRemote.getRemoteTransition().mergeAnimation(iBinder, transitionInfo, transactionCopyIfLocal, iBinder2, anonymousClass1);
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error merging remote transition.", e);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        try {
            RemoteTransition remoteTransition = this.mRemote;
            if (remoteTransition == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1862910714116424456L, 0L, null);
                }
            } else {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3477481236100005912L, 0L, String.valueOf(remoteTransition));
                }
                this.mRemote.getRemoteTransition().onTransitionConsumed(iBinder, z);
            }
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error calling onTransitionConsumed()", e);
        }
    }

    public void setTransition(@NonNull IBinder iBinder) {
        this.mTransition = iBinder;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (this.mTransition != iBinder) {
            return false;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4224371256409735028L, 4L, String.valueOf(this.mRemote), Long.valueOf(transitionInfo.getDebugId()));
        }
        IBinder.DeathRecipient deathRecipientCreateDeathRecipient = createDeathRecipient(transitionFinishCallback);
        IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallbackCreateFinishedCallback = createFinishedCallback(transitionInfo, transaction2, transitionFinishCallback, deathRecipientCreateDeathRecipient);
        Transitions.setRunningRemoteTransitionDelegate(iBinder);
        try {
            if (this.mRemote.asBinder() != null) {
                this.mRemote.asBinder().linkToDeath(deathRecipientCreateDeathRecipient, 0);
            }
            SurfaceControl.Transaction transactionCopyIfLocal = RemoteTransitionHandler.copyIfLocal(transaction, this.mRemote.getRemoteTransition());
            if (transactionCopyIfLocal != transaction) {
                transitionInfo = transitionInfo.localRemoteCopy();
            }
            this.mRemote.getRemoteTransition().startAnimation(iBinder, transitionInfo, transactionCopyIfLocal, iRemoteTransitionFinishedCallbackCreateFinishedCallback);
            transaction.clear();
            return true;
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error running remote transition.", e);
            if (this.mRemote.asBinder() != null) {
                this.mRemote.asBinder().unlinkToDeath(deathRecipientCreateDeathRecipient, 0);
            }
            transaction2.merge(transaction);
            transitionFinishCallback.onTransitionFinished(null);
            this.mRemote = null;
            return true;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean takeOverAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull WindowAnimationState[] windowAnimationStateArr) throws RemoteException {
        if (this.mTransition != iBinder) {
            return false;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1449980378740176196L, 4L, String.valueOf(this.mRemote), Long.valueOf(transitionInfo.getDebugId()));
        }
        IBinder.DeathRecipient deathRecipientCreateDeathRecipient = createDeathRecipient(transitionFinishCallback);
        Transitions.setRunningRemoteTransitionDelegate(iBinder);
        try {
            if (this.mRemote.asBinder() != null) {
                this.mRemote.asBinder().linkToDeath(deathRecipientCreateDeathRecipient, 0);
            }
            SurfaceControl.Transaction transactionCopyIfLocal = RemoteTransitionHandler.copyIfLocal(transaction, this.mRemote.getRemoteTransition());
            this.mRemote.getRemoteTransition().takeOverAnimation(iBinder, transactionCopyIfLocal == transaction ? transitionInfo : transitionInfo.localRemoteCopy(), transactionCopyIfLocal, createFinishedCallback(transitionInfo, null, transitionFinishCallback, deathRecipientCreateDeathRecipient), windowAnimationStateArr);
            transaction.clear();
            return true;
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error running remote transition takeover.", e);
            if (this.mRemote.asBinder() != null) {
                this.mRemote.asBinder().unlinkToDeath(deathRecipientCreateDeathRecipient, 0);
            }
            transitionFinishCallback.onTransitionFinished(null);
            this.mRemote = null;
            return false;
        }
    }

    public String toString() {
        return "OneShotRemoteHandler:" + this.mRemote.getDebugName() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + this.mRemote.getRemoteTransition();
    }
}
