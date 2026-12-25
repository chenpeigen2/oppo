package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.os.IBinder;
import android.os.IRemoteCallback;
import android.os.RemoteException;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.NormalAppLayerHandler;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerControllerExtensionsKt;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NormalAppLayerController implements Transitions.TransitionObserver {
    private final Map<IBinder, Set<ActiveTransition>> activeTransitions = new LinkedHashMap();
    private final DesktopState desktopState;
    private final DesktopTasksController desktopTasksController;
    private final PinnedLayerController pinnedLayerController;
    private final Transitions transitions;
    private final DesktopUserRepositories userRepositories;

    public NormalAppLayerController(ShellInit shellInit, Transitions transitions, DesktopUserRepositories desktopUserRepositories, DesktopTasksController desktopTasksController, PinnedLayerController pinnedLayerController, DesktopState desktopState) {
        this.transitions = transitions;
        this.userRepositories = desktopUserRepositories;
        this.desktopTasksController = desktopTasksController;
        this.pinnedLayerController = pinnedLayerController;
        this.desktopState = desktopState;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.NormalAppLayerController.1
            @Override // java.lang.Runnable
            public final void run() {
                NormalAppLayerController.this.onInit();
            }
        }, this);
    }

    private final void createMoveToNormalTransition(IBinder iBinder, TaskInfo taskInfo, IRemoteCallback iRemoteCallback) {
        Map<IBinder, Set<ActiveTransition>> map = this.activeTransitions;
        Set<ActiveTransition> linkedHashSet = map.get(iBinder);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            map.put(iBinder, linkedHashSet);
        }
        linkedHashSet.add(new ActiveTransition(taskInfo, iRemoteCallback));
    }

    public static /* synthetic */ WindowContainerTransaction moveTaskToNormalLayer$default(NormalAppLayerController normalAppLayerController, IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, IRemoteCallback iRemoteCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            iRemoteCallback = null;
        }
        return normalAppLayerController.moveTaskToNormalLayer(iBinder, runningTaskInfo, iRemoteCallback);
    }

    private final void moveToDeskIfRequired(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, WindowContainerTransaction windowContainerTransaction) {
        DesktopUserRepositories desktopUserRepositories = this.userRepositories;
        desktopUserRepositories.getClass();
        DesktopRepository profile = desktopUserRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(runningTaskInfo.displayId);
        boolean zIsActiveTask = profile.isActiveTask(runningTaskInfo.taskId);
        NormalAppLayerHandler.Companion companion = NormalAppLayerHandler.Companion;
        companion.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Checking moving to the desk: taskId=%d, displayId=%d isDesktopModeSupportedOnDisplay=%b, isDesktopWindow=%b", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId), Boolean.valueOf(zIsDesktopModeSupportedOnDisplay), Boolean.valueOf(zIsActiveTask));
        if (zIsDesktopModeSupportedOnDisplay && !zIsActiveTask) {
            int i = runningTaskInfo.displayId;
            Integer activeDeskId = profile.getActiveDeskId(i);
            if (activeDeskId != null) {
                companion.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Normal layer is an active desk with id=%d", activeDeskId);
                DesktopTasksController desktopTasksController = this.desktopTasksController;
                desktopTasksController.getClass();
                DesktopTasksController.moveTaskToDesk$default(desktopTasksController, runningTaskInfo.taskId, activeDeskId.intValue(), runningTaskInfo.userId, windowContainerTransaction, DesktopModeTransitionSource.LAYER_SWITCH, null, null, iBinder, 96, null);
                if (runningTaskInfo.isFocused) {
                    windowContainerTransaction.reorder(runningTaskInfo.token, true, true);
                }
            } else {
                companion.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Couldn't find an active desk on displayId=%d for the normal layer request. Trying to move to the default desk as a fallback.", Integer.valueOf(i));
                DesktopTasksController desktopTasksController2 = this.desktopTasksController;
                desktopTasksController2.getClass();
                DesktopTasksController.moveTaskToDefaultDeskAndActivate$default(desktopTasksController2, runningTaskInfo.taskId, windowContainerTransaction, DesktopModeTransitionSource.LAYER_SWITCH, null, null, iBinder, 24, null);
            }
        }
        if (zIsActiveTask) {
            companion.logE$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Pinned task=%s can't be a desktop window in a Desk. Skipping moving to the normal layer.", runningTaskInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.transitions.registerObserver(this);
    }

    private final void sendWindowingLayerResult(int i, IRemoteCallback iRemoteCallback) {
        try {
            iRemoteCallback.sendResult(CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, "result"));
        } catch (RemoteException e) {
            NormalAppLayerHandler.Companion.logW$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Failed to invoke callback: %s", e.toString());
        }
    }

    public final boolean isOnNormalLayer(TaskInfo taskInfo) {
        return PinnedLayerControllerExtensionsKt.isNotPinned(this.pinnedLayerController, taskInfo.taskId);
    }

    public final WindowContainerTransaction moveTaskToNormalLayer(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, IRemoteCallback iRemoteCallback) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (!this.pinnedLayerController.isPinned(runningTaskInfo.taskId)) {
            NormalAppLayerHandler.Companion.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Task is not pinned. Skipping moving to the normal layer.", new Object[0]);
        } else if (this.desktopTasksController == null || this.userRepositories == null) {
            NormalAppLayerHandler.Companion.logE$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Pinned task=%s only supported on Desktop. Skipping moving to the normal layer.", runningTaskInfo);
        } else {
            moveToDeskIfRequired(iBinder, runningTaskInfo, windowContainerTransaction);
        }
        createMoveToNormalTransition(iBinder, runningTaskInfo, iRemoteCallback);
        return windowContainerTransaction;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Set<ActiveTransition> setRemove = this.activeTransitions.remove(iBinder);
        if (setRemove == null) {
            setRemove = SetsKt__SetsKt.emptySet();
        }
        for (ActiveTransition activeTransition : setRemove) {
            TaskInfo taskInfoComponent1 = activeTransition.component1();
            IRemoteCallback iRemoteCallbackComponent2 = activeTransition.component2();
            boolean zIsOnNormalLayer = isOnNormalLayer(taskInfoComponent1);
            NormalAppLayerHandler.Companion.logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("onTransitionReady: Normal layer request for task=%s in transition=%s: isOnNormalLayer=%b", taskInfoComponent1, iBinder, Boolean.valueOf(zIsOnNormalLayer));
            if (iRemoteCallbackComponent2 != null) {
                sendWindowingLayerResult(!zIsOnNormalLayer ? 1 : 0, iRemoteCallbackComponent2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class ActiveTransition {
        private final IRemoteCallback callback;
        private final TaskInfo task;

        public /* synthetic */ ActiveTransition(TaskInfo taskInfo, IRemoteCallback iRemoteCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(taskInfo, (i & 2) != 0 ? null : iRemoteCallback);
        }

        public static /* synthetic */ ActiveTransition copy$default(ActiveTransition activeTransition, TaskInfo taskInfo, IRemoteCallback iRemoteCallback, int i, Object obj) {
            if ((i & 1) != 0) {
                taskInfo = activeTransition.task;
            }
            if ((i & 2) != 0) {
                iRemoteCallback = activeTransition.callback;
            }
            return activeTransition.copy(taskInfo, iRemoteCallback);
        }

        public final TaskInfo component1() {
            return this.task;
        }

        public final IRemoteCallback component2() {
            return this.callback;
        }

        public final ActiveTransition copy(TaskInfo taskInfo, IRemoteCallback iRemoteCallback) {
            return new ActiveTransition(taskInfo, iRemoteCallback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActiveTransition)) {
                return false;
            }
            ActiveTransition activeTransition = (ActiveTransition) obj;
            return Intrinsics.areEqual(this.task, activeTransition.task) && Intrinsics.areEqual(this.callback, activeTransition.callback);
        }

        public final IRemoteCallback getCallback() {
            return this.callback;
        }

        public final TaskInfo getTask() {
            return this.task;
        }

        public int hashCode() {
            int iHashCode = this.task.hashCode() * 31;
            IRemoteCallback iRemoteCallback = this.callback;
            return iHashCode + (iRemoteCallback == null ? 0 : iRemoteCallback.hashCode());
        }

        public String toString() {
            return "ActiveTransition(task=" + this.task + ", callback=" + this.callback + ")";
        }

        public ActiveTransition(TaskInfo taskInfo, IRemoteCallback iRemoteCallback) {
            this.task = taskInfo;
            this.callback = iRemoteCallback;
        }
    }
}
