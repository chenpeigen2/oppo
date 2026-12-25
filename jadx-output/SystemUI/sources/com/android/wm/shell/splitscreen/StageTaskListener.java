package com.android.wm.shell.splitscreen;

import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.ArraySet;
import android.util.Slog;
import android.util.SparseArray;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.TaskCreationParams;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.ArrayUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import com.android.wm.shell.RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.common.SurfaceUtils;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class StageTaskListener implements ShellTaskOrganizer.TaskListener {
    private static final String TAG = "StageTaskListener";
    private final Optional<BubbleHelper> mBubbleHelper;
    private final StageListenerCallbacks mCallbacks;
    private final Context mContext;
    protected SurfaceControl mDimLayer;
    private StageTaskListenerExt mExtImpl;
    private final IconProvider mIconProvider;

    @SplitScreen.StageType
    private final int mId;
    private boolean mIsActive;
    protected SurfaceControl mRootLeash;
    protected ActivityManager.RunningTaskInfo mRootTaskInfo;
    private SplitDecorManager mSplitDecorManager;
    private final SyncTransactionQueue mSyncQueue;
    private final Optional<WindowDecorViewModel> mWindowDecorViewModel;
    boolean mHasRootTask = false;
    boolean mVisible = false;
    boolean mHasChildren = false;
    protected SparseArray<ActivityManager.RunningTaskInfo> mChildrenTaskInfo = new SparseArray<>();
    private final SparseArray<SurfaceControl> mChildrenLeashes = new SparseArray<>();
    private final ArraySet<Integer> mChildrenToBeVanished = new ArraySet<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface StageListenerCallbacks {
        void onChildTaskMovedToBubble(StageTaskListener stageTaskListener, int i);

        void onChildTaskStatusChanged(StageTaskListener stageTaskListener, int i, boolean z, boolean z2);

        void onNoLongerSupportMultiWindow(StageTaskListener stageTaskListener, ActivityManager.RunningTaskInfo runningTaskInfo);

        void onRootTaskAppeared();

        void onRootTaskVanished();

        void onStageVisibilityChanged(StageTaskListener stageTaskListener);
    }

    public StageTaskListener(Context context, ShellTaskOrganizer shellTaskOrganizer, int i, StageListenerCallbacks stageListenerCallbacks, SyncTransactionQueue syncTransactionQueue, IconProvider iconProvider, Optional<WindowDecorViewModel> optional, int i2, Optional<BubbleController> optional2) {
        this.mContext = context;
        this.mCallbacks = stageListenerCallbacks;
        this.mSyncQueue = syncTransactionQueue;
        this.mIconProvider = iconProvider;
        this.mWindowDecorViewModel = optional;
        this.mBubbleHelper = optional2.map(new StageTaskListener$$ExternalSyntheticLambda3(1));
        shellTaskOrganizer.createTask(new TaskCreationParams.Builder().setName(SplitScreen.stageTypeToString(i2).toLowerCase()).setDisplayId(i).setWindowingMode(6).build(), this);
        this.mId = i2;
        this.mExtImpl = new StageTaskListenerExt(context, this, syncTransactionQueue);
    }

    private boolean contains(Predicate<ActivityManager.RunningTaskInfo> predicate) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mRootTaskInfo;
        return (runningTaskInfo != null && predicate.test(runningTaskInfo)) || getChildTaskInfo(predicate) != null;
    }

    private void evictChild(WindowContainerTransaction windowContainerTransaction, TaskInfo taskInfo, String str) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -3695904694340013459L, 17L, Long.valueOf(taskInfo.taskId), String.valueOf(str), Long.valueOf(taskInfo.displayId));
        }
        taskInfo.isVisible = false;
        taskInfo.isVisibleRequested = false;
        windowContainerTransaction.reparent(taskInfo.token, (WindowContainerToken) null, false);
    }

    private SurfaceControl findTaskSurface(int i) {
        if (this.mRootTaskInfo.taskId == i) {
            return this.mRootLeash;
        }
        if (this.mChildrenLeashes.contains(i)) {
            return this.mChildrenLeashes.get(i);
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "There is no surface for taskId="));
        return null;
    }

    private List<ActivityManager.RunningTaskInfo> getAllChildTaskInfos(Predicate<ActivityManager.RunningTaskInfo> predicate) {
        ArrayList arrayList = new ArrayList();
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mChildrenTaskInfo.valueAt(size);
            if (predicate.test(runningTaskInfoValueAt)) {
                arrayList.add(runningTaskInfoValueAt);
            }
        }
        return arrayList;
    }

    @Nullable
    private ActivityManager.RunningTaskInfo getChildTaskInfo(Predicate<ActivityManager.RunningTaskInfo> predicate) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mChildrenTaskInfo.valueAt(size);
            if (predicate.test(runningTaskInfoValueAt)) {
                return runningTaskInfoValueAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$containsContainer$1(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.token.asBinder() == iBinder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$containsToken$0(WindowContainerToken windowContainerToken, ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.token.equals(windowContainerToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getAllVisibleChildTaskIds$3(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.isVisible && runningTaskInfo.isVisibleRequested && runningTaskInfo.taskId != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getAllVisibleChildTaskIds$4(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return Integer.valueOf(runningTaskInfo.taskId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getTopChildTaskId$6(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.topActivityInfo != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getTopChildTaskUid$5(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.topActivityInfo != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getTopVisibleChildTaskId$2(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.isVisible && runningTaskInfo.isVisibleRequested;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskAppeared$8(SurfaceControl.Transaction transaction) {
        this.mDimLayer = SurfaceUtils.makeDimLayer(transaction, this.mRootLeash, "Dim layer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskVanished$11(SurfaceControl.Transaction transaction) {
        transaction.remove(this.mDimLayer);
        this.mSplitDecorManager.release(transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onTaskVanished$12(ActivityManager.RunningTaskInfo runningTaskInfo, BubbleHelper bubbleHelper) {
        return Boolean.valueOf(bubbleHelper.isAppBubbleTask(runningTaskInfo));
    }

    public void activate(WindowContainerTransaction windowContainerTransaction, boolean z) {
        if (this.mIsActive) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1229395835454307803L, 3L, Boolean.valueOf(z), String.valueOf(SplitScreen.stageTypeToString(this.mId)));
        }
        if (z) {
            reparentTopTask(windowContainerTransaction);
        }
        this.mIsActive = true;
    }

    public void addTask(ActivityManager.RunningTaskInfo runningTaskInfo, WindowContainerTransaction windowContainerTransaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5914549992674768572L, 1L, Long.valueOf(runningTaskInfo.taskId));
        }
        windowContainerTransaction.setWindowingMode(runningTaskInfo.token, 0).setBounds(runningTaskInfo.token, (Rect) null);
        windowContainerTransaction.reparent(runningTaskInfo.token, this.mRootTaskInfo.token, true);
    }

    public boolean areAllTasksToBeVanished() {
        for (int i = 0; i < this.mChildrenTaskInfo.size(); i++) {
            if (!this.mChildrenToBeVanished.contains(Integer.valueOf(this.mChildrenTaskInfo.valueAt(i).taskId))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        builder.setParent(findTaskSurface(i));
    }

    public boolean containsContainer(IBinder iBinder) {
        StageTaskListener$$ExternalSyntheticLambda5 stageTaskListener$$ExternalSyntheticLambda5 = new StageTaskListener$$ExternalSyntheticLambda5(1);
        stageTaskListener$$ExternalSyntheticLambda5.f$0 = iBinder;
        VarHandle.storeStoreFence();
        return contains(stageTaskListener$$ExternalSyntheticLambda5);
    }

    public boolean containsTask(int i) {
        return this.mChildrenTaskInfo.contains(i);
    }

    public boolean containsToken(WindowContainerToken windowContainerToken) {
        StageTaskListener$$ExternalSyntheticLambda5 stageTaskListener$$ExternalSyntheticLambda5 = new StageTaskListener$$ExternalSyntheticLambda5(0);
        stageTaskListener$$ExternalSyntheticLambda5.f$0 = windowContainerToken;
        VarHandle.storeStoreFence();
        return contains(stageTaskListener$$ExternalSyntheticLambda5);
    }

    public void deactivate(WindowContainerTransaction windowContainerTransaction, boolean z, @Nullable WindowContainerToken windowContainerToken) {
        if (this.mIsActive) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3842565199568450392L, 3L, Boolean.valueOf(z), String.valueOf(this.mRootTaskInfo), String.valueOf(SplitScreen.stageTypeToString(this.mId)));
            }
            this.mIsActive = false;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mRootTaskInfo;
            if (runningTaskInfo == null) {
                return;
            }
            windowContainerTransaction.reparentTasks(runningTaskInfo.token, windowContainerToken, (int[]) null, (int[]) null, z);
        }
    }

    public void doForAllChildTaskInfos(Consumer<ActivityManager.RunningTaskInfo> consumer) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            consumer.accept(this.mChildrenTaskInfo.valueAt(size));
        }
    }

    public void doForAllChildTasks(Consumer<Integer> consumer) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            consumer.accept(Integer.valueOf(this.mChildrenTaskInfo.valueAt(size).taskId));
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void dump(PrintWriter printWriter, String str) {
        String strConcat = (str + "  ").concat("  ");
        if (this.mChildrenTaskInfo.size() > 0) {
            printWriter.println(str + "Children list:");
            for (int size = this.mChildrenTaskInfo.size() + (-1); size >= 0; size += -1) {
                ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mChildrenTaskInfo.valueAt(size);
                printWriter.println(strConcat + "Task#" + size + " taskID=" + runningTaskInfoValueAt.taskId + " baseActivity=" + runningTaskInfoValueAt.baseActivity);
            }
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(Bundler$$ExternalSyntheticOutline0.m16m(str, "mHasRootTask="), this.mHasRootTask, printWriter, str, "mVisible="), this.mVisible, printWriter, str, "mHasChildren="), this.mHasChildren, printWriter);
    }

    public void evictAllChildren(WindowContainerTransaction windowContainerTransaction) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            evictChild(windowContainerTransaction, this.mChildrenTaskInfo.valueAt(size), KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_ALL);
        }
    }

    public void evictInvisibleChildren(WindowContainerTransaction windowContainerTransaction) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mChildrenTaskInfo.valueAt(size);
            if (!runningTaskInfoValueAt.isVisible) {
                evictChild(windowContainerTransaction, runningTaskInfoValueAt, "invisible");
            }
        }
    }

    public void evictNonOpeningChildren(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowContainerTransaction windowContainerTransaction) {
        SparseArray<ActivityManager.RunningTaskInfo> sparseArrayClone = this.mChildrenTaskInfo.clone();
        for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
            if (remoteAnimationTarget.mode == 0) {
                sparseArrayClone.remove(remoteAnimationTarget.taskId);
            }
        }
        for (int size = sparseArrayClone.size() - 1; size >= 0; size--) {
            evictChild(windowContainerTransaction, sparseArrayClone.valueAt(size), "non-opening");
        }
    }

    public void evictOtherChildren(WindowContainerTransaction windowContainerTransaction, Set<Integer> set) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mChildrenTaskInfo.valueAt(size);
            if (!set.contains(Integer.valueOf(runningTaskInfoValueAt.taskId))) {
                evictChild(windowContainerTransaction, runningTaskInfoValueAt, "other_" + SplitScreen.stageTypeToString(this.mId));
            }
        }
    }

    public void fadeOutDecor(Runnable runnable) {
        SplitDecorManager splitDecorManager = this.mSplitDecorManager;
        if (splitDecorManager != null) {
            splitDecorManager.fadeOutDecor(runnable, false);
        } else {
            runnable.run();
        }
    }

    public List<Integer> getAllVisibleChildTaskIds() {
        return (List) getAllChildTaskInfos(new StageTaskListener$$ExternalSyntheticLambda1(4)).stream().map(new StageTaskListener$$ExternalSyntheticLambda3(0)).collect(Collectors.toList());
    }

    public int getChildCount() {
        return this.mChildrenTaskInfo.size();
    }

    public SplitDecorManager getDecorManager() {
        return this.mSplitDecorManager;
    }

    public SurfaceControl getDimLayer() {
        return this.mDimLayer;
    }

    public StageTaskListenerExt getExtImpl() {
        return this.mExtImpl;
    }

    @SplitScreen.StageType
    public int getId() {
        return this.mId;
    }

    public SurfaceControl getRootLeash() {
        return this.mRootLeash;
    }

    public ActivityManager.RunningTaskInfo getRunningTaskInfo() {
        return this.mRootTaskInfo;
    }

    public SplitDecorManager getSplitDecorManager() {
        return this.mSplitDecorManager;
    }

    public int getTopChildTaskId() {
        ActivityManager.RunningTaskInfo childTaskInfo = getChildTaskInfo(new StageTaskListener$$ExternalSyntheticLambda1(1));
        if (childTaskInfo != null) {
            return childTaskInfo.taskId;
        }
        return -1;
    }

    public int getTopChildTaskUid() {
        ActivityManager.RunningTaskInfo childTaskInfo = getChildTaskInfo(new StageTaskListener$$ExternalSyntheticLambda1(0));
        if (childTaskInfo != null) {
            return childTaskInfo.topActivityInfo.applicationInfo.uid;
        }
        return 0;
    }

    public int getTopVisibleChildTaskId() {
        ActivityManager.RunningTaskInfo childTaskInfo = getChildTaskInfo(new StageTaskListener$$ExternalSyntheticLambda1(2));
        if (childTaskInfo != null) {
            return childTaskInfo.taskId;
        }
        return -1;
    }

    public boolean isActive() {
        return this.mIsActive;
    }

    public boolean isFocused() {
        return contains(new StageTaskListener$$ExternalSyntheticLambda1(3));
    }

    public boolean isRootTaskId(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mRootTaskInfo;
        return runningTaskInfo != null && runningTaskInfo.taskId == i;
    }

    public void markToBeVanished(int i) {
        if (this.mChildrenTaskInfo.contains(i)) {
            this.mChildrenToBeVanished.add(Integer.valueOf(i));
        }
    }

    public void onResized(SurfaceControl.Transaction transaction) {
        SplitDecorManager splitDecorManager = this.mSplitDecorManager;
        if (splitDecorManager != null) {
            splitDecorManager.onResized(transaction, null);
        }
    }

    public void onResizing(Rect rect, Rect rect2, Rect rect3, SurfaceControl.Transaction transaction, int i, int i2, boolean z) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        SplitDecorManager splitDecorManager = this.mSplitDecorManager;
        if (splitDecorManager == null || (runningTaskInfo = this.mRootTaskInfo) == null) {
            return;
        }
        splitDecorManager.onResizing(runningTaskInfo, rect, rect2, rect3, transaction, i, i2, z);
    }

    public void onSplitScreenListenerRegistered(SplitScreen.SplitScreenListener splitScreenListener, @SplitScreen.StageType int i) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            int iKeyAt = this.mChildrenTaskInfo.keyAt(size);
            splitScreenListener.onTaskStageChanged(iKeyAt, i, this.mChildrenTaskInfo.get(iKeyAt).isVisible);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6591311030037393859L, 1045L, Long.valueOf(runningTaskInfo.taskId), Long.valueOf(runningTaskInfo.parentTaskId), Long.valueOf(this.mRootTaskInfo != null ? r3.taskId : -1L), String.valueOf(SplitScreen.stageTypeToString(this.mId)), String.valueOf(runningTaskInfo.baseActivity), Long.valueOf(runningTaskInfo.displayId));
        }
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mRootTaskInfo;
        boolean z = false;
        z = false;
        if (runningTaskInfo2 != null) {
            if (runningTaskInfo.parentTaskId != runningTaskInfo2.taskId) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append("\n Unknown task: ");
                sb.append(runningTaskInfo);
                RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, "\n mRootTaskInfo: ", this.mRootTaskInfo);
                return;
            }
            int i = runningTaskInfo.taskId;
            this.mChildrenLeashes.put(i, surfaceControl);
            this.mChildrenTaskInfo.put(i, runningTaskInfo);
            StageListenerCallbacks stageListenerCallbacks = this.mCallbacks;
            if (runningTaskInfo.isVisible && runningTaskInfo.isVisibleRequested) {
                z = true;
            }
            stageListenerCallbacks.onChildTaskStatusChanged(this, i, true, z);
            return;
        }
        this.mRootLeash = surfaceControl;
        this.mRootTaskInfo = runningTaskInfo;
        this.mSplitDecorManager = new SplitDecorManager(this.mRootTaskInfo.configuration, this.mIconProvider);
        this.mHasRootTask = true;
        this.mCallbacks.onRootTaskAppeared();
        boolean z2 = this.mVisible;
        boolean z3 = this.mRootTaskInfo.isVisible;
        if (z2 != z3) {
            this.mVisible = z3;
            this.mCallbacks.onStageVisibilityChanged(this);
        }
        try {
            SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
            StageTaskListener$$ExternalSyntheticLambda0 stageTaskListener$$ExternalSyntheticLambda0 = new StageTaskListener$$ExternalSyntheticLambda0(z ? 1 : 0);
            stageTaskListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(stageTaskListener$$ExternalSyntheticLambda0);
        } catch (Exception e) {
            Slog.e(TAG, "Failed to create dim layer", e);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3426350453786164527L, 65L, Long.valueOf(runningTaskInfo.taskId), String.valueOf(runningTaskInfo.baseActivity), String.valueOf(SplitScreen.stageTypeToString(this.mId)), Long.valueOf(runningTaskInfo.displayId));
        }
        int i = this.mRootTaskInfo.taskId;
        int i2 = 0;
        if (i == runningTaskInfo.taskId) {
            this.mRootTaskInfo = runningTaskInfo;
        } else {
            if (runningTaskInfo.parentTaskId != i) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append("\n Unknown task: ");
                sb.append(runningTaskInfo);
                RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, "\n mRootTaskInfo: ", this.mRootTaskInfo);
                return;
            }
            if (!runningTaskInfo.supportsMultiWindowWithoutConstraints || !ArrayUtils.contains(SplitScreenConstants.CONTROLLED_ACTIVITY_TYPES, runningTaskInfo.getActivityType()) || !ArrayUtils.contains(SplitScreenConstants.CONTROLLED_WINDOWING_MODES_WHEN_ACTIVE, runningTaskInfo.getWindowingMode())) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7433162081713664033L, 5L, Long.valueOf(runningTaskInfo.taskId), Long.valueOf(runningTaskInfo.displayId));
                }
                this.mCallbacks.onNoLongerSupportMultiWindow(this, runningTaskInfo);
                return;
            }
            this.mChildrenTaskInfo.put(runningTaskInfo.taskId, runningTaskInfo);
            this.mCallbacks.onChildTaskStatusChanged(this, runningTaskInfo.taskId, true, runningTaskInfo.isVisible && runningTaskInfo.isVisibleRequested);
        }
        Optional<WindowDecorViewModel> optional = this.mWindowDecorViewModel;
        StageTaskListener$$ExternalSyntheticLambda4 stageTaskListener$$ExternalSyntheticLambda4 = new StageTaskListener$$ExternalSyntheticLambda4(i2);
        stageTaskListener$$ExternalSyntheticLambda4.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageTaskListener$$ExternalSyntheticLambda4);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1870016419652160187L, 17L, Long.valueOf(runningTaskInfo.taskId), String.valueOf(SplitScreen.stageTypeToString(this.mId)), Long.valueOf(runningTaskInfo.displayId));
        }
        int i2 = runningTaskInfo.taskId;
        Optional<WindowDecorViewModel> optional = this.mWindowDecorViewModel;
        StageTaskListener$$ExternalSyntheticLambda4 stageTaskListener$$ExternalSyntheticLambda4 = new StageTaskListener$$ExternalSyntheticLambda4(i);
        stageTaskListener$$ExternalSyntheticLambda4.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageTaskListener$$ExternalSyntheticLambda4);
        if (this.mRootTaskInfo.taskId == i2) {
            this.mHasRootTask = false;
            this.mVisible = false;
            this.mHasChildren = false;
            this.mCallbacks.onRootTaskVanished();
            this.mRootTaskInfo = null;
            this.mRootLeash = null;
            SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
            StageTaskListener$$ExternalSyntheticLambda0 stageTaskListener$$ExternalSyntheticLambda0 = new StageTaskListener$$ExternalSyntheticLambda0(i);
            stageTaskListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(stageTaskListener$$ExternalSyntheticLambda0);
            return;
        }
        if (!this.mChildrenTaskInfo.contains(i2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append("\n Unknown task: ");
            sb.append(runningTaskInfo);
            RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, "\n mRootTaskInfo: ", this.mRootTaskInfo);
            return;
        }
        this.mChildrenTaskInfo.remove(i2);
        this.mChildrenLeashes.remove(i2);
        this.mChildrenToBeVanished.remove(Integer.valueOf(i2));
        Optional<BubbleHelper> optional2 = this.mBubbleHelper;
        StageTaskListener$$ExternalSyntheticLambda10 stageTaskListener$$ExternalSyntheticLambda10 = new StageTaskListener$$ExternalSyntheticLambda10();
        stageTaskListener$$ExternalSyntheticLambda10.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        boolean zBooleanValue = ((Boolean) optional2.map(stageTaskListener$$ExternalSyntheticLambda10).orElse(Boolean.FALSE)).booleanValue();
        StageListenerCallbacks stageListenerCallbacks = this.mCallbacks;
        if (zBooleanValue) {
            stageListenerCallbacks.onChildTaskMovedToBubble(this, i2);
        } else {
            stageListenerCallbacks.onChildTaskStatusChanged(this, i2, false, runningTaskInfo.isVisible);
        }
    }

    public boolean removeAllTasks(WindowContainerTransaction windowContainerTransaction, boolean z, @Nullable WindowContainerToken windowContainerToken) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7445483628048563389L, 13L, Long.valueOf(this.mChildrenTaskInfo.size()), Boolean.valueOf(z), String.valueOf(SplitScreen.stageTypeToString(this.mId)));
        }
        if (this.mChildrenTaskInfo.size() == 0) {
            return false;
        }
        windowContainerTransaction.reparentTasks(this.mRootTaskInfo.token, windowContainerToken, (int[]) null, (int[]) null, z);
        return true;
    }

    public boolean removeTask(int i, WindowContainerToken windowContainerToken, WindowContainerTransaction windowContainerTransaction) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mChildrenTaskInfo.get(i);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3759293393874466908L, 13L, Long.valueOf(i), Boolean.valueOf(runningTaskInfo != null));
        }
        if (runningTaskInfo == null) {
            return false;
        }
        windowContainerTransaction.reparent(runningTaskInfo.token, windowContainerToken, false);
        return true;
    }

    public void reorderChild(int i, boolean z, WindowContainerTransaction windowContainerTransaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6886836137248017372L, 13L, Long.valueOf(i), Boolean.valueOf(z));
        }
        if (containsTask(i)) {
            windowContainerTransaction.reorder(this.mChildrenTaskInfo.get(i).token, z);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void reparentChildSurfaceToTask(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        transaction.reparent(surfaceControl, findTaskSurface(i));
    }

    public void reparentTopTask(WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.reparentTasks((WindowContainerToken) null, this.mRootTaskInfo.token, SplitScreenConstants.CONTROLLED_WINDOWING_MODES, SplitScreenConstants.CONTROLLED_ACTIVITY_TYPES, true, true, true);
    }

    public void resetBounds(WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.setBounds(this.mRootTaskInfo.token, (Rect) null);
        windowContainerTransaction.setAppBounds(this.mRootTaskInfo.token, (Rect) null);
        windowContainerTransaction.setSmallestScreenWidthDp(this.mRootTaskInfo.token, 0);
        windowContainerTransaction.setScreenSizeDp(this.mRootTaskInfo.token, 0, 0);
    }

    public void screenshotIfNeeded(SurfaceControl.Transaction transaction) {
        SplitDecorManager splitDecorManager = this.mSplitDecorManager;
        if (splitDecorManager != null) {
            splitDecorManager.screenshotIfNeeded(transaction);
        }
    }

    public String toString() {
        return TAG + "(mId=" + SplitScreen.stageTypeToString(this.mId) + ", mVisible=" + this.mVisible + ", mActive=" + this.mIsActive + ", mHasRootTask=" + this.mHasRootTask + ", childSize=" + this.mChildrenTaskInfo.size() + ")";
    }

    public void evictChild(WindowContainerTransaction windowContainerTransaction, int i, String str) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mChildrenTaskInfo.get(i);
        if (runningTaskInfo != null) {
            evictChild(windowContainerTransaction, runningTaskInfo, str);
        }
    }

    public void deactivate(WindowContainerTransaction windowContainerTransaction) {
        deactivate(windowContainerTransaction, false, null);
    }
}
