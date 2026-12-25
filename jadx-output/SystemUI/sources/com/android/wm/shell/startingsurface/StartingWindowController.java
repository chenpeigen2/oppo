package com.android.wm.shell.startingsurface;

import android.annotation.NonNull;
import android.app.TaskInfo;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Debug;
import android.os.IBinder;
import android.os.Process;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Slog;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.SurfaceControl;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import android.window.TransitionInfo;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.function.TriConsumer;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.startingsurface.IStartingWindow;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class StartingWindowController implements RemoteCallable<StartingWindowController> {
    public static final String TAG = "ShellStartingWindow";
    private static final long TASK_BG_COLOR_RETAIN_TIME_MS = 5000;
    static final long UNCERTAIN_TRANSITION_TIMEOUT_MS = 2000;
    private final Context mContext;
    private final StartingWindowControllerExt mExt;
    private final StartingSurfaceImpl mImpl;
    private final ShellController mShellController;
    private final ShellExecutor mShellMainExecutor;
    private final ShellTaskOrganizer mShellTaskOrganizer;
    private final ShellExecutor mSplashScreenExecutor;
    private StartingSurfaceDrawerExt mStartingDrawerExt;
    private final StartingSurfaceDrawer mStartingSurfaceDrawer;
    private final StartingWindowTypeAlgorithm mStartingWindowTypeAlgorithm;
    private TriConsumer<Integer, Integer, Integer> mTaskLaunchingCallback;
    private final Transitions mTransitions;

    @GuardedBy({"mTaskBackgroundColors"})
    private final SparseIntArray mTaskBackgroundColors = new SparseIntArray();
    final RemoveStartingObserver mRemoveStartingObserver = new RemoveStartingObserver();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class IStartingWindowImpl extends IStartingWindow.Stub implements ExternalInterfaceBinder {
        private StartingWindowController mController;
        private SingleInstanceRemoteListener<StartingWindowController, IStartingWindowListener> mListener;
        private final TriConsumer<Integer, Integer, Integer> mStartingWindowListener;

        public IStartingWindowImpl(StartingWindowController startingWindowController) {
            StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1 startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1 = new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1();
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mStartingWindowListener = startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1;
            this.mController = startingWindowController;
            StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2 startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2 = new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2();
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            this.mListener = new SingleInstanceRemoteListener<>(startingWindowController, startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2, new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda3());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$new$0(Integer num, Integer num2, Integer num3, IStartingWindowListener iStartingWindowListener) {
            iStartingWindowListener.onTaskLaunching(num.intValue(), num2.intValue(), num3.intValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$1(Integer num, Integer num2, Integer num3) {
            SingleInstanceRemoteListener<StartingWindowController, IStartingWindowListener> singleInstanceRemoteListener = this.mListener;
            StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4 startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4 = new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4();
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4.f$0 = num;
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4.f$1 = num2;
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4.f$2 = num3;
            VarHandle.storeStoreFence();
            singleInstanceRemoteListener.call(startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$2(StartingWindowController startingWindowController) {
            startingWindowController.setStartingWindowListener(this.mStartingWindowListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setStartingWindowListener$4(IStartingWindowListener iStartingWindowListener, StartingWindowController startingWindowController) {
            SingleInstanceRemoteListener<StartingWindowController, IStartingWindowListener> singleInstanceRemoteListener = this.mListener;
            if (iStartingWindowListener != null) {
                singleInstanceRemoteListener.register(iStartingWindowListener);
            } else {
                singleInstanceRemoteListener.unregister();
            }
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // com.android.wm.shell.startingsurface.IStartingWindow
        public void setStartingWindowListener(IStartingWindowListener iStartingWindowListener) {
            StartingWindowController startingWindowController = this.mController;
            StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0 startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0 = new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0();
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0.f$0 = this;
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0.f$1 = iStartingWindowListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(startingWindowController, "setStartingWindowListener", startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ShellMainThread
    class RemoveStartingObserver implements Transitions.TransitionObserver {
        private final SparseArray<WindowRecord> mWindowRecords = new SparseArray<>();
        private final ArrayMap<IBinder, UncertainTracker> mUncertainTrackers = new ArrayMap<>();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        class UncertainTracker implements SurfaceControl.TransactionCommittedListener, Runnable {
            private final Runnable mCleanUp;
            private final int mTransitionId;

            public UncertainTracker(int i, Runnable runnable) {
                this.mTransitionId = i;
                this.mCleanUp = runnable;
            }

            @Override // android.view.SurfaceControl.TransactionCommittedListener
            public void onTransactionCommitted() {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, 5045949682598099039L, 0L, String.valueOf(this));
                }
                this.mCleanUp.run();
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.wtf(StartingWindowController.TAG, "RSO:Uncertain transition tracker timeout! " + this);
                this.mCleanUp.run();
            }

            public String toString() {
                return "UncertainTracker@" + Integer.toHexString(System.identityHashCode(this)) + ", monitor transitionId= " + this.mTransitionId;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class WindowRecord {
            final ArraySet<IBinder> mAppTokens = new ArraySet<>();
            StartingWindowRemovalInfo mStartingWindowRemovalInfo;
            final int mTaskId;
            boolean mTransactionApplied;
            final IBinder mTransition;

            public WindowRecord(int i, IBinder iBinder, IBinder iBinder2) {
                this.mTaskId = i;
                this.mTransition = iBinder;
                addAppToken(iBinder2);
            }

            public void addAppToken(IBinder iBinder) {
                this.mAppTokens.add(iBinder);
            }

            public boolean removeAppToken(IBinder iBinder) {
                this.mAppTokens.remove(iBinder);
                return this.mAppTokens.isEmpty();
            }
        }

        public RemoveStartingObserver() {
        }

        private void clearRemovedWindow(IBinder iBinder) {
            Transitions.ActiveTransition activeTransition;
            ArrayList<WindowRecord> arrayListFindRecords;
            StartingWindowRemovalInfo startingWindowRemovalInfo;
            if (StartingWindowController.this.mTransitions.isTransitionsIdle() && StartingWindowController.this.mTransitions.getKnownTransitions().size() <= 1) {
                for (int size = this.mWindowRecords.size() - 1; size >= 0; size--) {
                    WindowRecord windowRecordValueAt = this.mWindowRecords.valueAt(size);
                    if (windowRecordValueAt != null && (startingWindowRemovalInfo = windowRecordValueAt.mStartingWindowRemovalInfo) != null) {
                        OplusShellStartingWindowUtils.formatLogDIfNeeded("clearRemovedWindow mStartingWindowRemovalInfo:%s", startingWindowRemovalInfo);
                        executeRemovalIfPossible(windowRecordValueAt);
                    }
                }
            }
            if (iBinder == null || (activeTransition = StartingWindowController.this.mTransitions.getKnownTransitions().get(iBinder)) == null || activeTransition.mMerged == null) {
                return;
            }
            for (int i = 0; i < activeTransition.mMerged.size(); i++) {
                Transitions.ActiveTransition activeTransition2 = activeTransition.mMerged.get(i);
                if (activeTransition2 != null && (arrayListFindRecords = findRecords(activeTransition2.mToken)) != null) {
                    for (int size2 = arrayListFindRecords.size() - 1; size2 >= 0; size2--) {
                        WindowRecord windowRecord = arrayListFindRecords.get(size2);
                        windowRecord.mTransactionApplied = true;
                        if (windowRecord.mStartingWindowRemovalInfo != null) {
                            OplusShellStartingWindowUtils.formatLogDIfNeeded("clearRemovedWindow merged playing=%s merged=%s taskId=%d removalInfo=%s", iBinder, activeTransition2.mToken, Integer.valueOf(windowRecord.mTaskId), windowRecord.mStartingWindowRemovalInfo);
                        }
                        executeRemovalIfPossible(windowRecord);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTransitionReady$0(ArrayList arrayList) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                int i = ((WindowRecord) arrayList.get(size)).mTaskId;
                WindowRecord windowRecord = this.mWindowRecords.get(i);
                if (windowRecord == null) {
                    return;
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, -7004361529552259223L, 1L, Long.valueOf(i));
                }
                windowRecord.mTransactionApplied = true;
                executeRemovalIfPossible(windowRecord);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: uncertainTrackComplete, reason: merged with bridge method [inline-methods] */
        public void lambda$onTransitionReady$1(IBinder iBinder) {
            UncertainTracker uncertainTrackerRemove = this.mUncertainTrackers.remove(iBinder);
            if (uncertainTrackerRemove == null) {
                return;
            }
            StartingWindowController.this.mShellMainExecutor.removeCallbacks(uncertainTrackerRemove);
            if (this.mUncertainTrackers.isEmpty()) {
                for (int size = this.mWindowRecords.size() - 1; size >= 0; size--) {
                    executeRemovalIfPossible(this.mWindowRecords.valueAt(size));
                }
            }
        }

        public void executeRemovalIfPossible(WindowRecord windowRecord) {
            if (windowRecord.mStartingWindowRemovalInfo == null) {
                OplusShellStartingWindowUtils.formatLogDIfNeeded("removalInfo is null so return, record=%s", windowRecord);
                return;
            }
            boolean z = windowRecord.mTransition != null && StartingWindowController.this.mTransitions.getKnownTransitions().containsKey(windowRecord.mTransition);
            OplusShellStartingWindowUtils.formatLogDIfNeeded("RSO:exec task=%d transitionNull=%b txnApplied=%b uncertainSize=%d known=%b", Integer.valueOf(windowRecord.mTaskId), Boolean.valueOf(windowRecord.mTransition == null), Boolean.valueOf(windowRecord.mTransactionApplied), Integer.valueOf(this.mUncertainTrackers.size()), Boolean.valueOf(z));
            if (windowRecord.mTransition == null || ((windowRecord.mTransactionApplied && this.mUncertainTrackers.isEmpty()) || !z)) {
                this.mWindowRecords.remove(windowRecord.mTaskId);
                StartingWindowController.this.removeStartingWindowInner(windowRecord.mStartingWindowRemovalInfo);
            }
        }

        public ArrayList<WindowRecord> findRecords(IBinder iBinder) {
            ArrayList<WindowRecord> arrayList = null;
            for (int size = this.mWindowRecords.size() - 1; size >= 0; size--) {
                WindowRecord windowRecordValueAt = this.mWindowRecords.valueAt(size);
                if (windowRecordValueAt.mTransition == iBinder) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(windowRecordValueAt);
                }
            }
            return arrayList;
        }

        public void forceRemoveWindow(int i, IBinder iBinder) {
            WindowRecord windowRecord = this.mWindowRecords.get(i);
            if (windowRecord == null || !windowRecord.removeAppToken(iBinder)) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, -3747702897949851737L, 1L, Long.valueOf(i));
            }
            this.mWindowRecords.remove(i);
        }

        public boolean hasPendingRemoval() {
            return this.mWindowRecords.size() != 0;
        }

        public void onAddingWindow(int i, IBinder iBinder, IBinder iBinder2) {
            WindowRecord windowRecord = this.mWindowRecords.get(i);
            if (windowRecord == null) {
                this.mWindowRecords.put(i, new WindowRecord(i, iBinder, iBinder2));
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, 3110443822411496192L, 1L, Long.valueOf(i));
                    return;
                }
                return;
            }
            windowRecord.addAppToken(iBinder2);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, 4824072300444990317L, 4L, String.valueOf(iBinder2), Long.valueOf(i));
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionFinished(@NonNull IBinder iBinder, boolean z) {
            if (hasPendingRemoval()) {
                ArrayList<WindowRecord> arrayListFindRecords = findRecords(iBinder);
                if (arrayListFindRecords != null) {
                    for (int size = arrayListFindRecords.size() - 1; size >= 0; size--) {
                        WindowRecord windowRecord = arrayListFindRecords.get(size);
                        windowRecord.mTransactionApplied = true;
                        executeRemovalIfPossible(windowRecord);
                    }
                } else {
                    lambda$onTransitionReady$1(iBinder);
                }
                clearRemovedWindow(iBinder);
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionReady(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
            if (hasPendingRemoval()) {
                ArrayList<WindowRecord> arrayListFindRecords = findRecords(iBinder);
                if (arrayListFindRecords != null) {
                    Executor executor = StartingWindowController.this.mShellMainExecutor;
                    StartingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0 startingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0 = new StartingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0();
                    startingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0.f$0 = this;
                    startingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0.f$1 = arrayListFindRecords;
                    VarHandle.storeStoreFence();
                    transaction.addTransactionCommittedListener(executor, startingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0);
                    return;
                }
                int i = 1;
                for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                    TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                    if ((change.hasFlags(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) || change.hasFlags(131072)) && TransitionUtil.isOpeningMode(change.getMode())) {
                        int debugId = transitionInfo.getDebugId();
                        StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 = new StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0(i);
                        startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0.f$0 = this;
                        startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0.f$1 = iBinder;
                        VarHandle.storeStoreFence();
                        UncertainTracker uncertainTracker = new UncertainTracker(debugId, startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0);
                        this.mUncertainTrackers.put(iBinder, uncertainTracker);
                        transaction.addTransactionCommittedListener(StartingWindowController.this.mShellMainExecutor, uncertainTracker);
                        StartingWindowController.this.mShellMainExecutor.executeDelayed(uncertainTracker, StartingWindowController.UNCERTAIN_TRANSITION_TIMEOUT_MS);
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, -8223954716847820149L, 0L, String.valueOf(uncertainTracker));
                            return;
                        }
                        return;
                    }
                }
            }
        }

        public void requestRemoval(int i, StartingWindowRemovalInfo startingWindowRemovalInfo) {
            WindowRecord windowRecord = this.mWindowRecords.get(i);
            if (windowRecord == null) {
                return;
            }
            windowRecord.mStartingWindowRemovalInfo = startingWindowRemovalInfo;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, 501519638054974473L, 1L, Long.valueOf(i));
            }
            executeRemovalIfPossible(windowRecord);
        }
    }

    public StartingWindowController(Context context, ShellInit shellInit, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor, StartingWindowTypeAlgorithm startingWindowTypeAlgorithm, IconProvider iconProvider, TransactionPool transactionPool, ShellExecutor shellExecutor2, Transitions transitions, ShellExecutor shellExecutor3) {
        int i = 0;
        this.mImpl = new StartingSurfaceImpl(this, i);
        this.mContext = context;
        this.mShellController = shellController;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mStartingSurfaceDrawer = new StartingSurfaceDrawer(context, shellExecutor, iconProvider, transactionPool, startingWindowTypeAlgorithm.getMinimumIconShowDuration(), shellExecutor3, shellController);
        this.mStartingWindowTypeAlgorithm = startingWindowTypeAlgorithm;
        this.mSplashScreenExecutor = shellExecutor;
        this.mShellMainExecutor = shellExecutor2;
        this.mTransitions = transitions;
        StartingWindowController$$ExternalSyntheticLambda3 startingWindowController$$ExternalSyntheticLambda3 = new StartingWindowController$$ExternalSyntheticLambda3(i);
        startingWindowController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(startingWindowController$$ExternalSyntheticLambda3, this);
        this.mExt = new StartingWindowControllerExt(this);
        this.mStartingDrawerExt = new StartingSurfaceDrawerExt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IStartingWindowImpl(this);
    }

    private static boolean isSplashScreenType(@StartingWindowInfo.StartingWindowType int i) {
        return i == 1 || i == 3 || i == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addStartingWindow$0(StartingWindowInfo startingWindowInfo) {
        this.mRemoveStartingObserver.onAddingWindow(startingWindowInfo.taskInfo.taskId, startingWindowInfo.transitionToken, startingWindowInfo.appToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addStartingWindow$1(int i, StartingWindowInfo startingWindowInfo) {
        this.mRemoveStartingObserver.forceRemoveWindow(i, startingWindowInfo.appToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addStartingWindow$2(StartingWindowInfo startingWindowInfo) {
        Trace.traceBegin(32L, "addStartingWindow");
        int reviseStartingWindowType = this.mStartingDrawerExt.getReviseStartingWindowType(this.mStartingWindowTypeAlgorithm.getSuggestedWindowType(startingWindowInfo), startingWindowInfo);
        if (reviseStartingWindowType != 0) {
            StartingWindowBooster.notifyUIFirstWhenAddStartingWindow(true, true, Process.myTid());
        }
        int i = startingWindowInfo.taskInfo.taskId;
        int i2 = 0;
        boolean z = reviseStartingWindowType == 5;
        if (z) {
            this.mStartingSurfaceDrawer.addWindowlessStartingSurface(startingWindowInfo);
        } else if (isSplashScreenType(reviseStartingWindowType)) {
            boolean zShouldUseWindowlessSplashScreen = this.mStartingDrawerExt.shouldUseWindowlessSplashScreen(startingWindowInfo);
            StartingSurfaceDrawer startingSurfaceDrawer = this.mStartingSurfaceDrawer;
            if (zShouldUseWindowlessSplashScreen) {
                startingSurfaceDrawer.addWindowlessQuickStartingSurface(startingWindowInfo, reviseStartingWindowType);
            } else {
                startingSurfaceDrawer.addSplashScreenStartingWindow(startingWindowInfo, reviseStartingWindowType);
            }
        } else if (reviseStartingWindowType == 2) {
            this.mStartingSurfaceDrawer.makeTaskSnapshotWindow(startingWindowInfo, startingWindowInfo.taskSnapshot);
        }
        if (reviseStartingWindowType != 0 && reviseStartingWindowType != 5) {
            int startingWindowBackgroundColorForTask = this.mStartingSurfaceDrawer.getStartingWindowBackgroundColorForTask(i);
            if (startingWindowBackgroundColorForTask != 0) {
                synchronized (this.mTaskBackgroundColors) {
                    this.mTaskBackgroundColors.append(i, startingWindowBackgroundColorForTask);
                }
            }
            if (this.mTaskLaunchingCallback != null && isSplashScreenType(reviseStartingWindowType)) {
                this.mTaskLaunchingCallback.accept(Integer.valueOf(i), Integer.valueOf(reviseStartingWindowType), Integer.valueOf(startingWindowBackgroundColorForTask));
            }
        }
        if (!this.mStartingSurfaceDrawer.hasStartingWindow(i, z)) {
            ShellExecutor shellExecutor = this.mShellMainExecutor;
            StartingWindowController$$ExternalSyntheticLambda4 startingWindowController$$ExternalSyntheticLambda4 = new StartingWindowController$$ExternalSyntheticLambda4(i2);
            startingWindowController$$ExternalSyntheticLambda4.f$0 = this;
            startingWindowController$$ExternalSyntheticLambda4.f$1 = i;
            startingWindowController$$ExternalSyntheticLambda4.f$2 = startingWindowInfo;
            VarHandle.storeStoreFence();
            shellExecutor.execute(startingWindowController$$ExternalSyntheticLambda4);
        }
        Trace.traceEnd(32L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearAllWindows$9() {
        this.mStartingSurfaceDrawer.clearAllWindows();
        synchronized (this.mTaskBackgroundColors) {
            this.mTaskBackgroundColors.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$copySplashScreenView$3(int i) {
        this.mStartingSurfaceDrawer.copySplashScreenView(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAppSplashScreenViewRemoved$4(int i) {
        this.mStartingSurfaceDrawer.onAppSplashScreenViewRemoved(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onImeDrawnOnTask$5(int i) {
        this.mStartingSurfaceDrawer.onImeDrawnOnTask(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeStartingWindow$6(int i, StartingWindowRemovalInfo startingWindowRemovalInfo) {
        this.mRemoveStartingObserver.requestRemoval(i, startingWindowRemovalInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeStartingWindowInner$7(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        this.mStartingSurfaceDrawer.removeStartingWindow(startingWindowRemovalInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeStartingWindowInner$8(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        synchronized (this.mTaskBackgroundColors) {
            this.mTaskBackgroundColors.delete(startingWindowRemovalInfo.taskId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mShellTaskOrganizer.initStartingWindow(this);
        ShellController shellController = this.mShellController;
        StartingWindowController$$ExternalSyntheticLambda9 startingWindowController$$ExternalSyntheticLambda9 = new StartingWindowController$$ExternalSyntheticLambda9();
        startingWindowController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IStartingWindow.DESCRIPTOR, startingWindowController$$ExternalSyntheticLambda9, this);
        this.mTransitions.registerObserver(this.mRemoveStartingObserver);
    }

    public void addStartingWindow(StartingWindowInfo startingWindowInfo) {
        if (startingWindowInfo == null) {
            Slog.d(TAG, "addStartingWindow windowInfo=null, caller: " + Debug.getCallers(5));
            return;
        }
        ShellExecutor shellExecutor = this.mShellMainExecutor;
        StartingWindowController$$ExternalSyntheticLambda5 startingWindowController$$ExternalSyntheticLambda5 = new StartingWindowController$$ExternalSyntheticLambda5(0);
        startingWindowController$$ExternalSyntheticLambda5.f$0 = this;
        startingWindowController$$ExternalSyntheticLambda5.f$1 = startingWindowInfo;
        VarHandle.storeStoreFence();
        shellExecutor.execute(startingWindowController$$ExternalSyntheticLambda5);
        ShellExecutor shellExecutor2 = this.mSplashScreenExecutor;
        StartingWindowController$$ExternalSyntheticLambda5 startingWindowController$$ExternalSyntheticLambda52 = new StartingWindowController$$ExternalSyntheticLambda5(1);
        startingWindowController$$ExternalSyntheticLambda52.f$0 = this;
        startingWindowController$$ExternalSyntheticLambda52.f$1 = startingWindowInfo;
        VarHandle.storeStoreFence();
        shellExecutor2.execute(startingWindowController$$ExternalSyntheticLambda52);
    }

    public StartingSurface asStartingSurface() {
        return this.mImpl;
    }

    public void clearAllWindows() {
        ShellExecutor shellExecutor = this.mSplashScreenExecutor;
        StartingWindowController$$ExternalSyntheticLambda3 startingWindowController$$ExternalSyntheticLambda3 = new StartingWindowController$$ExternalSyntheticLambda3(1);
        startingWindowController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(startingWindowController$$ExternalSyntheticLambda3);
    }

    public void copySplashScreenView(int i) {
        ShellExecutor shellExecutor = this.mSplashScreenExecutor;
        StartingWindowController$$ExternalSyntheticLambda0 startingWindowController$$ExternalSyntheticLambda0 = new StartingWindowController$$ExternalSyntheticLambda0(0);
        startingWindowController$$ExternalSyntheticLambda0.f$0 = this;
        startingWindowController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(startingWindowController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mSplashScreenExecutor;
    }

    public boolean hasStartingWindowListener() {
        return this.mTaskLaunchingCallback != null;
    }

    public void onAppSplashScreenViewRemoved(int i) {
        ShellExecutor shellExecutor = this.mSplashScreenExecutor;
        StartingWindowController$$ExternalSyntheticLambda0 startingWindowController$$ExternalSyntheticLambda0 = new StartingWindowController$$ExternalSyntheticLambda0(2);
        startingWindowController$$ExternalSyntheticLambda0.f$0 = this;
        startingWindowController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(startingWindowController$$ExternalSyntheticLambda0);
    }

    public void onImeDrawnOnTask(int i) {
        ShellExecutor shellExecutor = this.mSplashScreenExecutor;
        StartingWindowController$$ExternalSyntheticLambda0 startingWindowController$$ExternalSyntheticLambda0 = new StartingWindowController$$ExternalSyntheticLambda0(1);
        startingWindowController$$ExternalSyntheticLambda0.f$0 = this;
        startingWindowController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(startingWindowController$$ExternalSyntheticLambda0);
    }

    public void removeStartingWindow(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        int i = startingWindowRemovalInfo.taskId;
        ShellExecutor shellExecutor = this.mShellMainExecutor;
        StartingWindowController$$ExternalSyntheticLambda4 startingWindowController$$ExternalSyntheticLambda4 = new StartingWindowController$$ExternalSyntheticLambda4(1);
        startingWindowController$$ExternalSyntheticLambda4.f$0 = this;
        startingWindowController$$ExternalSyntheticLambda4.f$1 = i;
        startingWindowController$$ExternalSyntheticLambda4.f$2 = startingWindowRemovalInfo;
        VarHandle.storeStoreFence();
        shellExecutor.execute(startingWindowController$$ExternalSyntheticLambda4);
    }

    public void removeStartingWindowInner(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        ShellExecutor shellExecutor = this.mSplashScreenExecutor;
        StartingWindowController$$ExternalSyntheticLambda10 startingWindowController$$ExternalSyntheticLambda10 = new StartingWindowController$$ExternalSyntheticLambda10(0);
        startingWindowController$$ExternalSyntheticLambda10.f$0 = this;
        startingWindowController$$ExternalSyntheticLambda10.f$1 = startingWindowRemovalInfo;
        VarHandle.storeStoreFence();
        shellExecutor.execute(startingWindowController$$ExternalSyntheticLambda10);
        if (startingWindowRemovalInfo.windowlessSurface) {
            return;
        }
        ShellExecutor shellExecutor2 = this.mSplashScreenExecutor;
        StartingWindowController$$ExternalSyntheticLambda10 startingWindowController$$ExternalSyntheticLambda102 = new StartingWindowController$$ExternalSyntheticLambda10(1);
        startingWindowController$$ExternalSyntheticLambda102.f$0 = this;
        startingWindowController$$ExternalSyntheticLambda102.f$1 = startingWindowRemovalInfo;
        VarHandle.storeStoreFence();
        shellExecutor2.executeDelayed(startingWindowController$$ExternalSyntheticLambda102, TASK_BG_COLOR_RETAIN_TIME_MS);
    }

    public void setStartingWindowListener(TriConsumer<Integer, Integer, Integer> triConsumer) {
        this.mTaskLaunchingCallback = triConsumer;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    class StartingSurfaceImpl implements StartingSurface {
        private StartingSurfaceImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setSysuiProxy$0(StartingSurface.SysuiProxy sysuiProxy) {
            StartingWindowController.this.mStartingSurfaceDrawer.setSysuiProxy(sysuiProxy);
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurface
        public int getBackgroundColor(TaskInfo taskInfo) {
            ActivityInfo activityInfo;
            synchronized (StartingWindowController.this.mTaskBackgroundColors) {
                try {
                    int iIndexOfKey = StartingWindowController.this.mTaskBackgroundColors.indexOfKey(taskInfo.taskId);
                    if (iIndexOfKey >= 0) {
                        Slog.d(StartingWindowController.TAG, "StartingSurfaceImpl getBackgroundColor cache color:" + StartingWindowController.this.mTaskBackgroundColors.valueAt(iIndexOfKey));
                        return StartingWindowController.this.mTaskBackgroundColors.valueAt(iIndexOfKey);
                    }
                    int iEstimateTaskBackgroundColor = StartingWindowController.this.mStartingSurfaceDrawer.estimateTaskBackgroundColor(taskInfo);
                    Slog.d(StartingWindowController.TAG, "StartingSurfaceImpl getBackgroundColor color:" + iEstimateTaskBackgroundColor);
                    if (iEstimateTaskBackgroundColor == SplashscreenContentDrawer.getSystemBGColor() && (activityInfo = taskInfo.topActivityInfo) != null && "com.android.incallui".equals(activityInfo.packageName)) {
                        return -16777216;
                    }
                    return iEstimateTaskBackgroundColor != 0 ? iEstimateTaskBackgroundColor : SplashscreenContentDrawer.getSystemBGColor();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurface
        public void setSysuiProxy(StartingSurface.SysuiProxy sysuiProxy) {
            ShellExecutor shellExecutor = StartingWindowController.this.mSplashScreenExecutor;
            StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 = new StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0(0);
            startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0.f$0 = this;
            startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0.f$1 = sysuiProxy;
            VarHandle.storeStoreFence();
            shellExecutor.execute(startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ StartingSurfaceImpl(StartingWindowController startingWindowController, int i) {
            this();
        }
    }
}
