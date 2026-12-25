package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransition;
import android.window.TransitionFilter;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.qs.external.TileLifecycleManager$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.transition.SharedReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionUtils;
import com.oplus.uifirst.OplusUIFirstManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class RemoteTransitionHandler implements Transitions.TransitionHandler {
    private static final String TAG = "RemoteTransitionHandler";
    private IBinder mLastFinishedRemote;
    private final ShellExecutor mMainExecutor;
    private RecentsTransitionHandler mRecentsTransitionHandler;
    private final TransitionLeashManager mTransitionLeashManager;
    private final ArrayMap<IBinder, RemoteTransition> mRequestedRemotes = new ArrayMap<>();
    final ArrayList<Pair<TransitionFilter, RemoteTransition>> mFilters = new ArrayList<>();
    private final ArrayList<Pair<TransitionFilter, RemoteTransition>> mTakeoverFilters = new ArrayList<>();
    private final ArrayMap<IBinder, RemoteDeathHandler> mDeathHandlers = new ArrayMap<>();
    private final Transitions.TransitionObserver mTransitionObserver = new Transitions.TransitionObserver() { // from class: com.android.wm.shell.transition.RemoteTransitionHandler.3
        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionFinished(@NonNull IBinder iBinder, boolean z) {
            TransitionLog.debug("remote observer onTransitionFinished " + iBinder);
            RemoteTransitionHandler.this.mLastFinishedRemote = iBinder;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            TransitionLog.debug("remote observer onTransitionReady " + iBinder);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionStarting(IBinder iBinder) {
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.transition.RemoteTransitionHandler$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends IRemoteTransitionFinishedCallback.Stub {
        final /* synthetic */ SurfaceControl.Transaction val$finishTransaction;
        final /* synthetic */ TransitionInfo val$info;
        final /* synthetic */ RemoteTransition val$remote;
        final /* synthetic */ IBinder val$transition;
        final /* synthetic */ Transitions.TransitionFinishCallback val$wrappedFlightFinishCallback;

        public AnonymousClass1(IBinder iBinder, SurfaceControl.Transaction transaction, RemoteTransition remoteTransition, Transitions.TransitionFinishCallback transitionFinishCallback, TransitionInfo transitionInfo) {
            this.val$transition = iBinder;
            this.val$finishTransaction = transaction;
            this.val$remote = remoteTransition;
            this.val$wrappedFlightFinishCallback = transitionFinishCallback;
            this.val$info = transitionInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTransitionFinished$0(IBinder iBinder, SurfaceControl.Transaction transaction, RemoteTransition remoteTransition, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction2, TransitionInfo transitionInfo, WindowContainerTransaction windowContainerTransaction) {
            StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, RemoteTransitionHandler.TAG, ", onTransitionFinished, finishTransaction.mNativeObject=");
            sbM.append(transaction.mNativeObject);
            sbM.append(", thread=");
            sbM.append(Thread.currentThread().getId());
            TransitionLog.always(sbM.toString());
            if (RemoteTransitionHandler.this.mLastFinishedRemote != null && RemoteTransitionHandler.this.mLastFinishedRemote.equals(iBinder)) {
                TransitionLog.w("remote: " + iBinder + " already finished");
                RemoteTransitionHandler.this.mRequestedRemotes.remove(iBinder);
                return;
            }
            RemoteTransitionHandler.this.unhandleDeath(remoteTransition.asBinder(), transitionFinishCallback);
            if (transaction2 != null) {
                if (transaction.mNativeObject != 0) {
                    AdaptiveSmoothShellAnimManager.getInstance().adjustFinishTransactionForPredictive(iBinder, transitionInfo.getTrack(), transaction).merge(transaction2);
                } else {
                    TransitionLog.always(" finishTransaction Closed ");
                }
                transaction2.close();
            }
            RemoteTransitionHandler.this.mRequestedRemotes.remove(iBinder);
            AdaptiveSmoothShellAnimManager.getInstance().setRemoteTransitionToken(iBinder);
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
            AdaptiveSmoothShellAnimManager.getInstance().setRemoteTransitionToken(null);
        }

        public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            SurfaceControl.Transaction transaction2 = transaction != null ? new SurfaceControl.Transaction() : null;
            if (transaction != null) {
                transaction2.merge(transaction);
            }
            StringBuilder sb = new StringBuilder(RemoteTransitionHandler.TAG);
            sb.append(this.val$transition);
            sb.append(", onTransitionFinished thread=");
            sb.append(Thread.currentThread().getId());
            sb.append(", ");
            sb.append(transaction != null);
            TransitionLog.always(sb.toString());
            ShellExecutor shellExecutor = RemoteTransitionHandler.this.mMainExecutor;
            IBinder iBinder = this.val$transition;
            SurfaceControl.Transaction transaction3 = this.val$finishTransaction;
            RemoteTransition remoteTransition = this.val$remote;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$wrappedFlightFinishCallback;
            TransitionInfo transitionInfo = this.val$info;
            RemoteTransitionHandler$1$$ExternalSyntheticLambda0 remoteTransitionHandler$1$$ExternalSyntheticLambda0 = new RemoteTransitionHandler$1$$ExternalSyntheticLambda0();
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$0 = this;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$1 = iBinder;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$2 = transaction3;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$3 = remoteTransition;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$4 = transitionFinishCallback;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$5 = transaction2;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$6 = transitionInfo;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$7 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            shellExecutor.execute(remoteTransitionHandler$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.transition.RemoteTransitionHandler$2, reason: invalid class name */
    class AnonymousClass2 extends IRemoteTransitionFinishedCallback.Stub {
        final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
        final /* synthetic */ TransitionInfo val$info;
        final /* synthetic */ IBinder val$mergeTarget;
        final /* synthetic */ SurfaceControl.Transaction val$startT;

        public AnonymousClass2(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.val$info = transitionInfo;
            this.val$startT = transaction;
            this.val$mergeTarget = iBinder;
            this.val$finishCallback = transitionFinishCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTransitionFinished$0(IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
            if (!RemoteTransitionHandler.this.mRequestedRemotes.containsKey(iBinder)) {
                Log.e(RemoteTransitionHandler.TAG, "Merged transition finished after it's mergeTarget (the transition it was supposed to merge into). This usually means that the mergeTarget's RemoteTransition impl erroneously accepted/ran the merge request after finishing the mergeTarget");
            }
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        }

        public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5670487028920104616L, 1L, Long.valueOf(this.val$info.getDebugId()));
            }
            if (this.val$info.getType() == 13 && this.val$startT.mNativeObject != 0) {
                SurfaceControl.Transaction transaction2 = transaction != null ? new SurfaceControl.Transaction() : null;
                if (transaction != null) {
                    TransitionLog.always("remote onTransitionFinished sct tx = " + transaction.getId() + ", tmp tx = " + transaction2.getId());
                    transaction2.merge(transaction);
                }
                if (transaction2 != null) {
                    this.val$startT.merge(transaction2);
                    TransitionLog.always("remote onTransitionFinished merge startT " + this.val$startT.getId() + ", tmp tx = " + transaction2.getId());
                    transaction2.close();
                }
                if (windowContainerTransaction != null && SharedReflectionHelper.getRemoteBackAnimContinuous(windowContainerTransaction)) {
                    return;
                }
                TransitionLog.always("remote onTransitionFinished apply predictive startT " + this.val$startT.getId());
                this.val$startT.apply();
            }
            this.val$startT.clear();
            ShellExecutor shellExecutor = RemoteTransitionHandler.this.mMainExecutor;
            IBinder iBinder = this.val$mergeTarget;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
            RemoteTransitionHandler$2$$ExternalSyntheticLambda0 remoteTransitionHandler$2$$ExternalSyntheticLambda0 = new RemoteTransitionHandler$2$$ExternalSyntheticLambda0();
            remoteTransitionHandler$2$$ExternalSyntheticLambda0.f$0 = this;
            remoteTransitionHandler$2$$ExternalSyntheticLambda0.f$1 = iBinder;
            remoteTransitionHandler$2$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
            remoteTransitionHandler$2$$ExternalSyntheticLambda0.f$3 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            shellExecutor.execute(remoteTransitionHandler$2$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class RemoteDeathHandler implements IBinder.DeathRecipient {
        private final IBinder mRemote;
        private final ArrayList<Transitions.TransitionFinishCallback> mPendingFinishCallbacks = new ArrayList<>();
        private int mUsers = 0;

        public RemoteDeathHandler(IBinder iBinder) {
            this.mRemote = iBinder;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$binderDied$0() {
            for (int size = RemoteTransitionHandler.this.mFilters.size() - 1; size >= 0; size--) {
                if (this.mRemote.equals(((RemoteTransition) RemoteTransitionHandler.this.mFilters.get(size).second).asBinder())) {
                    RemoteTransitionHandler.this.mFilters.remove(size);
                }
            }
            for (int size2 = RemoteTransitionHandler.this.mRequestedRemotes.size() - 1; size2 >= 0; size2--) {
                if (this.mRemote.equals(((RemoteTransition) RemoteTransitionHandler.this.mRequestedRemotes.valueAt(size2)).asBinder())) {
                    RemoteTransitionHandler.this.mRequestedRemotes.removeAt(size2);
                    OplusFlexibleTaskRotationController.getInstance().handleBinderDied(this.mRemote);
                }
            }
            int size3 = this.mPendingFinishCallbacks.size();
            while (true) {
                size3--;
                ArrayList<Transitions.TransitionFinishCallback> arrayList = this.mPendingFinishCallbacks;
                if (size3 < 0) {
                    arrayList.clear();
                    return;
                }
                arrayList.get(size3).onTransitionFinished(null);
            }
        }

        public void addUser(@Nullable Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (transitionFinishCallback != null) {
                this.mPendingFinishCallbacks.add(transitionFinishCallback);
            }
            this.mUsers++;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            ShellExecutor shellExecutor = RemoteTransitionHandler.this.mMainExecutor;
            RemoteTransitionHandler$$ExternalSyntheticLambda0 remoteTransitionHandler$$ExternalSyntheticLambda0 = new RemoteTransitionHandler$$ExternalSyntheticLambda0(1);
            remoteTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(remoteTransitionHandler$$ExternalSyntheticLambda0);
        }

        public int getUserCount() {
            return this.mUsers;
        }

        public void removeUser(@Nullable Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (transitionFinishCallback != null) {
                this.mPendingFinishCallbacks.remove(transitionFinishCallback);
            }
            this.mUsers--;
        }
    }

    public RemoteTransitionHandler(@NonNull ShellExecutor shellExecutor, @NonNull TransitionLeashManager transitionLeashManager) {
        this.mMainExecutor = shellExecutor;
        this.mTransitionLeashManager = transitionLeashManager;
    }

    public static SurfaceControl.Transaction copyIfLocal(SurfaceControl.Transaction transaction, IRemoteTransition iRemoteTransition) {
        if (iRemoteTransition.asBinder().queryLocalInterface("android.window.IRemoteTransition") == null) {
            return transaction;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            transaction.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return (SurfaceControl.Transaction) SurfaceControl.Transaction.CREATOR.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static SurfaceControl.Transaction copyIfLocalForPredictive(SurfaceControl.Transaction transaction, IRemoteTransition iRemoteTransition) {
        return copyIfLocal(transaction, iRemoteTransition);
    }

    private void dumpRemote(@NonNull PrintWriter printWriter, String str, RemoteTransition remoteTransition) {
        printWriter.print(str);
        printWriter.print(remoteTransition.getDebugName());
        printWriter.println(" (" + Integer.toHexString(System.identityHashCode(remoteTransition)) + ")");
    }

    private void handleDeath(@NonNull IBinder iBinder, @Nullable Transitions.TransitionFinishCallback transitionFinishCallback) {
        synchronized (this.mDeathHandlers) {
            try {
                RemoteDeathHandler remoteDeathHandler = this.mDeathHandlers.get(iBinder);
                if (remoteDeathHandler == null) {
                    remoteDeathHandler = new RemoteDeathHandler(iBinder);
                    try {
                        iBinder.linkToDeath(remoteDeathHandler, 0);
                        this.mDeathHandlers.put(iBinder, remoteDeathHandler);
                    } catch (RemoteException unused) {
                        Slog.e(TAG, "Failed to link to death");
                        return;
                    }
                }
                remoteDeathHandler.addUser(transitionFinishCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private /* synthetic */ void lambda$startAnimation$0(Transitions.TransitionFinishCallback transitionFinishCallback, IBinder iBinder, WindowContainerTransaction windowContainerTransaction) {
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        this.mTransitionLeashManager.cleanUp(iBinder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unhandleDeath(@NonNull IBinder iBinder, @Nullable Transitions.TransitionFinishCallback transitionFinishCallback) {
        synchronized (this.mDeathHandlers) {
            try {
                RemoteDeathHandler remoteDeathHandler = this.mDeathHandlers.get(iBinder);
                if (remoteDeathHandler == null) {
                    return;
                }
                remoteDeathHandler.removeUser(transitionFinishCallback);
                if (remoteDeathHandler.getUserCount() == 0) {
                    if (!remoteDeathHandler.mPendingFinishCallbacks.isEmpty()) {
                        throw new IllegalStateException("Unhandling death for binder that still has pending finishCallback(s).");
                    }
                    iBinder.unlinkToDeath(remoteDeathHandler, 0);
                    this.mDeathHandlers.remove(iBinder);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void abortPreReadyTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo) {
        if (iBinder == null || transitionInfo == null) {
            return;
        }
        RemoteTransition remoteTransition = this.mRequestedRemotes.get(iBinder);
        boolean zTransitionInPreReadyRemote = AdaptiveSmoothShellAnimManager.getInstance().transitionInPreReadyRemote(transitionInfo);
        TransitionLog.always("RemoteTransitionHandlerabortPrereadyTransition:  pendingRemote: " + remoteTransition + "; isInPreready: " + zTransitionInPreReadyRemote);
        if (remoteTransition == null || !zTransitionInPreReadyRemote) {
            return;
        }
        try {
            remoteTransition.getRemoteTransition().onTransitionAbort();
        } catch (Exception e) {
            Log.e("ShellTransitions", "Error running remote transition.", e);
        }
    }

    public void addFiltered(RemoteTransition remoteTransition) {
        if (remoteTransition == null) {
            Slog.w(TAG, "addFiltered, remote is null");
        }
        handleDeath(remoteTransition.asBinder(), null);
        this.mFilters.add(new Pair<>(remoteTransition.getFilter(), remoteTransition));
    }

    public void addFilteredForTakeover(RemoteTransition remoteTransition) {
        if (remoteTransition == null) {
            Slog.w(TAG, "addFilteredForTakeover, remote is null, so return");
        } else {
            handleDeath(remoteTransition.asBinder(), null);
            this.mTakeoverFilters.add(new Pair<>(remoteTransition.getFilter(), remoteTransition));
        }
    }

    public void dump(@NonNull PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "Registered Remotes:");
        int i = 0;
        if (this.mFilters.isEmpty()) {
            printWriter.println(strM.concat(PersonalityData.NONE_LIVE_CLOCK));
        } else {
            ArrayList<Pair<TransitionFilter, RemoteTransition>> arrayList = this.mFilters;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Pair<TransitionFilter, RemoteTransition> pair = arrayList.get(i2);
                i2++;
                dumpRemote(printWriter, strM, (RemoteTransition) pair.second);
            }
        }
        printWriter.println(str + "Registered Takeover Remotes:");
        if (this.mTakeoverFilters.isEmpty()) {
            printWriter.println(strM.concat(PersonalityData.NONE_LIVE_CLOCK));
            return;
        }
        ArrayList<Pair<TransitionFilter, RemoteTransition>> arrayList2 = this.mTakeoverFilters;
        int size2 = arrayList2.size();
        while (i < size2) {
            Pair<TransitionFilter, RemoteTransition> pair2 = arrayList2.get(i);
            i++;
            dumpRemote(printWriter, strM, (RemoteTransition) pair2.second);
        }
    }

    public ArrayList<Pair<TransitionFilter, RemoteTransition>> getFilters() {
        return this.mFilters;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    @Nullable
    public Transitions.TransitionHandler getHandlerForTakeover(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo) {
        ArrayList<Pair<TransitionFilter, RemoteTransition>> arrayList = this.mTakeoverFilters;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Pair<TransitionFilter, RemoteTransition> pair = arrayList.get(i);
            i++;
            Pair<TransitionFilter, RemoteTransition> pair2 = pair;
            if (((TransitionFilter) pair2.first).matches(transitionInfo)) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 4200872868630966360L, 1L, Long.valueOf(transitionInfo.getDebugId()));
                }
                OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(this.mMainExecutor, this.mTransitionLeashManager, (RemoteTransition) pair2.second);
                oneShotRemoteHandler.setTransition(iBinder);
                return oneShotRemoteHandler;
            }
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            return null;
        }
        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1741514098865223203L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        return null;
    }

    public ArrayMap<IBinder, RemoteTransition> getRequestedRemotes() {
        return this.mRequestedRemotes;
    }

    public Transitions.TransitionObserver getTransitionObserver() {
        return this.mTransitionObserver;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    @Nullable
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @Nullable TransitionRequestInfo transitionRequestInfo) {
        RemoteTransition remoteTransition = transitionRequestInfo.getRemoteTransition();
        if (remoteTransition == null) {
            return null;
        }
        this.mRequestedRemotes.put(iBinder, remoteTransition);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4921319494350418912L, 1L, Long.valueOf(transitionRequestInfo.getDebugId()), String.valueOf(iBinder), String.valueOf(remoteTransition));
        }
        if ((!"QuickstepLaunch".equals(remoteTransition.getDebugName()) && !"SysUILaunch".equals(remoteTransition.getDebugName())) || !ShellContinuousTransitionUtils.ENABLE_ADAPTIVE_SMOOTH_ANIM_TRANSITION) {
            return new WindowContainerTransaction();
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        SharedReflectionHelper.setContinuousTransition(windowContainerTransaction, true);
        TransitionLog.debug("remote handleRequest, wct: " + windowContainerTransaction);
        return windowContainerTransaction;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        RemoteTransition remoteTransition = this.mRequestedRemotes.get(iBinder2);
        TransitionLog.always("RemoteTransitionHandler, Merge into remote: " + remoteTransition);
        if (remoteTransition == null) {
            return;
        }
        if (AdaptiveSmoothShellAnimManager.getInstance().skipMergeIntoRemoteIfNeed(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, remoteTransition)) {
            Slog.e(TAG, "Skip merge animation to current playing remote transition!");
            return;
        }
        if (AdaptiveSmoothShellAnimManager.getInstance().cancelAnimationMergingForDesktopShortcut(transitionInfo)) {
            Slog.d(TAG, "cancel the animation merging for the Scan desktopShortcut of wechat!!! ");
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3133681306894255105L, 0L, String.valueOf(remoteTransition));
        }
        IRemoteTransition remoteTransition2 = remoteTransition.getRemoteTransition();
        if (remoteTransition2 == null) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4492237930510497151L, 1L, Long.valueOf(transitionInfo.getDebugId()), String.valueOf(remoteTransition));
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(transitionInfo, transaction, iBinder2, transitionFinishCallback);
        try {
            SurfaceControl.Transaction transactionCopyIfLocal = copyIfLocal(transaction, remoteTransition2);
            TransitionInfo transitionInfoLocalRemoteCopy = transactionCopyIfLocal == transaction ? transitionInfo : transitionInfo.localRemoteCopy();
            if (transitionInfoLocalRemoteCopy.getType() == 13) {
                SharedReflectionHelper.setIsPredictiveBackAnimation(transitionInfoLocalRemoteCopy, true);
                AdaptiveSmoothShellAnimManager.getInstance().setBackAnimClosingLeash(transitionInfoLocalRemoteCopy);
            }
            if (AdaptiveSmoothShellAnimManager.getInstance().ifMergeIntoRemote(iBinder, transitionInfo, transaction, transitionFinishCallback, !this.mRequestedRemotes.containsKey(iBinder), remoteTransition)) {
                TransitionLog.debug(iBinder + " real merge into remote.");
                OplusFlexibleTaskRotationController.getInstance().handleMergeRemoteForFlexible(iBinder, transitionInfo, iBinder2, transaction, transaction2);
                SparseArray<TransitionInfo.Change> sparseArrayTempRemoveFlexibleRotationChangesIfNeed = OplusFlexibleTaskRotationController.getInstance().tempRemoveFlexibleRotationChangesIfNeed(transitionInfoLocalRemoteCopy);
                TransitionInfo transitionInfo2 = transitionInfoLocalRemoteCopy;
                AdaptiveSmoothShellAnimManager.getInstance().hookMergeRemote(transaction, iBinder, this, this.mRecentsTransitionHandler, transitionInfo2);
                OplusFlexibleTaskRotationController.getInstance().restoreFlexibleRotationChangesForInfo(transitionInfo2, sparseArrayTempRemoveFlexibleRotationChangesIfNeed);
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                remoteTransition2.mergeAnimation(iBinder, transitionInfo2, transactionCopyIfLocal, iBinder2, anonymousClass2);
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            }
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error attempting to merge remote transition.", e);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        RemoteTransition remoteTransitionRemove = this.mRequestedRemotes.remove(iBinder);
        if (remoteTransitionRemove == null) {
            return;
        }
        OplusFlexibleTaskRotationController.getInstance().onTransitionConsumed(iBinder, z, transaction);
        try {
            remoteTransitionRemove.getRemoteTransition().onTransitionConsumed(iBinder, z);
        } catch (RemoteException e) {
            Log.e(TAG, "Error delegating onTransitionConsumed()", e);
        }
    }

    public void removeFiltered(RemoteTransition remoteTransition) {
        if (remoteTransition == null) {
            Slog.w(TAG, "removeFiltered, remote is null");
        }
        boolean z = false;
        for (ArrayList arrayList : Arrays.asList(this.mFilters, this.mTakeoverFilters)) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((RemoteTransition) ((Pair) arrayList.get(size)).second).asBinder().equals(remoteTransition.asBinder())) {
                    arrayList.remove(size);
                    z = true;
                }
            }
        }
        if (z) {
            unhandleDeath(remoteTransition.asBinder(), null);
        }
    }

    public void setRecentsTransitionHandler(RecentsTransitionHandler recentsTransitionHandler) {
        this.mRecentsTransitionHandler = recentsTransitionHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0089 A[PHI: r0
  0x0089: PHI (r0v31 android.window.RemoteTransition) = (r0v4 android.window.RemoteTransition), (r0v3 android.window.RemoteTransition) binds: [B:56:0x0187, B:30:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startAnimation(@android.annotation.NonNull android.os.IBinder r24, @android.annotation.NonNull android.window.TransitionInfo r25, @android.annotation.NonNull android.view.SurfaceControl.Transaction r26, @android.annotation.NonNull android.view.SurfaceControl.Transaction r27, @android.annotation.NonNull com.android.wm.shell.transition.Transitions.TransitionFinishCallback r28) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.RemoteTransitionHandler.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean takeOverAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull WindowAnimationState[] windowAnimationStateArr) {
        Transitions.TransitionHandler handlerForTakeover = getHandlerForTakeover(iBinder, transitionInfo);
        if (handlerForTakeover != null) {
            ((OneShotRemoteHandler) handlerForTakeover).setTransition(iBinder);
            return handlerForTakeover.takeOverAnimation(iBinder, transitionInfo, transaction, transitionFinishCallback, windowAnimationStateArr);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 663903325472569099L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        return false;
    }

    public void unhandleDeathForPredictive(@NonNull IBinder iBinder, @Nullable Transitions.TransitionFinishCallback transitionFinishCallback) {
        unhandleDeath(iBinder, transitionFinishCallback);
    }
}
