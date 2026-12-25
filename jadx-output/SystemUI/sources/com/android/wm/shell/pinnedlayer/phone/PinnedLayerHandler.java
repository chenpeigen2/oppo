package com.android.wm.shell.pinnedlayer.phone;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.os.IBinder;
import android.os.IRemoteCallback;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.NormalAppLayerController;
import com.android.wm.shell.desktopmode.RunOnTransitStart;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.pinnedlayer.phone.ActiveTransition;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerAnimator;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.shared.ShellSharedConstants;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PinnedLayerHandler implements Transitions.TransitionHandler {
    private final DesktopTasksController desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private final NormalAppLayerController normalLayerController;
    private final PinnedLayerController pinnedLayerController;
    private final PinnedLayerUiState pinnedLayerUiState;
    private final Transitions transitions;

    public PinnedLayerHandler(ShellInit shellInit, Transitions transitions, PinnedLayerController pinnedLayerController, PinnedLayerUiState pinnedLayerUiState, NormalAppLayerController normalAppLayerController, DesktopUserRepositories desktopUserRepositories, DesktopTasksController desktopTasksController) {
        this.transitions = transitions;
        this.pinnedLayerController = pinnedLayerController;
        this.pinnedLayerUiState = pinnedLayerUiState;
        this.normalLayerController = normalAppLayerController;
        this.desktopUserRepositories = desktopUserRepositories;
        this.desktopTasksController = desktopTasksController;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                PinnedLayerHandler.this.onInit();
            }
        }, this);
    }

    private final boolean animate(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Set<ActiveTransition> activeTransitions = this.pinnedLayerController.getActiveTransitions(iBinder);
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(activeTransitions), new Function1() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler$animate$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof ActiveTransition.Pin);
            }
        });
        PinnedLayerHandler$$ExternalSyntheticLambda0 pinnedLayerHandler$$ExternalSyntheticLambda0 = new PinnedLayerHandler$$ExternalSyntheticLambda0();
        pinnedLayerHandler$$ExternalSyntheticLambda0.f$0 = transitionInfo;
        VarHandle.storeStoreFence();
        TransitionInfo.Change change = (TransitionInfo.Change) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(sequenceFilter, pinnedLayerHandler$$ExternalSyntheticLambda0));
        if (change != null) {
            PinnedLayerAnimator.Companion.createPinAnimator$default(PinnedLayerAnimator.Companion, change, transaction, transaction2, transitionFinishCallback, null, new PinnedLayerHandler$animate$1$animator$1(this.pinnedLayerUiState), new PinnedLayerHandler$animate$1$animator$2(this.pinnedLayerUiState), new PinnedLayerHandler$animate$1$animator$3(this.pinnedLayerUiState), 16, null).start();
            return true;
        }
        if ((activeTransitions instanceof Collection) && activeTransitions.isEmpty()) {
            return false;
        }
        Iterator<T> it = activeTransitions.iterator();
        while (it.hasNext()) {
            if (((ActiveTransition) it.next()) instanceof ActiveTransition.Unpin) {
                transaction.apply();
                transitionFinishCallback.onTransitionFinished(null);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransitionInfo.Change animate$lambda$4(TransitionInfo transitionInfo, ActiveTransition.Pin pin) {
        Object obj;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
            if (Intrinsics.areEqual(taskInfo != null ? taskInfo.token : null, pin.getTaskInfo().token)) {
                obj = next;
                break;
            }
        }
        return (TransitionInfo.Change) obj;
    }

    private final void cleanUpDesktopIfNeeded(IBinder iBinder, TaskInfo taskInfo, WindowContainerTransaction windowContainerTransaction) {
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        if (desktopUserRepositories == null || this.desktopTasksController == null) {
            PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("cleanUpDesktopIfNeeded: desktop mode is not supported, skipping.", new Object[0]);
            return;
        }
        DesktopRepository profile = desktopUserRepositories.getProfile(taskInfo.userId);
        Integer deskIdForTask = profile.getDeskIdForTask(taskInfo.taskId);
        Integer activeDeskId = profile.getActiveDeskId(taskInfo.displayId);
        if (deskIdForTask == null || !deskIdForTask.equals(activeDeskId)) {
            PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("cleanUpDesktopIfNeeded: task=%d is not in the active desk=%d, but in the desk=%d, skipping.", Integer.valueOf(taskInfo.taskId), activeDeskId, deskIdForTask);
            return;
        }
        if (!profile.isOnlyVisibleNonClosingTaskInDesk(taskInfo.taskId, deskIdForTask.intValue(), taskInfo.displayId)) {
            PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("cleanUpDesktopIfNeeded: task with id=%d is not the last one, skipping.", Integer.valueOf(taskInfo.taskId));
            return;
        }
        RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = DesktopTasksController.performDesktopExitCleanUp$default(this.desktopTasksController, windowContainerTransaction, deskIdForTask, taskInfo.displayId, taskInfo.userId, true, Integer.valueOf(taskInfo.taskId), false, false, false, false, DesktopModeEventLogger.Companion.ExitReason.TASK_MOVED_FROM_DESK, ShellSharedConstants.SMALL_TABLET_MAX_EDGE_DP, null);
        if (runOnTransitStartPerformDesktopExitCleanUp$default != null) {
            runOnTransitStartPerformDesktopExitCleanUp$default.invoke(iBinder);
        }
    }

    private final boolean isClosingPinnedRequest(TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        return triggerTask != null && this.pinnedLayerController.isPinned(triggerTask.taskId) && TransitionUtil.isClosingType(transitionRequestInfo.getType());
    }

    private final boolean isLayerPinningRequest(TransitionRequestInfo.WindowingLayerChange windowingLayerChange) {
        return windowingLayerChange != null && windowingLayerChange.getWindowingLayer() == 2;
    }

    private final boolean isOpeningPinnedRequest(TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        return triggerTask != null && this.pinnedLayerController.isPinned(triggerTask.taskId) && TransitionUtil.isOpeningType(transitionRequestInfo.getType());
    }

    private final boolean isRequestLocationOfPinnedTask(TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        return (triggerTask == null || !this.pinnedLayerController.isPinned(triggerTask.taskId) || transitionRequestInfo.getRequestedLocation() == null) ? false : true;
    }

    private final boolean isSwitchingToAnotherLayerRequest(TransitionRequestInfo.WindowingLayerChange windowingLayerChange) {
        return (windowingLayerChange == null || isLayerPinningRequest(windowingLayerChange) || windowingLayerChange.getWindowingLayer() <= 0) ? false : true;
    }

    private final void moveToAnotherLayerIfNeeded(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, TransitionRequestInfo.WindowingLayerChange windowingLayerChange, WindowContainerTransaction windowContainerTransaction) {
        Integer numValueOf = windowingLayerChange != null ? Integer.valueOf(windowingLayerChange.getWindowingLayer()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            windowContainerTransaction.merge(this.normalLayerController.moveTaskToNormalLayer(iBinder, runningTaskInfo, windowingLayerChange.getRemoteCallback()), true);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == 0) || numValueOf == null) {
            return;
        }
        PinnedLayerLogs.logW$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("PinnedLayerHandler tried to move a task, but the layer is skipped.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.transitions.addHandler(this);
    }

    private final PinnedLayerController.UnpinStrategy resolveTargetUnpinType(TransitionRequestInfo transitionRequestInfo) {
        boolean zIsClosingPinnedRequest = isClosingPinnedRequest(transitionRequestInfo);
        boolean zIsSwitchingToAnotherLayerRequest = isSwitchingToAnotherLayerRequest(transitionRequestInfo.getWindowingLayerChange());
        if (zIsClosingPinnedRequest) {
            return PinnedLayerController.UnpinStrategy.CLOSE;
        }
        if (zIsSwitchingToAnotherLayerRequest) {
            return PinnedLayerController.UnpinStrategy.CLEAN;
        }
        PinnedLayerController.UnpinStrategy unpinStrategy = PinnedLayerController.UnpinStrategy.CLOSE;
        PinnedLayerLogs.logW$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Defaulting to the unpin type=%s. Check that your unpin condition is added to the heuristics.", unpinStrategy);
        return unpinStrategy;
    }

    public final void augmentRequestDismissPinnedTask(IBinder iBinder, TransitionRequestInfo transitionRequestInfo, WindowContainerTransaction windowContainerTransaction) {
        TaskInfo currentPinnedTask = this.pinnedLayerController.getCurrentPinnedTask();
        if (currentPinnedTask != null) {
            windowContainerTransaction.merge(this.pinnedLayerController.unpinTask(iBinder, currentPinnedTask, PinnedLayerController.UnpinStrategy.CLOSE), true);
        }
    }

    public final boolean awaitsChangesFor(TaskInfo taskInfo, IBinder iBinder) {
        if (taskInfo != null) {
            int i = taskInfo.taskId;
            Set<ActiveTransition> activeTransitions = this.pinnedLayerController.getActiveTransitions(iBinder);
            if ((activeTransitions instanceof Collection) && activeTransitions.isEmpty()) {
                return false;
            }
            Iterator<T> it = activeTransitions.iterator();
            while (it.hasNext()) {
                if (((ActiveTransition) it.next()).getTaskInfo().taskId == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        IRemoteCallback remoteCallback;
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask == null) {
            return null;
        }
        TransitionRequestInfo.WindowingLayerChange windowingLayerChange = transitionRequestInfo.getWindowingLayerChange();
        if (PinnedLayerControllerExtensionsKt.isNotPinned(this.pinnedLayerController, triggerTask.taskId) && !isLayerPinningRequest(windowingLayerChange)) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        boolean zIsLayerPinningRequest = isLayerPinningRequest(windowingLayerChange);
        boolean zIsOpeningPinnedRequest = isOpeningPinnedRequest(transitionRequestInfo);
        boolean zIsRequestLocationOfPinnedTask = isRequestLocationOfPinnedTask(transitionRequestInfo);
        PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Creating a transition: isLayerPinningRequest=%b, isOpeningPinnedRequest=%b, isRequestingLocation=%b", Boolean.valueOf(zIsLayerPinningRequest), Boolean.valueOf(zIsOpeningPinnedRequest), Boolean.valueOf(zIsRequestLocationOfPinnedTask));
        if (zIsLayerPinningRequest || zIsOpeningPinnedRequest) {
            WindowContainerTransaction windowContainerTransactionPinTask = this.pinnedLayerController.pinTask(iBinder, triggerTask, windowingLayerChange != null ? windowingLayerChange.getRemoteCallback() : null);
            if (windowContainerTransactionPinTask == null) {
                PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Pinning is not supported for task=%s", triggerTask);
                if (windowingLayerChange != null && (remoteCallback = windowingLayerChange.getRemoteCallback()) != null) {
                    this.pinnedLayerController.sendWindowingLayerResult(1, remoteCallback);
                }
                return null;
            }
            cleanUpDesktopIfNeeded(iBinder, triggerTask, windowContainerTransactionPinTask);
            windowContainerTransaction.merge(windowContainerTransactionPinTask, true);
        }
        if (zIsRequestLocationOfPinnedTask) {
            PinnedLayerController pinnedLayerController = this.pinnedLayerController;
            TransitionRequestInfo.RequestedLocation requestedLocation = transitionRequestInfo.getRequestedLocation();
            requestedLocation.getClass();
            pinnedLayerController.requestTaskLocationChange(triggerTask, requestedLocation, windowContainerTransaction);
        }
        boolean zIsClosingPinnedRequest = isClosingPinnedRequest(transitionRequestInfo);
        boolean zIsSwitchingToAnotherLayerRequest = isSwitchingToAnotherLayerRequest(transitionRequestInfo.getWindowingLayerChange());
        PinnedLayerLogs.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Creating an unpinning transition: isClosePinnedRequest=%b, isSwitchingToAnotherLayer=%b", Boolean.valueOf(zIsClosingPinnedRequest), Boolean.valueOf(zIsSwitchingToAnotherLayerRequest));
        if (!zIsClosingPinnedRequest && !zIsSwitchingToAnotherLayerRequest) {
            return windowContainerTransaction;
        }
        moveToAnotherLayerIfNeeded(iBinder, triggerTask, windowingLayerChange, windowContainerTransaction);
        windowContainerTransaction.merge(this.pinnedLayerController.unpinTask(iBinder, triggerTask, resolveTargetUnpinType(transitionRequestInfo)), true);
        return windowContainerTransaction;
    }

    public final boolean hasActivePinnedTask() {
        return this.pinnedLayerController.getCurrentPinnedTask() != null;
    }

    public final boolean isPinningRequest(TransitionRequestInfo transitionRequestInfo) {
        TransitionRequestInfo.WindowingLayerChange windowingLayerChange = transitionRequestInfo.getWindowingLayerChange();
        return (windowingLayerChange != null ? isLayerPinningRequest(windowingLayerChange) : false) || isOpeningPinnedRequest(transitionRequestInfo);
    }

    public final boolean observes(IBinder iBinder) {
        return !this.pinnedLayerController.getActiveTransitions(iBinder).isEmpty();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        this.pinnedLayerController.cleanup(iBinder);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean zAnimate = animate(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        this.pinnedLayerController.cleanup(iBinder);
        return zAnimate;
    }
}
