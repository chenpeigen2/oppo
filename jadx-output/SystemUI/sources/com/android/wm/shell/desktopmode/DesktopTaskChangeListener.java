package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.graphics.Rect;
import android.os.RemoteException;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.window.DesktopModeFlags;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.freeform.TaskChangeListener;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopTaskChangeListener implements TaskChangeListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopTaskChangeListener";
    private final DesksOrganizer desksOrganizer;
    private final DesktopState desktopState;
    private final DesktopUserRepositories desktopUserRepositories;
    private final Set<Integer> perceptibleTasks = new LinkedHashSet();
    private final PinnedLayerController pinnedController;
    private final ShellController shellController;

    public DesktopTaskChangeListener(DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, ShellController shellController, PinnedLayerController pinnedLayerController, DesksOrganizer desksOrganizer) {
        this.desktopUserRepositories = desktopUserRepositories;
        this.desktopState = desktopState;
        this.shellController = shellController;
        this.pinnedController = pinnedLayerController;
        this.desksOrganizer = desksOrganizer;
        DesktopTaskChangeListener$$ExternalSyntheticLambda0 desktopTaskChangeListener$$ExternalSyntheticLambda0 = new DesktopTaskChangeListener$$ExternalSyntheticLambda0();
        desktopTaskChangeListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        desksOrganizer.addOnDesktopTaskVanishedListener(desktopTaskChangeListener$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(DesktopTaskChangeListener desktopTaskChangeListener, ActivityManager.RunningTaskInfo runningTaskInfo) {
        desktopTaskChangeListener.onNonTransitionTaskClosing(runningTaskInfo);
        return Unit.INSTANCE;
    }

    private final void addTask(DesktopRepository desktopRepository, ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = runningTaskInfo.taskId;
        int i2 = runningTaskInfo.displayId;
        Integer deskIdFromTaskInfo = this.desksOrganizer.getDeskIdFromTaskInfo(runningTaskInfo);
        if (deskIdFromTaskInfo == null) {
            logWtf("A seemingly 'desktop' task launched outside a desk, will not add it to the repository. This is illegal state, please file a bug.", new Object[0]);
            return;
        }
        desktopRepository.addTaskToDesk(i2, deskIdFromTaskInfo.intValue(), i, runningTaskInfo.isVisible, runningTaskInfo.configuration.windowConfiguration.getBounds());
        if (isTaskPerceptible(i)) {
            return;
        }
        try {
            ActivityTaskManager.getService().setTaskIsPerceptible(i, true);
            this.perceptibleTasks.add(Integer.valueOf(i));
        } catch (RemoteException e) {
            logE("Failed to enable task as perceptible: %s", e);
        }
    }

    private final boolean isDesktopTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.isFreeform() && !isTaskPinned(runningTaskInfo);
    }

    private final boolean isTaskPinned(ActivityManager.RunningTaskInfo runningTaskInfo) {
        PinnedLayerController pinnedLayerController = this.pinnedController;
        if (pinnedLayerController != null) {
            return pinnedLayerController.isPinned(runningTaskInfo.taskId);
        }
        return false;
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logWtf(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.wtf(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void removeTask(DesktopRepository desktopRepository, int i, boolean z) {
        if (z) {
            desktopRepository.removeClosingTask(i);
        } else {
            desktopRepository.removeTask(i);
            ActivityTaskManager.getService().setTaskIsPerceptible(i, false);
        }
        this.perceptibleTasks.remove(Integer.valueOf(i));
    }

    private final void updateTask(DesktopRepository desktopRepository, int i, int i2, boolean z, Rect rect) {
        desktopRepository.updateTask(i, i2, z, rect);
        if (isTaskPerceptible(i2)) {
            return;
        }
        try {
            ActivityTaskManager.getService().setTaskIsPerceptible(i2, true);
            this.perceptibleTasks.add(Integer.valueOf(i2));
        } catch (RemoteException e) {
            logE("Failed to enable task as perceptible: %s", e);
        }
    }

    public final boolean isTaskPerceptible(int i) {
        return this.perceptibleTasks.contains(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.freeform.TaskChangeListener
    public void onNonTransitionTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo) {
        logD("onNonTransitionTaskChanging for taskId=%d, displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
    }

    public final void onNonTransitionTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo) {
        logD("onNonTransitionTaskClosing for taskId=%d, displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        if (profile.getDeskIdForTask(runningTaskInfo.taskId) == null || profile.isVisibleTask(runningTaskInfo.taskId)) {
            return;
        }
        profile.removeClosingTask(runningTaskInfo.taskId);
        profile.removeTask(runningTaskInfo.taskId);
    }

    @Override // com.android.wm.shell.freeform.TaskChangeListener
    public void onTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo) {
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        boolean zIsActiveTask = profile.isActiveTask(runningTaskInfo.taskId);
        boolean zIsTaskPinned = isTaskPinned(runningTaskInfo);
        boolean zIsDesktopTask = isDesktopTask(runningTaskInfo);
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(runningTaskInfo.displayId);
        int i = runningTaskInfo.taskId;
        if (!zIsDesktopModeSupportedOnDisplay) {
            logD("onTaskChanging for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(i), Integer.valueOf(runningTaskInfo.displayId));
            if (zIsDesktopTask || !zIsActiveTask) {
                return;
            }
            logD("Removing previous desktop task#%d moved to non-desktop display#%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
            removeTask(profile, runningTaskInfo.taskId, false);
            return;
        }
        logD("onTaskChanging for taskId=%d, displayId=%d userId=%d currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b isPinned=%b isDesktopTask=%b", Integer.valueOf(i), Integer.valueOf(runningTaskInfo.displayId), Integer.valueOf(runningTaskInfo.userId), Integer.valueOf(this.shellController.getCurrentUserId()), Integer.valueOf(runningTaskInfo.parentTaskId), Boolean.valueOf(zIsFreeform), Boolean.valueOf(zIsActiveTask), Boolean.valueOf(zIsTaskPinned), Boolean.valueOf(zIsDesktopTask));
        if (!zIsDesktopTask && zIsActiveTask) {
            removeTask(profile, runningTaskInfo.taskId, false);
        } else if (zIsDesktopTask) {
            if (DesktopWallpaperActivity.Companion.isWallpaperTask(runningTaskInfo)) {
                logE("Trying to add freeform DesktopWallpaperActivity to DesktopRepository, returning early instead", new Object[0]);
            } else {
                addTask(profile, runningTaskInfo);
            }
        }
    }

    @Override // com.android.wm.shell.freeform.TaskChangeListener
    public void onTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(runningTaskInfo.displayId)) {
            logD("onTaskClosing for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
            return;
        }
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        boolean zIsActiveTask = profile.isActiveTask(runningTaskInfo.taskId);
        logD("onTaskClosing for taskId=%d, displayId=%d userId=%d currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId), Integer.valueOf(runningTaskInfo.userId), Integer.valueOf(this.shellController.getCurrentUserId()), Integer.valueOf(runningTaskInfo.parentTaskId), Boolean.valueOf(zIsFreeform), Boolean.valueOf(zIsActiveTask));
        if (zIsActiveTask) {
            boolean zIsMinimizedTask = profile.isMinimizedTask(runningTaskInfo.taskId);
            boolean zIsTrue = DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue();
            int i = runningTaskInfo.taskId;
            if (!zIsTrue) {
                removeTask(profile, i, true);
                removeTask(profile, runningTaskInfo.taskId, false);
                return;
            }
            removeTask(profile, i, true);
            if (zIsMinimizedTask) {
                updateTask(profile, runningTaskInfo.displayId, runningTaskInfo.taskId, false, runningTaskInfo.configuration.windowConfiguration.getBounds());
            } else {
                removeTask(profile, runningTaskInfo.taskId, false);
            }
        }
    }

    @Override // com.android.wm.shell.freeform.TaskChangeListener
    public void onTaskMovingToBack(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(runningTaskInfo.displayId)) {
            logD("onTaskMovingToBack for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
            return;
        }
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        boolean zIsActiveTask = profile.isActiveTask(runningTaskInfo.taskId);
        logD("onTaskMovingToBack for taskId=%d, displayId=%d userId=%d currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId), Integer.valueOf(runningTaskInfo.userId), Integer.valueOf(this.shellController.getCurrentUserId()), Integer.valueOf(runningTaskInfo.parentTaskId), Boolean.valueOf(zIsFreeform), Boolean.valueOf(zIsActiveTask));
        if (zIsActiveTask) {
            updateTask(profile, runningTaskInfo.displayId, runningTaskInfo.taskId, false, runningTaskInfo.configuration.windowConfiguration.getBounds());
        }
    }

    @Override // com.android.wm.shell.freeform.TaskChangeListener
    public void onTaskMovingToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(runningTaskInfo.displayId)) {
            logD("onTaskMovingToFront for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
            return;
        }
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        boolean zIsActiveTask = profile.isActiveTask(runningTaskInfo.taskId);
        boolean zIsTaskPinned = isTaskPinned(runningTaskInfo);
        boolean zIsDesktopTask = isDesktopTask(runningTaskInfo);
        logD("onTaskMovingToFront for taskId=%d, displayId=%d userId=%d currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b isPinned=%b isDesktopTask=%b", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId), Integer.valueOf(runningTaskInfo.userId), Integer.valueOf(this.shellController.getCurrentUserId()), Integer.valueOf(runningTaskInfo.parentTaskId), Boolean.valueOf(zIsFreeform), Boolean.valueOf(zIsActiveTask), Boolean.valueOf(zIsTaskPinned), Boolean.valueOf(zIsDesktopTask));
        if (!zIsDesktopTask && zIsActiveTask) {
            removeTask(profile, runningTaskInfo.taskId, false);
        }
        if (zIsDesktopTask) {
            if (DesktopWallpaperActivity.Companion.isWallpaperTask(runningTaskInfo)) {
                logE("Trying to add freeform DesktopWallpaperActivity to DesktopRepository, returning early instead", new Object[0]);
            } else {
                addTask(profile, runningTaskInfo);
            }
        }
    }

    @Override // com.android.wm.shell.freeform.TaskChangeListener
    public void onTaskOpening(ActivityManager.RunningTaskInfo runningTaskInfo) {
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        boolean zIsActiveTask = profile.isActiveTask(runningTaskInfo.taskId);
        logD("onTaskOpening for taskId=%d, displayId=%d userId=%d currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b isMinimized=%b isPinned=%b", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId), Integer.valueOf(runningTaskInfo.userId), Integer.valueOf(this.shellController.getCurrentUserId()), Integer.valueOf(runningTaskInfo.parentTaskId), Boolean.valueOf(zIsFreeform), Boolean.valueOf(zIsActiveTask), Boolean.valueOf(profile.isMinimizedTask(runningTaskInfo.taskId)), Boolean.valueOf(isTaskPinned(runningTaskInfo)));
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(runningTaskInfo.displayId)) {
            logD("onTaskOpening for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
        } else if (isDesktopTask(runningTaskInfo)) {
            addTask(profile, runningTaskInfo);
        } else if (zIsActiveTask) {
            removeTask(profile, runningTaskInfo.taskId, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
