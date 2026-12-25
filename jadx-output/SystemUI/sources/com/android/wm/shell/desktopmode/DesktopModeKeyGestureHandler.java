package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.window.DesktopExperienceFlags;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.oplus.flexibletask.tips.TipsManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopModeKeyGestureHandler implements InputManager.KeyGestureEventHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopModeKeyGestureHandler";
    private final String a11yAnnounceTextClosing;
    private final String a11yAnnounceTextMinimizing;
    private final AccessibilityManager accessibilityManager;
    private final Context context;
    private final Optional<DesktopModeWindowDecorViewModel> desktopModeWindowDecorViewModel;
    private final DesktopState desktopState;
    private final Optional<DesktopTasksController> desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private final FocusTransitionObserver focusTransitionObserver;
    private final KeyguardManager keyguardManager;
    private final ShellExecutor mainExecutor;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;

    public DesktopModeKeyGestureHandler(Context context, Optional<DesktopModeWindowDecorViewModel> optional, Optional<DesktopTasksController> optional2, DesktopUserRepositories desktopUserRepositories, InputManager inputManager, ShellTaskOrganizer shellTaskOrganizer, FocusTransitionObserver focusTransitionObserver, @ShellMainThread ShellExecutor shellExecutor, DisplayController displayController, DesktopState desktopState, AccessibilityManager accessibilityManager, ShellController shellController, KeyguardManager keyguardManager) {
        this.context = context;
        this.desktopModeWindowDecorViewModel = optional;
        this.desktopTasksController = optional2;
        this.desktopUserRepositories = desktopUserRepositories;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.focusTransitionObserver = focusTransitionObserver;
        this.mainExecutor = shellExecutor;
        this.displayController = displayController;
        this.desktopState = desktopState;
        this.accessibilityManager = accessibilityManager;
        this.shellController = shellController;
        this.keyguardManager = keyguardManager;
        this.a11yAnnounceTextMinimizing = context.getString(R.string.desktop_mode_talkback_state_minimizing);
        this.a11yAnnounceTextClosing = context.getString(R.string.desktop_mode_talkback_state_closing);
        if (optional2.isPresent() && optional.isPresent()) {
            inputManager.registerKeyGestureEventHandler(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{62, 68, 69, 71, 70, 77, 78, 81, 82}), this);
        }
    }

    private final ActivityManager.RunningTaskInfo getGloballyFocusedDesktopTask() {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        ArrayList<ActivityManager.RunningTaskInfo> runningTasks = this.shellTaskOrganizer.getRunningTasks();
        int size = runningTasks.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                runningTaskInfo = null;
                break;
            }
            runningTaskInfo = runningTasks.get(i);
            i++;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
            if (current.isActiveTask(runningTaskInfo2.taskId) && this.focusTransitionObserver.hasGlobalFocus(runningTaskInfo2)) {
                break;
            }
        }
        return runningTaskInfo;
    }

    private final ActivityManager.RunningTaskInfo getGloballyFocusedTaskToClose() {
        ActivityManager.RunningTaskInfo globallyFocusedDesktopTask = getGloballyFocusedDesktopTask();
        if (globallyFocusedDesktopTask != null) {
            logV("getGloballyFocusedTaskToClose: Found desktop task: %d", Integer.valueOf(globallyFocusedDesktopTask.taskId));
            return globallyFocusedDesktopTask;
        }
        List<ActivityManager.RunningTaskInfo> focusedNonDesktopTasks = this.desktopTasksController.get().getFocusedNonDesktopTasks(this.focusTransitionObserver.getGloballyFocusedDisplayId(), this.desktopUserRepositories.getCurrent().getUserId());
        int size = focusedNonDesktopTasks.size();
        if (size == 0) {
            logW("getGloballyFocusedTaskToClose: Task not found to close: globallyFocusedTaskId=%d globallyFocusedDisplayId=%d", Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedTaskId()), Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedDisplayId()));
            return null;
        }
        if (size == 1) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) CollectionsKt___CollectionsKt.single((List) focusedNonDesktopTasks);
            if (runningTaskInfo.getWindowingMode() == 1) {
                logV("getGloballyFocusedTaskToClose: Found fullscreen task: %d", Integer.valueOf(runningTaskInfo.taskId));
                return runningTaskInfo;
            }
            logW("getGloballyFocusedTaskToClose: Ignored focused single non-fullscreen task.", new Object[0]);
            return null;
        }
        if (size != 2) {
            logW("getGloballyFocusedTaskToClose: Ignored focused 3+ tasks.", new Object[0]);
            return null;
        }
        ActivityManager.RunningTaskInfo splitFocusedTask = DesktopTasksController.Companion.getSplitFocusedTask(focusedNonDesktopTasks.get(0), focusedNonDesktopTasks.get(1));
        if (splitFocusedTask.getWindowingMode() == 6) {
            logV("getGloballyFocusedTaskToClose: Found split screen task: %d", Integer.valueOf(splitFocusedTask.taskId));
            return splitFocusedTask;
        }
        logW("getGloballyFocusedTaskToClose: Ignored focused pair non-split-screen tasks.", new Object[0]);
        return null;
    }

    private final ActivityManager.RunningTaskInfo getGloballyFocusedTaskToMoveToNextDisplay() {
        Object next;
        ActivityManager.RunningTaskInfo globallyFocusedDesktopTask = getGloballyFocusedDesktopTask();
        if (globallyFocusedDesktopTask != null) {
            logV("getGloballyFocusedTaskToMoveToNextDisplay: Found globally focused desktop task to move: %d", Integer.valueOf(globallyFocusedDesktopTask.taskId));
            return globallyFocusedDesktopTask;
        }
        if (!this.desktopState.isProjectedMode()) {
            logV("getGloballyFocusedTaskToMoveToNextDisplay: Skip focusing fullscreen task because the device is not in the projected mode", new Object[0]);
            return null;
        }
        if (this.focusTransitionObserver.getGloballyFocusedDisplayId() != 0) {
            logV("getGloballyFocusedTaskToMoveToNextDisplay: Skip focusing fullscreen task because the focused display is not default display", new Object[0]);
            return null;
        }
        Iterator<T> it = this.desktopTasksController.get().getFocusedNonDesktopTasks(this.focusTransitionObserver.getGloballyFocusedDisplayId(), this.desktopUserRepositories.getCurrent().getUserId()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ActivityManager.RunningTaskInfo) next).getWindowingMode() == 1) {
                break;
            }
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) next;
        if (runningTaskInfo != null) {
            logV("getGloballyFocusedTaskToMoveToNextDisplay: Found globally focused fullscreen task to move: %d", Integer.valueOf(runningTaskInfo.taskId));
            return runningTaskInfo;
        }
        logW("No globally focused task to move: globallyFocusedTaskId=%d globallyFocusedDisplayId=%d", Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedTaskId()), Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedDisplayId()));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleA11y(String str) {
        if (this.accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent(64);
            accessibilityEvent.setClassName("android.widget.Toast");
            accessibilityEvent.setPackageName(this.context.getOpPackageName());
            accessibilityEvent.getText().add(str);
            this.accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        final ActivityManager.RunningTaskInfo globallyFocusedDesktopTask;
        if (this.keyguardManager.isKeyguardLocked()) {
            logV("Key gesture is ignored because keyguard is showing", new Object[0]);
        }
        if (this.shellController.isOverviewVisible(this.focusTransitionObserver.getGloballyFocusedDisplayId())) {
            logV("Key gesture is ignored because overview is visible", new Object[0]);
            return;
        }
        int keyGestureType = keyGestureEvent.getKeyGestureType();
        if (keyGestureType == 62) {
            logV("Key gesture MOVE_TO_NEXT_DISPLAY is handled", new Object[0]);
            final ActivityManager.RunningTaskInfo globallyFocusedTaskToMoveToNextDisplay = getGloballyFocusedTaskToMoveToNextDisplay();
            if (globallyFocusedTaskToMoveToNextDisplay != null) {
                this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler$handleKeyGestureEvent$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((DesktopTasksController) this.this$0.desktopTasksController.get()).moveToNextDesktopDisplay(globallyFocusedTaskToMoveToNextDisplay.taskId, this.this$0.desktopUserRepositories.getCurrent().getUserId(), DesktopModeEventLogger.Companion.EnterReason.KEYBOARD_SHORTCUT_ENTER);
                    }
                });
                return;
            }
            return;
        }
        if (keyGestureType == 77) {
            logV("Key gesture SWITCH_TO_PREVIOUS_DESK is handled", new Object[0]);
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler.handleKeyGestureEvent.2
                @Override // java.lang.Runnable
                public final void run() {
                    ((DesktopTasksController) DesktopModeKeyGestureHandler.this.desktopTasksController.get()).activatePreviousDesk(DesktopModeKeyGestureHandler.this.focusTransitionObserver.getGloballyFocusedDisplayId(), DesktopModeKeyGestureHandler.this.desktopUserRepositories.getCurrent().getUserId(), DesktopModeEventLogger.Companion.EnterReason.KEYBOARD_SHORTCUT_ENTER);
                }
            });
            return;
        }
        if (keyGestureType == 78) {
            logV("Key gesture SWITCH_TO_NEXT_DESK is handled", new Object[0]);
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler.handleKeyGestureEvent.3
                @Override // java.lang.Runnable
                public final void run() {
                    ((DesktopTasksController) DesktopModeKeyGestureHandler.this.desktopTasksController.get()).activateNextDesk(DesktopModeKeyGestureHandler.this.focusTransitionObserver.getGloballyFocusedDisplayId(), DesktopModeKeyGestureHandler.this.desktopUserRepositories.getCurrent().getUserId(), DesktopModeEventLogger.Companion.EnterReason.KEYBOARD_SHORTCUT_ENTER);
                }
            });
            return;
        }
        if (keyGestureType == 81) {
            logV("Key gesture KEY_GESTURE_TYPE_QUIT_FOCUSED_DESKTOP_TASK is handled", new Object[0]);
            if (DesktopExperienceFlags.CLOSE_FULLSCREEN_AND_SPLITSCREEN_KEYBOARD_SHORTCUT.isTrue()) {
                globallyFocusedDesktopTask = getGloballyFocusedTaskToClose();
            } else {
                globallyFocusedDesktopTask = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask != null) {
                    logV("Found focused desktop task %d to close", Integer.valueOf(globallyFocusedDesktopTask.taskId));
                } else {
                    logV("Globally focused desktop task is not found to close. focusedDisplay=%d", Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedDisplayId()));
                }
            }
            if (globallyFocusedDesktopTask == null) {
                return;
            }
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler.handleKeyGestureEvent.8
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopModeKeyGestureHandler desktopModeKeyGestureHandler = DesktopModeKeyGestureHandler.this;
                    desktopModeKeyGestureHandler.handleA11y(desktopModeKeyGestureHandler.a11yAnnounceTextClosing);
                    ((DesktopModeWindowDecorViewModel) DesktopModeKeyGestureHandler.this.desktopModeWindowDecorViewModel.get()).closeTask(globallyFocusedDesktopTask);
                }
            });
            return;
        }
        if (keyGestureType == 82) {
            logV("Key gesture TOGGLE_FULLSCREEN is handled", new Object[0]);
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler.handleKeyGestureEvent.9
                @Override // java.lang.Runnable
                public final void run() {
                    ((DesktopTasksController) DesktopModeKeyGestureHandler.this.desktopTasksController.get()).toggleFocusedTaskFullscreenState(DesktopModeKeyGestureHandler.this.focusTransitionObserver.getGloballyFocusedDisplayId(), DesktopModeKeyGestureHandler.this.desktopUserRepositories.getCurrent().getUserId(), DesktopModeTransitionSource.KEYBOARD_SHORTCUT);
                }
            });
            return;
        }
        switch (keyGestureType) {
            case 68:
                logV("Key gesture SNAP_LEFT_FREEFORM_WINDOW is handled", new Object[0]);
                final ActivityManager.RunningTaskInfo globallyFocusedDesktopTask2 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask2 != null) {
                    this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler$handleKeyGestureEvent$4$1
                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            ((DesktopModeWindowDecorViewModel) this.this$0.desktopModeWindowDecorViewModel.get()).onSnapResize(globallyFocusedDesktopTask2.taskId, true, DesktopModeEventLogger.Companion.InputMethod.KEYBOARD, false);
                        }
                    });
                    break;
                }
                break;
            case 69:
                logV("Key gesture SNAP_RIGHT_FREEFORM_WINDOW is handled", new Object[0]);
                final ActivityManager.RunningTaskInfo globallyFocusedDesktopTask3 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask3 != null) {
                    this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler$handleKeyGestureEvent$5$1
                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            ((DesktopModeWindowDecorViewModel) this.this$0.desktopModeWindowDecorViewModel.get()).onSnapResize(globallyFocusedDesktopTask3.taskId, false, DesktopModeEventLogger.Companion.InputMethod.KEYBOARD, false);
                        }
                    });
                    break;
                }
                break;
            case TipsManager.POSITION_CORRECTION_VALUE_70 /* 70 */:
                logV("Key gesture MINIMIZE_FREEFORM_WINDOW is handled", new Object[0]);
                final ActivityManager.RunningTaskInfo globallyFocusedDesktopTask4 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask4 != null) {
                    this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler$handleKeyGestureEvent$7$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            DesktopModeKeyGestureHandler desktopModeKeyGestureHandler = this.this$0;
                            desktopModeKeyGestureHandler.handleA11y(desktopModeKeyGestureHandler.a11yAnnounceTextMinimizing);
                            ((DesktopTasksController) this.this$0.desktopTasksController.get()).minimizeTask(globallyFocusedDesktopTask4, DesktopModeEventLogger.Companion.MinimizeReason.KEY_GESTURE);
                        }
                    });
                    break;
                }
                break;
            case 71:
                logV("Key gesture TOGGLE_MAXIMIZE_FREEFORM_WINDOW is handled", new Object[0]);
                final ActivityManager.RunningTaskInfo globallyFocusedDesktopTask5 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask5 != null) {
                    int i = globallyFocusedDesktopTask5.displayId;
                    final DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
                    if (displayLayout != null) {
                        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler$handleKeyGestureEvent$6$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                DesktopTasksController desktopTasksController = (DesktopTasksController) this.this$0.desktopTasksController.get();
                                ActivityManager.RunningTaskInfo runningTaskInfo = globallyFocusedDesktopTask5;
                                desktopTasksController.toggleDesktopTaskSize(runningTaskInfo, new ToggleTaskSizeInteraction(DesktopModeUtils.isTaskMaximized(runningTaskInfo, displayLayout), ToggleTaskSizeInteraction.Source.KEYBOARD_SHORTCUT, DesktopModeEventLogger.Companion.InputMethod.KEYBOARD));
                            }
                        });
                        break;
                    } else {
                        logW("Display %d is not found, task displayId might be stale", Integer.valueOf(i));
                        break;
                    }
                }
                break;
        }
    }

    public final boolean quitFocusedDesktopTask() {
        final ActivityManager.RunningTaskInfo globallyFocusedDesktopTask = getGloballyFocusedDesktopTask();
        if (globallyFocusedDesktopTask == null) {
            logV("Globally focused desktop task is not found to close. focusedDisplayId=%d", Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedDisplayId()));
            return false;
        }
        logV("Found focused desktop task %d to close", Integer.valueOf(globallyFocusedDesktopTask.taskId));
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler.quitFocusedDesktopTask.1
            @Override // java.lang.Runnable
            public final void run() {
                ((DesktopModeWindowDecorViewModel) DesktopModeKeyGestureHandler.this.desktopModeWindowDecorViewModel.get()).closeTask(globallyFocusedDesktopTask);
            }
        });
        return true;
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
