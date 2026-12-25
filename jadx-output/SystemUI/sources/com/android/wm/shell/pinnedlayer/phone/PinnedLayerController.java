package com.android.wm.shell.pinnedlayer.phone;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.IRemoteCallback;
import android.os.RemoteException;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.WindowDragTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.ActiveTransition;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskRepositionAnimationListener;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PinnedLayerController implements Transitions.TransitionObserver {
    private Integer currentPinnedTaskId;
    private final ShellDesktopState desktopState;
    private final MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController;
    private final PinnedLayerPresentationController presentationController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final RootTaskDisplayAreaOrganizer taskDisplayAreaOrganizer;
    private final TransactionPool transactionPool;
    private final Transitions transitions;
    private final WindowDragTransitionHandler windowDragTransitionHandler;
    private final PinnedWindowRepositionAnimationHandler windowRepositionAnimationHandler;
    private final PinnedWindowRepositionAnimator windowRepositionAnimator;
    private final Set<Integer> pinnedTasks = new LinkedHashSet();
    private final Set<PinnedTasksListener> pinnedTasksListeners = new LinkedHashSet();
    private final Map<IBinder, Set<ActiveTransition>> activeTransitions = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface PinnedTasksListener {
        void onPinnedTasksAdded(TaskInfo taskInfo);

        void onPinnedTasksRemoved(TaskInfo taskInfo);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class UnpinStrategy {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UnpinStrategy[] $VALUES;
        public static final UnpinStrategy HIDE = new UnpinStrategy("HIDE", 0);
        public static final UnpinStrategy CLOSE = new UnpinStrategy("CLOSE", 1);
        public static final UnpinStrategy CLEAN = new UnpinStrategy("CLEAN", 2);

        private static final /* synthetic */ UnpinStrategy[] $values() {
            return new UnpinStrategy[]{HIDE, CLOSE, CLEAN};
        }

        static {
            UnpinStrategy[] unpinStrategyArr$values = $values();
            $VALUES = unpinStrategyArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(unpinStrategyArr$values);
        }

        private UnpinStrategy(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static UnpinStrategy valueOf(String str) {
            return (UnpinStrategy) Enum.valueOf(UnpinStrategy.class, str);
        }

        public static UnpinStrategy[] values() {
            return (UnpinStrategy[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UnpinStrategy.values().length];
            try {
                iArr[UnpinStrategy.HIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UnpinStrategy.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UnpinStrategy.CLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PinnedLayerController(ShellInit shellInit, Transitions transitions, ShellDesktopState shellDesktopState, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ShellTaskOrganizer shellTaskOrganizer, PinnedLayerPresentationController pinnedLayerPresentationController, WindowDragTransitionHandler windowDragTransitionHandler, PinnedWindowRepositionAnimationHandler pinnedWindowRepositionAnimationHandler, PinnedWindowRepositionAnimator pinnedWindowRepositionAnimator, TransactionPool transactionPool, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController) {
        this.transitions = transitions;
        this.desktopState = shellDesktopState;
        this.taskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.presentationController = pinnedLayerPresentationController;
        this.windowDragTransitionHandler = windowDragTransitionHandler;
        this.windowRepositionAnimationHandler = pinnedWindowRepositionAnimationHandler;
        this.windowRepositionAnimator = pinnedWindowRepositionAnimator;
        this.transactionPool = transactionPool;
        this.multiDisplayDragMoveIndicatorController = multiDisplayDragMoveIndicatorController;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerController.1
            @Override // java.lang.Runnable
            public final void run() {
                PinnedLayerController.this.onInit();
            }
        }, this);
    }

    private final void checkFullscreenTaskOpenedAndClosePinnedIfNeeded(TransitionInfo transitionInfo) {
        Object next;
        TaskInfo currentPinnedTask = getCurrentPinnedTask();
        if (currentPinnedTask == null) {
            return;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && !isPinned(taskInfo.taskId) && taskInfo.displayId == currentPinnedTask.displayId && taskInfo.getWindowingMode() == 1 && !change.hasFlags(3) && (change.getMode() == 1 || change.getMode() == 3 || change.getMode() == 6)) {
                break;
            }
        }
        TransitionInfo.Change change2 = (TransitionInfo.Change) next;
        if (change2 != null) {
            PinnedLayerLogs.logD$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Closing pinned task as fullscreen task appeared on same display. Pinned task id=%d, caused by change=%s", Integer.valueOf(currentPinnedTask.taskId), change2);
            closeTask(currentPinnedTask);
        }
    }

    private final WindowContainerTransaction getMoveToDisplayChanges(TaskInfo taskInfo, int i, Rect rect) {
        DisplayAreaInfo displayAreaInfo = this.taskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        boolean zIsPinned = isPinned(taskInfo.taskId);
        boolean z = taskInfo.displayId == i;
        boolean z2 = displayAreaInfo == null;
        boolean zIsEligibleWindowDropTarget = this.desktopState.isEligibleWindowDropTarget(i);
        PinnedLayerLogs.logD$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("moveToDisplay: task=%d, displayId=%d, isPinned=%b, isSameDisplayRequest=%b, isDisplayUnavailable=%b, isDisplayEligibleDropTarget=%b", Integer.valueOf(taskInfo.taskId), Integer.valueOf(i), Boolean.valueOf(zIsPinned), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(zIsEligibleWindowDropTarget));
        if (!zIsPinned || z || z2 || !zIsEligibleWindowDropTarget) {
            PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("moveToDisplay: skipping for the task=%s and display=%s.", taskInfo, displayAreaInfo);
            return null;
        }
        Rect rectClampToDisplay = rect != null ? this.presentationController.clampToDisplay(taskInfo, rect, i) : null;
        PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("moveToDisplay: moving a task=%s to display=%s.\n Original bounds=%s, clamped bounds=%s", taskInfo, displayAreaInfo, rect, rectClampToDisplay);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (rectClampToDisplay != null) {
            windowContainerTransaction.setBounds(taskInfo.token, rectClampToDisplay);
        }
        windowContainerTransaction.reparent(taskInfo.token, displayAreaInfo != null ? displayAreaInfo.token : null, true);
        return windowContainerTransaction;
    }

    public static /* synthetic */ WindowContainerTransaction getMoveToDisplayChanges$default(PinnedLayerController pinnedLayerController, TaskInfo taskInfo, int i, Rect rect, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            rect = null;
        }
        return pinnedLayerController.getMoveToDisplayChanges(taskInfo, i, rect);
    }

    private final boolean isPinningSupported(TaskInfo taskInfo) {
        return isPinned(taskInfo.taskId) || this.presentationController.isTaskSupportedForPinning(taskInfo);
    }

    public static /* synthetic */ boolean moveToDisplay$default(PinnedLayerController pinnedLayerController, TaskInfo taskInfo, int i, Rect rect, Transitions.TransitionHandler transitionHandler, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            rect = null;
        }
        if ((i2 & 8) != 0) {
            transitionHandler = null;
        }
        return pinnedLayerController.moveToDisplay(taskInfo, i, rect, transitionHandler);
    }

    public static /* synthetic */ boolean onDragEnded$default(PinnedLayerController pinnedLayerController, SurfaceControl surfaceControl, TaskInfo taskInfo, Rect rect, Rect rect2, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = taskInfo.displayId;
        }
        return pinnedLayerController.onDragEnded(surfaceControl, taskInfo, rect, rect2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDragEnded$lambda$5(PinnedLayerController pinnedLayerController, TaskInfo taskInfo, SurfaceControl.Transaction transaction) {
        pinnedLayerController.multiDisplayDragMoveIndicatorController.onDragEnd(taskInfo.taskId, transaction);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.transitions.registerObserver(this);
    }

    private final void pin(TaskInfo taskInfo) {
        this.pinnedTasks.add(Integer.valueOf(taskInfo.taskId));
        this.currentPinnedTaskId = Integer.valueOf(taskInfo.taskId);
        Iterator<T> it = this.pinnedTasksListeners.iterator();
        while (it.hasNext()) {
            ((PinnedTasksListener) it.next()).onPinnedTasksAdded(taskInfo);
        }
    }

    private final void startBoundsChangeTransition(TaskInfo taskInfo, Rect rect, Transitions.TransitionHandler transitionHandler) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(taskInfo.token, rect);
        this.transitions.startTransition(6, windowContainerTransaction, transitionHandler);
    }

    public static /* synthetic */ void startBoundsChangeTransition$default(PinnedLayerController pinnedLayerController, TaskInfo taskInfo, Rect rect, Transitions.TransitionHandler transitionHandler, int i, Object obj) {
        if ((i & 4) != 0) {
            transitionHandler = null;
        }
        pinnedLayerController.startBoundsChangeTransition(taskInfo, rect, transitionHandler);
    }

    private final void unpin(TaskInfo taskInfo, boolean z) {
        if (!z) {
            this.pinnedTasks.remove(Integer.valueOf(taskInfo.taskId));
            Iterator<T> it = this.pinnedTasksListeners.iterator();
            while (it.hasNext()) {
                ((PinnedTasksListener) it.next()).onPinnedTasksRemoved(taskInfo);
            }
        }
        Integer num = this.currentPinnedTaskId;
        int i = taskInfo.taskId;
        if (num != null && num.intValue() == i) {
            this.currentPinnedTaskId = null;
        }
    }

    public static /* synthetic */ void unpin$default(PinnedLayerController pinnedLayerController, TaskInfo taskInfo, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        pinnedLayerController.unpin(taskInfo, z);
    }

    public final void addPinnedTasksListener(PinnedTasksListener pinnedTasksListener) {
        this.pinnedTasksListeners.add(pinnedTasksListener);
    }

    public final void cleanup(IBinder iBinder) {
        this.activeTransitions.remove(iBinder);
    }

    public final boolean closeTask(TaskInfo taskInfo) {
        if (PinnedLayerControllerExtensionsKt.isNotPinned(this, taskInfo.taskId)) {
            PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("closeTask: the task=%s is not pinned. Skipping.", taskInfo);
            return false;
        }
        PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("closeTask: starting unpin transition task=%s", taskInfo);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.removeTask(taskInfo.token);
        this.activeTransitions.put(this.transitions.startTransition(2, windowContainerTransaction, null), SetsKt__SetsKt.mutableSetOf(new ActiveTransition.Unpin(taskInfo)));
        return true;
    }

    public final Set<ActiveTransition> getActiveTransitions(IBinder iBinder) {
        return this.activeTransitions.getOrDefault(iBinder, SetsKt__SetsKt.emptySet());
    }

    public final TaskInfo getCurrentPinnedTask() {
        Integer num = this.currentPinnedTaskId;
        if (num == null) {
            return null;
        }
        return this.shellTaskOrganizer.getRunningTaskInfo(num.intValue());
    }

    public final WindowContainerTransaction getDisplayDisconnectChanges(IBinder iBinder, int i, int i2) {
        TaskInfo currentPinnedTask = getCurrentPinnedTask();
        if (currentPinnedTask == null || currentPinnedTask.displayId != i) {
            return null;
        }
        PinnedLayerLogs.logD$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("onDisplayDisconnect: disconnectedDisplayId=%d, destinationDisplayId=%d, task=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(currentPinnedTask.taskId));
        WindowContainerTransaction moveToDisplayChanges = getMoveToDisplayChanges(currentPinnedTask, i2, this.presentationController.getPinEntryDestinationBounds(currentPinnedTask, i2));
        return (moveToDisplayChanges == null || moveToDisplayChanges.isEmpty()) ? unpinTask(iBinder, currentPinnedTask, UnpinStrategy.CLOSE) : moveToDisplayChanges;
    }

    public final boolean isPinned(int i) {
        return this.pinnedTasks.contains(Integer.valueOf(i));
    }

    public final boolean moveToDisplay(TaskInfo taskInfo, int i, Rect rect, Transitions.TransitionHandler transitionHandler) {
        WindowContainerTransaction moveToDisplayChanges = getMoveToDisplayChanges(taskInfo, i, rect);
        if (moveToDisplayChanges == null) {
            return false;
        }
        this.transitions.startTransition(6, moveToDisplayChanges, transitionHandler);
        return true;
    }

    public final boolean onDragEnded(SurfaceControl surfaceControl, TaskInfo taskInfo, Rect rect, Rect rect2, int i) {
        if (PinnedLayerControllerExtensionsKt.isNotPinned(this, taskInfo.taskId)) {
            return false;
        }
        if (taskInfo.displayId != i && moveToDisplay(taskInfo, i, rect2, this.windowDragTransitionHandler)) {
            return false;
        }
        Rect rectClampToDisplay$default = PinnedLayerPresentationController.clampToDisplay$default(this.presentationController, taskInfo, rect2, 0, 4, null);
        if (rectClampToDisplay$default == null) {
            rectClampToDisplay$default = rect;
        }
        if (this.taskDisplayAreaOrganizer.getDisplayAreaInfo(i) == null || Intrinsics.areEqual(rectClampToDisplay$default, rect)) {
            Rect rect3 = rectClampToDisplay$default;
            if (!Intrinsics.areEqual(rect3, rect2)) {
                PinnedWindowRepositionAnimator.start$default(this.windowRepositionAnimator, surfaceControl, rect2, rect3, null, null, null, null, 120, null);
                return true;
            }
            SurfaceControl.Transaction transactionAcquire = this.transactionPool.acquire();
            transactionAcquire.setPosition(surfaceControl, rect.left, rect.top);
            transactionAcquire.apply();
            this.transactionPool.release(transactionAcquire);
            return true;
        }
        if (Intrinsics.areEqual(rectClampToDisplay$default, rect2)) {
            startBoundsChangeTransition(taskInfo, rectClampToDisplay$default, this.windowDragTransitionHandler);
            return false;
        }
        PinnedLayerController$$ExternalSyntheticLambda0 pinnedLayerController$$ExternalSyntheticLambda0 = new PinnedLayerController$$ExternalSyntheticLambda0();
        pinnedLayerController$$ExternalSyntheticLambda0.f$0 = this;
        pinnedLayerController$$ExternalSyntheticLambda0.f$1 = taskInfo;
        VarHandle.storeStoreFence();
        this.windowRepositionAnimationHandler.startTransition(taskInfo, rect2, rectClampToDisplay$default, pinnedLayerController$$ExternalSyntheticLambda0, pinnedLayerController$$ExternalSyntheticLambda0);
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        for (ActiveTransition activeTransition : this.activeTransitions.getOrDefault(iBinder, SetsKt__SetsKt.emptySet())) {
            PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("onTransitionReady: Pin layer transition ready: %s", activeTransition);
            boolean z = false;
            if (activeTransition instanceof ActiveTransition.Pin) {
                ActiveTransition.Pin pin = (ActiveTransition.Pin) activeTransition;
                pin(pin.getTaskInfo());
                if (pin.getResultCallback() != null) {
                    sendWindowingLayerResult(0, pin.getResultCallback());
                }
            } else {
                if (!(activeTransition instanceof ActiveTransition.Unpin)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                List changes = transitionInfo.getChanges();
                if (!(changes instanceof Collection) || !changes.isEmpty()) {
                    Iterator it = changes.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        TransitionInfo.Change change = (TransitionInfo.Change) it.next();
                        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                        if (Intrinsics.areEqual(taskInfo != null ? taskInfo.token : null, ((ActiveTransition.Unpin) activeTransition).getTaskInfo().token) && change.getMode() == 4) {
                            z = true;
                            break;
                        }
                    }
                }
                unpin(((ActiveTransition.Unpin) activeTransition).getTaskInfo(), z);
            }
        }
        checkFullscreenTaskOpenedAndClosePinnedIfNeeded(transitionInfo);
    }

    public final WindowContainerTransaction pinTask(IBinder iBinder, TaskInfo taskInfo, IRemoteCallback iRemoteCallback) {
        TaskInfo taskInfo2;
        Rect rectClampToDisplay$default;
        if (!isPinningSupported(taskInfo)) {
            return null;
        }
        PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("pinTask: Added pending pin transition=%s taskId=%d, callback=%s", iBinder, Integer.valueOf(taskInfo.taskId), iRemoteCallback);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Map<IBinder, Set<ActiveTransition>> map = this.activeTransitions;
        Set<ActiveTransition> linkedHashSet = map.get(iBinder);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            map.put(iBinder, linkedHashSet);
        }
        linkedHashSet.add(new ActiveTransition.Pin(taskInfo, iRemoteCallback));
        boolean zIsPinned = isPinned(taskInfo.taskId);
        PinnedLayerPresentationController pinnedLayerPresentationController = this.presentationController;
        if (zIsPinned) {
            taskInfo2 = taskInfo;
            rectClampToDisplay$default = PinnedLayerPresentationController.clampToDisplay$default(pinnedLayerPresentationController, taskInfo2, taskInfo.configuration.windowConfiguration.getBounds(), 0, 4, null);
        } else {
            rectClampToDisplay$default = PinnedLayerPresentationController.getPinEntryDestinationBounds$default(pinnedLayerPresentationController, taskInfo, 0, 2, null);
            taskInfo2 = taskInfo;
        }
        windowContainerTransaction.merge(PinnedLayerUtils.INSTANCE.getLayerPinnedWct(taskInfo2.token, rectClampToDisplay$default), true);
        TaskInfo currentPinnedTask = getCurrentPinnedTask();
        if (currentPinnedTask != null && !Intrinsics.areEqual(currentPinnedTask.token, taskInfo2.token)) {
            windowContainerTransaction.merge(unpinTask(iBinder, currentPinnedTask, UnpinStrategy.CLOSE), true);
        }
        return windowContainerTransaction;
    }

    public final void removePinnedTasksListener(PinnedTasksListener pinnedTasksListener) {
        this.pinnedTasksListeners.remove(pinnedTasksListener);
    }

    public final void requestFocus(TaskInfo taskInfo) {
        if (PinnedLayerControllerExtensionsKt.isNotPinned(this, taskInfo.taskId)) {
            PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("requestFocus: the task=%s is not pinned. Skipping.", taskInfo);
            return;
        }
        PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("requestFocus: starting focus transition task=%s", taskInfo);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reorder(taskInfo.token, true, true);
        this.transitions.startTransition(6, windowContainerTransaction, null);
    }

    public final void requestTaskLocationChange(TaskInfo taskInfo, TransitionRequestInfo.RequestedLocation requestedLocation, WindowContainerTransaction windowContainerTransaction) {
        Rect rectCalculateNewTaskBounds = this.presentationController.calculateNewTaskBounds(taskInfo, requestedLocation);
        if (rectCalculateNewTaskBounds == null) {
            return;
        }
        windowContainerTransaction.setBounds(taskInfo.token, rectCalculateNewTaskBounds);
    }

    public final void sendWindowingLayerResult(int i, IRemoteCallback iRemoteCallback) {
        try {
            iRemoteCallback.sendResult(CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, "result"));
        } catch (RemoteException e) {
            PinnedLayerLogs.logW$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Failed to invoke callback, error=%s", e);
        }
    }

    public final void setOnTaskRepositionAnimationListener(OnTaskRepositionAnimationListener onTaskRepositionAnimationListener) {
        this.windowRepositionAnimationHandler.setOnTaskRepositionAnimationListener(onTaskRepositionAnimationListener);
    }

    public final WindowContainerTransaction unpinTask(IBinder iBinder, TaskInfo taskInfo, UnpinStrategy unpinStrategy) {
        PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("unpinTask: Added pending unpin transition=%s taskId=%d, unpinStrategy=%s", iBinder, Integer.valueOf(taskInfo.taskId), unpinStrategy);
        Map<IBinder, Set<ActiveTransition>> map = this.activeTransitions;
        Set<ActiveTransition> linkedHashSet = map.get(iBinder);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            map.put(iBinder, linkedHashSet);
        }
        linkedHashSet.add(new ActiveTransition.Unpin(taskInfo));
        int i = WhenMappings.$EnumSwitchMapping$0[unpinStrategy.ordinal()];
        if (i == 1 || i == 2) {
            return PinnedLayerUtils.INSTANCE.getLayerUnpinnedWct(taskInfo.token, unpinStrategy == UnpinStrategy.HIDE);
        }
        if (i == 3) {
            return PinnedLayerUtils.INSTANCE.getRemovedFromLayerWct(taskInfo.token);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
