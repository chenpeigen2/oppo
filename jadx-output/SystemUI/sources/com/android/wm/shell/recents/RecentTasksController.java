package com.android.wm.shell.recents;

import android.R;
import android.annotation.RequiresPermission;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.IApplicationThread;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.Slog;
import android.util.SparseIntArray;
import android.window.DesktopModeFlags;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.IRecentTasks;
import com.android.wm.shell.recents.IRecentTasksListener;
import com.android.wm.shell.recents.TaskStackTransitionObserver;
import com.android.wm.shell.shared.GroupedTaskInfo;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.split.SplitBounds;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import com.oplus.splitscreen.util.SplitScreenUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class RecentTasksController implements TaskStackListenerCallback, RemoteCallable<RecentTasksController>, DesktopRepository.ActiveTasksListener, TaskStackTransitionObserver.TaskStackTransitionObserverListener, UserChangeListener, DesktopRepository.DeskChangeListener {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int INVALID_DESK_ID = -1;
    private static final int INVALID_USER_ID = -1;
    private static final String TAG = "RecentTasksController";
    private final ActivityTaskManager mActivityTaskManager;
    private final Context mContext;
    private final DesktopModeCompatPolicy mDesktopModeCompatPolicy;
    private final DesktopState mDesktopState;
    private final Optional<DesktopUserRepositories> mDesktopUserRepositories;
    private IRecentTasksListener mListener;
    private final ShellExecutor mMainExecutor;
    private final boolean mPcFeatureEnabled;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final TaskStackListenerImpl mTaskStackListener;
    private final TaskStackTransitionObserver mTaskStackTransitionObserver;
    private int mUserId;
    private final RecentTasksImpl mImpl = new RecentTasksImpl(0, this);
    private RecentsTransitionHandler mTransitionHandler = null;
    private final SparseIntArray mSplitTasks = new SparseIntArray();
    private final Map<Integer, SplitBounds> mTaskSplitBoundsMap = new HashMap();
    private final List<ActivityManager.RunningTaskInfo> mVisibleTasks = new ArrayList();
    private final Map<Integer, TaskInfo> mVisibleTasksMap = new HashMap();
    private final Map<Integer, TaskInfo> mTmpRemaining = new HashMap();
    private final Map<Integer, Desk> mTmpDesks = new HashMap();
    private final RecentsShellCommandHandler mRecentsShellCommandHandler = new RecentsShellCommandHandler(this);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class Desk {
        final int mDeskId;
        final int mDisplayId;
        boolean mHasVisibleTasks = false;
        final ArrayList<TaskInfo> mDeskTasks = new ArrayList<>();
        final Set<Integer> mMinimizedDeskTasks = new HashSet();

        public Desk(int i, int i2) {
            this.mDeskId = i;
            this.mDisplayId = i2;
        }

        public void addTask(TaskInfo taskInfo, boolean z, boolean z2) {
            this.mDeskTasks.add(taskInfo);
            if (z) {
                this.mMinimizedDeskTasks.add(Integer.valueOf(taskInfo.taskId));
            }
            this.mHasVisibleTasks |= z2;
        }

        public GroupedTaskInfo createDeskTaskInfo() {
            return GroupedTaskInfo.forDeskTasks(this.mDeskId, this.mDisplayId, this.mDeskTasks, this.mMinimizedDeskTasks);
        }

        public boolean hasTasks() {
            return !this.mDeskTasks.isEmpty();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class IRecentTasksImpl extends IRecentTasks.Stub implements ExternalInterfaceBinder {
        private RecentTasksController mController;
        private final SingleInstanceRemoteListener<RecentTasksController, IRecentTasksListener> mListener;
        private final IRecentTasksListener mRecentTasksListener = new AnonymousClass1();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.recents.RecentTasksController$IRecentTasksImpl$1, reason: invalid class name */
        class AnonymousClass1 extends IRecentTasksListener.Stub {
            public AnonymousClass1() {
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public void onRecentTasksChanged() {
                IRecentTasksImpl.this.mListener.call(new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda2());
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public void onRunningTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(0);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public void onRunningTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(3);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public void onRunningTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(1);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(2);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public void onTaskMovedToFront(GroupedTaskInfo groupedTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0(0);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0.f$0 = groupedTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public void onVisibleTasksChanged(GroupedTaskInfo[] groupedTaskInfoArr) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0(1);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0.f$0 = groupedTaskInfoArr;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0);
            }
        }

        public IRecentTasksImpl(RecentTasksController recentTasksController) {
            this.mController = recentTasksController;
            RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2(0);
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            this.mListener = new SingleInstanceRemoteListener<>(recentTasksController, recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2, new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda3());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$getRecentTasks$4(int i, int i2, int i3, GroupedTaskInfo[][] groupedTaskInfoArr, RecentTasksController recentTasksController) {
            groupedTaskInfoArr[0] = (GroupedTaskInfo[]) recentTasksController.getRecentTasks(i, i2, i3).toArray(new GroupedTaskInfo[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$getRunningTasks$5(ActivityManager.RunningTaskInfo[][] runningTaskInfoArr, int i, RecentTasksController recentTasksController) {
            runningTaskInfoArr[0] = (ActivityManager.RunningTaskInfo[]) ActivityTaskManager.getInstance().getTasks(i).toArray(new ActivityManager.RunningTaskInfo[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(RecentTasksController recentTasksController) {
            recentTasksController.registerRecentTasksListener(this.mRecentTasksListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerRecentTasksListener$2(IRecentTasksListener iRecentTasksListener, RecentTasksController recentTasksController) {
            this.mListener.register(iRecentTasksListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$startRecentsTransition$6(PendingIntent pendingIntent, Intent intent, Bundle bundle, WindowContainerTransaction windowContainerTransaction, IApplicationThread iApplicationThread, IRecentsAnimationRunner iRecentsAnimationRunner, RecentTasksController recentTasksController) throws Resources.NotFoundException, RemoteException {
            recentTasksController.mTransitionHandler.startRecentsTransition(pendingIntent, intent, bundle, windowContainerTransaction, iApplicationThread, iRecentsAnimationRunner);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$unregisterRecentTasksListener$3(RecentTasksController recentTasksController) {
            this.mListener.unregister();
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public GroupedTaskInfo[] getRecentTasks(int i, int i2, int i3) {
            RecentTasksController recentTasksController = this.mController;
            if (recentTasksController == null) {
                return new GroupedTaskInfo[0];
            }
            GroupedTaskInfo[][] groupedTaskInfoArr = {null};
            RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0();
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0.f$0 = i;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0.f$1 = i2;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0.f$2 = i3;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0.f$3 = groupedTaskInfoArr;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(recentTasksController, "getRecentTasks", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0, true);
            return groupedTaskInfoArr[0];
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public ActivityManager.RunningTaskInfo[] getRunningTasks(int i) {
            ActivityManager.RunningTaskInfo[][] runningTaskInfoArr = {null};
            RecentTasksController recentTasksController = this.mController;
            RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1();
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1.f$0 = runningTaskInfoArr;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(recentTasksController, "getRunningTasks", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1, true);
            return runningTaskInfoArr[0];
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public void registerRecentTasksListener(IRecentTasksListener iRecentTasksListener) {
            RecentTasksController recentTasksController = this.mController;
            RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4();
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4.f$0 = this;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4.f$1 = iRecentTasksListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(recentTasksController, "registerRecentTasksListener", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public void startRecentsTransition(PendingIntent pendingIntent, Intent intent, Bundle bundle, WindowContainerTransaction windowContainerTransaction, IApplicationThread iApplicationThread, IRecentsAnimationRunner iRecentsAnimationRunner) {
            if (this.mController.mTransitionHandler == null) {
                Slog.e(RecentTasksController.TAG, "Used shell-transitions startRecentsTransition without shell-transitions");
                return;
            }
            RecentTasksController recentTasksController = this.mController;
            RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5();
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$0 = pendingIntent;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$1 = intent;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$2 = bundle;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$3 = windowContainerTransaction;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$4 = iApplicationThread;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$5 = iRecentsAnimationRunner;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(recentTasksController, "startRecentsTransition", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.recents.IRecentTasks
        public void unregisterRecentTasksListener(IRecentTasksListener iRecentTasksListener) {
            RecentTasksController recentTasksController = this.mController;
            RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2(1);
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(recentTasksController, "unregisterRecentTasksListener", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2);
        }
    }

    public RecentTasksController(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, TaskStackListenerImpl taskStackListenerImpl, ActivityTaskManager activityTaskManager, Optional<DesktopUserRepositories> optional, TaskStackTransitionObserver taskStackTransitionObserver, ShellExecutor shellExecutor, DesktopState desktopState, DesktopModeCompatPolicy desktopModeCompatPolicy) {
        this.mContext = context;
        this.mShellController = shellController;
        this.mShellCommandHandler = shellCommandHandler;
        this.mActivityTaskManager = activityTaskManager;
        this.mPcFeatureEnabled = context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        this.mTaskStackListener = taskStackListenerImpl;
        this.mDesktopUserRepositories = optional;
        this.mTaskStackTransitionObserver = taskStackTransitionObserver;
        this.mMainExecutor = shellExecutor;
        this.mDesktopState = desktopState;
        this.mDesktopModeCompatPolicy = desktopModeCompatPolicy;
        RecentTasksController$$ExternalSyntheticLambda8 recentTasksController$$ExternalSyntheticLambda8 = new RecentTasksController$$ExternalSyntheticLambda8();
        recentTasksController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(recentTasksController$$ExternalSyntheticLambda8, this);
    }

    public static RecentTasksController create(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, TaskStackListenerImpl taskStackListenerImpl, ActivityTaskManager activityTaskManager, Optional<DesktopUserRepositories> optional, TaskStackTransitionObserver taskStackTransitionObserver, @ShellMainThread ShellExecutor shellExecutor, DesktopState desktopState, DesktopModeCompatPolicy desktopModeCompatPolicy) {
        if (context.getResources().getBoolean(R.bool.config_overrideRemoteViewsActivityTransition)) {
            return new RecentTasksController(context, shellInit, shellController, shellCommandHandler, taskStackListenerImpl, activityTaskManager, optional, taskStackTransitionObserver, shellExecutor, desktopState, desktopModeCompatPolicy);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IRecentTasksImpl(this);
    }

    private void dumpGroupedTasks(List<GroupedTaskInfo> list, String str) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_RECENT_TASKS;
        if (shellProtoLogGroup.isEnabled()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENT_TASKS_enabled[0]) {
                ProtoLogImpl_938057023.v(shellProtoLogGroup, 7180274341902497942L, 0L, String.valueOf(str));
            }
            for (GroupedTaskInfo groupedTaskInfo : list) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENT_TASKS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENT_TASKS, 7716089844938585083L, 0L, String.valueOf(groupedTaskInfo));
                }
            }
        }
    }

    private boolean excludeTaskFromGeneratedList(TaskInfo taskInfo) {
        return taskInfo.getWindowingMode() == 2 || DesktopWallpaperActivity.isWallpaperTask(taskInfo);
    }

    private boolean extractAndAddSplitGroupedTask(TaskInfo taskInfo, Map<Integer, TaskInfo> map, ArrayList<GroupedTaskInfo> arrayList) {
        int i = this.mSplitTasks.get(taskInfo.taskId, -1);
        if (i == -1 || !map.containsKey(Integer.valueOf(i))) {
            return false;
        }
        TaskInfo taskInfo2 = map.get(Integer.valueOf(i));
        map.remove(Integer.valueOf(taskInfo.taskId));
        map.remove(Integer.valueOf(i));
        arrayList.add(GroupedTaskInfo.forSplitTasks(taskInfo, taskInfo2, this.mTaskSplitBoundsMap.get(Integer.valueOf(i))));
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_RECENT_TASKS_enabled[0]) {
            return true;
        }
        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENT_TASKS, -2895495514721930593L, 5L, Long.valueOf(taskInfo.taskId), Long.valueOf(i));
        return true;
    }

    private Desk getOrCreateDesk(int i) {
        Desk desk = this.mTmpDesks.get(Integer.valueOf(i));
        if (desk != null) {
            return desk;
        }
        Desk desk2 = new Desk(i, i != -1 ? this.mDesktopUserRepositories.get().getCurrent().getDisplayForDesk(i) : -1);
        this.mTmpDesks.put(Integer.valueOf(i), desk2);
        return desk2;
    }

    private void initializeDesksMap() {
        this.mTmpDesks.clear();
        if (!this.mDesktopState.canEnterDesktopMode()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENT_TASKS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENT_TASKS, -4009388897485441278L, 0L, null);
            }
        } else {
            if (!this.mDesktopUserRepositories.isPresent()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENT_TASKS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENT_TASKS, 2558438397038247862L, 0L, null);
                    return;
                }
                return;
            }
            Set<Integer> allDeskIds = this.mDesktopUserRepositories.get().getCurrent().getAllDeskIds();
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENT_TASKS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENT_TASKS, -3255919248497427965L, 0L, String.valueOf(allDeskIds));
            }
            Iterator<Integer> it = allDeskIds.iterator();
            while (it.hasNext()) {
                getOrCreateDesk(it.next().intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TaskInfo lambda$generateList$4(TaskInfo taskInfo) {
        return taskInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$0(boolean z) {
        notifyRecentTasksChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onRecentTaskRemovedForAddTask$1(int i, DesktopUserRepositories desktopUserRepositories) {
        desktopUserRepositories.getCurrent().removeTask(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ActivityManager.RunningTaskInfo lambda$onVisibleTasksChanged$2(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo;
    }

    private /* synthetic */ void lambda$registerRecentTasksListener$3() {
        notifyVisibleTasksChanged(this.mVisibleTasks);
    }

    private void notifyRunningTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mListener == null || !shouldEnableRunningTasksForDesktopMode() || runningTaskInfo.realActivity == null || excludeTaskFromGeneratedList(runningTaskInfo)) {
            return;
        }
        try {
            this.mListener.onRunningTaskAppeared(runningTaskInfo);
        } catch (RemoteException e) {
            Slog.w(TAG, "Failed call onRunningTaskAppeared", e);
        }
    }

    private void notifyRunningTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mListener == null || !shouldEnableRunningTasksForDesktopMode() || runningTaskInfo.realActivity == null || excludeTaskFromGeneratedList(runningTaskInfo)) {
            return;
        }
        try {
            this.mListener.onRunningTaskChanged(runningTaskInfo);
        } catch (RemoteException e) {
            Slog.w(TAG, "Failed call onRunningTaskChanged", e);
        }
    }

    private void notifyRunningTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mListener == null || !shouldEnableRunningTasksForDesktopMode() || runningTaskInfo.realActivity == null || excludeTaskFromGeneratedList(runningTaskInfo)) {
            return;
        }
        try {
            this.mListener.onRunningTaskVanished(runningTaskInfo);
        } catch (RemoteException e) {
            Slog.w(TAG, "Failed call onRunningTaskVanished", e);
        }
    }

    private void notifyTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mListener == null || !DesktopModeFlags.ENABLE_TASK_STACK_OBSERVER_IN_SHELL.isTrue() || runningTaskInfo.realActivity == null || excludeTaskFromGeneratedList(runningTaskInfo)) {
            return;
        }
        try {
            this.mListener.onTaskInfoChanged(runningTaskInfo);
        } catch (RemoteException e) {
            Slog.w(TAG, "Failed call onTaskInfoChanged", e);
        }
    }

    private void notifyTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mListener == null || !DesktopModeFlags.ENABLE_TASK_STACK_OBSERVER_IN_SHELL.isTrue() || runningTaskInfo.realActivity == null || excludeTaskFromGeneratedList(runningTaskInfo)) {
            return;
        }
        try {
            this.mListener.onTaskMovedToFront(GroupedTaskInfo.forFullscreenTasks(runningTaskInfo));
        } catch (RemoteException e) {
            Slog.w(TAG, "Failed call onTaskMovedToFront", e);
        }
    }

    private void notifyVisibleTasksChanged(List<? extends ActivityManager.RunningTaskInfo> list) {
        if (this.mListener != null) {
            DesktopModeFlags.ENABLE_TASK_STACK_OBSERVER_IN_SHELL.isTrue();
        }
    }

    private boolean shouldEnableRunningTasksForDesktopMode() {
        return this.mPcFeatureEnabled || this.mDesktopState.canEnterDesktopMode();
    }

    private void updateDeskRepositoryListeners(int i, int i2) {
        if (i == i2 || this.mDesktopUserRepositories.isEmpty()) {
            return;
        }
        DesktopRepository profile = this.mDesktopUserRepositories.get().getProfile(i2);
        if (i != -1) {
            DesktopRepository profile2 = this.mDesktopUserRepositories.get().getProfile(i);
            profile2.removeActiveTasksListener(this);
            profile2.removeDeskChangeListener(this);
        }
        profile.addActiveTaskListener(this);
        profile.addDeskChangeListener(this, this.mMainExecutor);
    }

    public boolean addSplitPair(int i, int i2, SplitBounds splitBounds) {
        SplitScreenUtils.setShouldUpdateRecommendAppList((i == i2 || this.mSplitTasks.get(i, -1) == i2) ? false : true);
        if (i == i2) {
            return false;
        }
        if (this.mSplitTasks.get(i, -1) == i2 && this.mTaskSplitBoundsMap.get(Integer.valueOf(i)).equals(splitBounds)) {
            return false;
        }
        removeSplitPair(i);
        removeSplitPair(i2);
        this.mTaskSplitBoundsMap.remove(Integer.valueOf(i));
        this.mTaskSplitBoundsMap.remove(Integer.valueOf(i2));
        this.mSplitTasks.put(i, i2);
        this.mSplitTasks.put(i2, i);
        this.mTaskSplitBoundsMap.put(Integer.valueOf(i), splitBounds);
        this.mTaskSplitBoundsMap.put(Integer.valueOf(i2), splitBounds);
        notifyRecentTasksChanged();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2920484107003245482L, 5L, Long.valueOf(i), Long.valueOf(i2), String.valueOf(splitBounds));
        }
        return true;
    }

    public RecentTasks asRecentTasks() {
        return this.mImpl;
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        printWriter.println(str + " mListener=" + this.mListener);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("Tasks:");
        printWriter.println(sb.toString());
        ArrayList<GroupedTaskInfo> recentTasks = getRecentTasks(Integer.MAX_VALUE, 2, ActivityManager.getCurrentUser());
        for (int i = 0; i < recentTasks.size(); i++) {
            StringBuilder sbM2 = ChangeList$$ExternalSyntheticOutline0.m(strM);
            sbM2.append(recentTasks.get(i));
            printWriter.println(sbM2.toString());
        }
    }

    public ActivityManager.RecentTaskInfo findTaskInBackground(ComponentName componentName, int i, WindowContainerToken windowContainerToken) {
        if (componentName == null) {
            return null;
        }
        List recentTasks = this.mActivityTaskManager.getRecentTasks(Integer.MAX_VALUE, 2, ActivityManager.getCurrentUser());
        for (int i2 = 0; i2 < recentTasks.size(); i2++) {
            ActivityManager.RecentTaskInfo recentTaskInfo = (ActivityManager.RecentTaskInfo) recentTasks.get(i2);
            if (!recentTaskInfo.isVisible && !recentTaskInfo.token.equals(windowContainerToken) && componentName.equals(recentTaskInfo.baseIntent.getComponent()) && i == recentTaskInfo.userId) {
                return recentTaskInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T extends android.app.TaskInfo> java.util.ArrayList<com.android.wm.shell.shared.GroupedTaskInfo> generateList(java.util.List<T> r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.recents.RecentTasksController.generateList(java.util.List, java.lang.String):java.util.ArrayList");
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    public ArrayList<GroupedTaskInfo> getRecentTasks(int i, int i2, int i3) {
        return generateList(this.mActivityTaskManager.getRecentTasks(i, i2, i3), "getRecentTasks");
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public SplitBounds getSplitBoundsForTaskId(int i) {
        if (i == -1) {
            return null;
        }
        SplitBounds splitBounds = this.mTaskSplitBoundsMap.get(Integer.valueOf(i));
        if (splitBounds != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2099540702148572685L, 21L, Long.valueOf(i), Long.valueOf(splitBounds.leftTopTaskId), Long.valueOf(splitBounds.rightBottomTaskId));
                return splitBounds;
            }
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1069799039355308561L, 1L, Long.valueOf(i));
        }
        return splitBounds;
    }

    public ActivityManager.RunningTaskInfo getTopRunningTask(WindowContainerToken windowContainerToken) {
        List tasks = this.mActivityTaskManager.getTasks(2, false);
        for (int i = 0; i < tasks.size(); i++) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) tasks.get(i);
            if (!runningTaskInfo.token.equals(windowContainerToken)) {
                return runningTaskInfo;
            }
        }
        return null;
    }

    public boolean hasRecentTasksListener() {
        return this.mListener != null;
    }

    public void notifyRecentTasksChanged() {
        if (DEBUG) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("notifyRecentTasksChanged. is listener null:");
            sb.append(this.mListener == null);
            Slog.d(str, sb.toString());
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENT_TASKS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENT_TASKS, -1654962621925607965L, 0L, null);
        }
        IRecentTasksListener iRecentTasksListener = this.mListener;
        if (iRecentTasksListener == null) {
            return;
        }
        try {
            iRecentTasksListener.onRecentTasksChanged();
        } catch (RemoteException e) {
            Slog.w(TAG, "Failed call notifyRecentTasksChanged", e);
        }
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public void onActiveDeskChanged(int i, int i2, int i3) {
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.ActiveTasksListener
    public void onActiveTasksChanged(int i) {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public void onCanCreateDesksChanged(boolean z) {
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public void onDeskAdded(int i, int i2) {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public void onDeskRemoved(int i, int i2) {
        notifyRecentTasksChanged();
    }

    @RequiresPermission("android.permission.SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE")
    public void onInit() {
        ShellController shellController = this.mShellController;
        RecentTasksController$$ExternalSyntheticLambda0 recentTasksController$$ExternalSyntheticLambda0 = new RecentTasksController$$ExternalSyntheticLambda0();
        recentTasksController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IRecentTasks.DESCRIPTOR, recentTasksController$$ExternalSyntheticLambda0, this);
        int currentUserId = this.mShellController.getCurrentUserId();
        this.mUserId = currentUserId;
        updateDeskRepositoryListeners(-1, currentUserId);
        this.mShellController.addUserChangeListener(this);
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        RecentTasksController$$ExternalSyntheticLambda1 recentTasksController$$ExternalSyntheticLambda1 = new RecentTasksController$$ExternalSyntheticLambda1();
        recentTasksController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(recentTasksController$$ExternalSyntheticLambda1, this);
        this.mShellCommandHandler.addCommandCallback("recents", this.mRecentsShellCommandHandler, this);
        this.mTaskStackListener.addListener(this);
        this.mTaskStackTransitionObserver.addTaskStackTransitionObserverListener(this, this.mMainExecutor);
        KeyguardManager keyguardManager = (KeyguardManager) this.mContext.getSystemService(KeyguardManager.class);
        ShellExecutor shellExecutor = this.mMainExecutor;
        RecentTasksController$$ExternalSyntheticLambda2 recentTasksController$$ExternalSyntheticLambda2 = new RecentTasksController$$ExternalSyntheticLambda2();
        recentTasksController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        keyguardManager.addKeyguardLockedStateListener(shellExecutor, recentTasksController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public void onRecentTaskListUpdated() {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public void onRecentTaskRemovedForAddTask(int i) {
        Optional<DesktopUserRepositories> optional = this.mDesktopUserRepositories;
        RecentTasksController$$ExternalSyntheticLambda3 recentTasksController$$ExternalSyntheticLambda3 = new RecentTasksController$$ExternalSyntheticLambda3();
        recentTasksController$$ExternalSyntheticLambda3.f$0 = i;
        VarHandle.storeStoreFence();
        optional.ifPresent(recentTasksController$$ExternalSyntheticLambda3);
    }

    public void onTaskAdded(ActivityManager.RunningTaskInfo runningTaskInfo) {
        notifyRunningTaskAppeared(runningTaskInfo);
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public void onTaskAppearingInDesk(int i, int i2, int i3) {
    }

    @Override // com.android.wm.shell.recents.TaskStackTransitionObserver.TaskStackTransitionObserverListener
    public void onTaskChangedThroughTransition(ActivityManager.RunningTaskInfo runningTaskInfo) {
        notifyTaskInfoChanged(runningTaskInfo);
    }

    @Override // com.android.wm.shell.recents.TaskStackTransitionObserver.TaskStackTransitionObserverListener
    public void onTaskMovedToFrontThroughTransition(ActivityManager.RunningTaskInfo runningTaskInfo) {
        notifyTaskMovedToFront(runningTaskInfo);
    }

    public void onTaskRemoved(ActivityManager.RunningTaskInfo runningTaskInfo) {
        removeSplitPair(runningTaskInfo.taskId);
        notifyRunningTaskVanished(runningTaskInfo);
        notifyRecentTasksChanged();
    }

    public void onTaskRunningInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        notifyRecentTasksChanged();
        notifyRunningTaskChanged(runningTaskInfo);
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public void onTaskStackChanged() {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserChanged(int i, Context context) {
        int i2 = this.mUserId;
        this.mUserId = i;
        updateDeskRepositoryListeners(i2, i);
    }

    @Override // com.android.wm.shell.recents.TaskStackTransitionObserver.TaskStackTransitionObserverListener
    public void onVisibleTasksChanged(List<? extends ActivityManager.RunningTaskInfo> list) {
        this.mVisibleTasks.clear();
        this.mVisibleTasks.addAll(list);
        this.mVisibleTasksMap.clear();
        this.mVisibleTasksMap.putAll((Map) this.mVisibleTasks.stream().collect(Collectors.toMap(new RecentTasksController$$ExternalSyntheticLambda4(0), new RecentTasksController$$ExternalSyntheticLambda4(1))));
        notifyVisibleTasksChanged(this.mVisibleTasks);
    }

    public void registerRecentTasksListener(IRecentTasksListener iRecentTasksListener) {
        this.mListener = iRecentTasksListener;
    }

    public void removeAllVisibleRecentTasks() {
        ActivityTaskManager.getService().removeAllVisibleRecentTasks();
    }

    public boolean removeBackgroundTask(int i) {
        return this.mActivityTaskManager.removeTask(i);
    }

    public void removeSplitPair(int i) {
        int i2 = this.mSplitTasks.get(i, -1);
        if (i2 != -1) {
            this.mSplitTasks.delete(i);
            this.mSplitTasks.delete(i2);
            this.mTaskSplitBoundsMap.remove(Integer.valueOf(i));
            this.mTaskSplitBoundsMap.remove(Integer.valueOf(i2));
            notifyRecentTasksChanged();
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2481655932528676172L, 5L, Long.valueOf(i), Long.valueOf(i2));
            }
        }
    }

    public void setTransitionHandler(RecentsTransitionHandler recentsTransitionHandler) {
        this.mTransitionHandler = recentsTransitionHandler;
    }

    public void unregisterRecentTasksListener() {
        this.mListener = null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    /* loaded from: classes4.dex */
    class RecentTasksImpl implements RecentTasks {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.recents.RecentTasksController$RecentTasksImpl$1, reason: invalid class name */
        /* loaded from: classes2.dex */
        class AnonymousClass1 implements RecentsTransitionStateListener {
            final /* synthetic */ Executor val$executor;
            final /* synthetic */ Consumer val$listener;

            public AnonymousClass1(RecentTasksImpl recentTasksImpl, Executor executor, Consumer consumer) {
                this.val$executor = executor;
                this.val$listener = consumer;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$onTransitionStateChanged$0(Consumer consumer, int i) {
                consumer.accept(Boolean.valueOf(RecentsTransitionStateListener.isAnimating(i)));
            }

            @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
            public void onTransitionStateChanged(int i, int i2) {
                Executor executor = this.val$executor;
                Consumer consumer = this.val$listener;
                RecentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0 recentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0 = new RecentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0();
                recentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0.f$0 = consumer;
                recentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                executor.execute(recentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0);
            }
        }

        private RecentTasksImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addAnimationStateListener$2(Executor executor, Consumer consumer) {
            if (RecentTasksController.this.mTransitionHandler == null) {
                return;
            }
            RecentTasksController.this.mTransitionHandler.addTransitionStateListener(new AnonymousClass1(this, executor, consumer));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$getRecentTasks$0(Consumer consumer, List list) {
            consumer.accept(list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$getRecentTasks$1(int i, int i2, int i3, Executor executor, Consumer consumer) {
            ArrayList<GroupedTaskInfo> recentTasks = RecentTasksController.this.getRecentTasks(i, i2, i3);
            RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0 recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0 = new RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0(0);
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0.f$0 = consumer;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0.f$1 = recentTasks;
            VarHandle.storeStoreFence();
            executor.execute(recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setTransitionBackgroundColor$3(Color color) {
            if (RecentTasksController.this.mTransitionHandler == null) {
                return;
            }
            RecentTasksController.this.mTransitionHandler.setTransitionBackgroundColor(color);
        }

        @Override // com.android.wm.shell.recents.RecentTasks
        public void addAnimationStateListener(Executor executor, Consumer<Boolean> consumer) {
            ShellExecutor shellExecutor = RecentTasksController.this.mMainExecutor;
            RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1 recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1 = new RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1();
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1.f$0 = this;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1.f$1 = executor;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1.f$2 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.recents.RecentTasks
        public void getRecentTasks(int i, int i2, int i3, Executor executor, Consumer<List<GroupedTaskInfo>> consumer) {
            ShellExecutor shellExecutor = RecentTasksController.this.mMainExecutor;
            RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2 recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2 = new RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2();
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$0 = this;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$1 = i;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$2 = i2;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$3 = i3;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$4 = executor;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$5 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.recents.RecentTasks
        public void setTransitionBackgroundColor(Color color) {
            ShellExecutor shellExecutor = RecentTasksController.this.mMainExecutor;
            RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0 recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0 = new RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0(1);
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0.f$0 = this;
            recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0.f$1 = color;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ RecentTasksImpl(int i, RecentTasksController recentTasksController) {
            this();
        }
    }

    public ActivityManager.RecentTaskInfo findTaskInBackground(int i) {
        List recentTasks = this.mActivityTaskManager.getRecentTasks(Integer.MAX_VALUE, 2, ActivityManager.getCurrentUser());
        for (int i2 = 0; i2 < recentTasks.size(); i2++) {
            ActivityManager.RecentTaskInfo recentTaskInfo = (ActivityManager.RecentTaskInfo) recentTasks.get(i2);
            if (!recentTaskInfo.isVisible && i == recentTaskInfo.taskId) {
                return recentTaskInfo;
            }
        }
        return null;
    }
}
