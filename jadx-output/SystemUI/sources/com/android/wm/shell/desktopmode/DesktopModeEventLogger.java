package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.util.EventLog;
import android.view.MotionEvent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.FrameworkStatsLog;
import com.android.wm.shell.EventLogTags;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.oplus.transition.ShellContinuousTransitionController;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModeEventLogger {
    public static final Companion Companion = new Companion(null);
    private static final int DESKTOP_MODE_ATOM_ID = 818;
    private static final int DESKTOP_MODE_TASK_SIZE_UPDATED_ATOM_ID = 935;
    private static final int DESKTOP_MODE_TASK_UPDATE_ATOM_ID = 819;
    public static final int NO_SESSION_ID = 0;
    public static final int UNSET_FOCUS_REASON = 0;
    public static final int UNSET_MINIMIZE_REASON = 0;
    public static final int UNSET_UNMINIMIZE_REASON = 0;
    private boolean wasPreviousTransitionExitByScreenOff;
    private final Random random = new SecureRandom();
    private final AtomicInteger currentSessionId = new AtomicInteger(0);
    private final Map<Integer, Integer> deskToSessionId = new LinkedHashMap();
    private final Map<Integer, Companion.ExitReason> pendingLogSessionExit = new LinkedHashMap();

    private final Companion.TaskSizeUpdate createTaskSizeUpdate(Companion.ResizeTrigger resizeTrigger, Companion.InputMethod inputMethod, ActivityManager.RunningTaskInfo runningTaskInfo, Integer num, Integer num2, DisplayController displayController) {
        DisplayLayout displayLayout;
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        return new Companion.TaskSizeUpdate(resizeTrigger, inputMethod, runningTaskInfo.taskId, runningTaskInfo.effectiveUid, num2 != null ? num2.intValue() : bounds.height(), num != null ? num.intValue() : bounds.width(), (displayController == null || (displayLayout = displayController.getDisplayLayout(runningTaskInfo.displayId)) == null) ? null : Integer.valueOf(displayLayout.width() * displayLayout.height()));
    }

    public static /* synthetic */ Companion.TaskSizeUpdate createTaskSizeUpdate$default(DesktopModeEventLogger desktopModeEventLogger, Companion.ResizeTrigger resizeTrigger, Companion.InputMethod inputMethod, ActivityManager.RunningTaskInfo runningTaskInfo, Integer num, Integer num2, DisplayController displayController, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            displayController = null;
        }
        return desktopModeEventLogger.createTaskSizeUpdate(resizeTrigger, inputMethod, runningTaskInfo, num, num2, displayController);
    }

    private final int generateSessionId() {
        return this.random.nextInt(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) + 1;
    }

    @VisibleForTesting
    public static /* synthetic */ void getCurrentSessionId$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getDeskToSessionId$annotations() {
    }

    public static final Companion.EnterReason getEnterReason(DesktopModeTransitionSource desktopModeTransitionSource) {
        return Companion.getEnterReason(desktopModeTransitionSource);
    }

    public static final Companion.ExitReason getExitReason(DesktopModeTransitionSource desktopModeTransitionSource) {
        return Companion.getExitReason(desktopModeTransitionSource);
    }

    public static final Companion.InputMethod getInputMethodFromMotionEvent(MotionEvent motionEvent) {
        return Companion.getInputMethodFromMotionEvent(motionEvent);
    }

    public static final Companion.InputMethod getInputMethodType(int i) {
        return Companion.getInputMethodType(i);
    }

    public static /* synthetic */ void logTaskAdded$default(DesktopModeEventLogger desktopModeEventLogger, Companion.TaskUpdate taskUpdate, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = -1;
        }
        desktopModeEventLogger.logTaskAdded(taskUpdate, num);
    }

    public static /* synthetic */ void logTaskInfoChanged$default(DesktopModeEventLogger desktopModeEventLogger, Companion.TaskUpdate taskUpdate, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = -1;
        }
        desktopModeEventLogger.logTaskInfoChanged(taskUpdate, num);
    }

    public static /* synthetic */ void logTaskRemoved$default(DesktopModeEventLogger desktopModeEventLogger, Companion.TaskUpdate taskUpdate, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = -1;
        }
        desktopModeEventLogger.logTaskRemoved(taskUpdate, num);
    }

    public static /* synthetic */ void logTaskResizingEnded$default(DesktopModeEventLogger desktopModeEventLogger, Companion.ResizeTrigger resizeTrigger, Companion.InputMethod inputMethod, ActivityManager.RunningTaskInfo runningTaskInfo, Integer num, Integer num2, DisplayController displayController, Integer num3, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            displayController = null;
        }
        desktopModeEventLogger.logTaskResizingEnded(resizeTrigger, inputMethod, runningTaskInfo, num, num2, displayController, num3);
    }

    public static /* synthetic */ void logTaskResizingStarted$default(DesktopModeEventLogger desktopModeEventLogger, Companion.ResizeTrigger resizeTrigger, Companion.InputMethod inputMethod, ActivityManager.RunningTaskInfo runningTaskInfo, Integer num, Integer num2, DisplayController displayController, Integer num3, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            displayController = null;
        }
        desktopModeEventLogger.logTaskResizingStarted(resizeTrigger, inputMethod, runningTaskInfo, num, num2, displayController, num3);
    }

    private final void logTaskSizeUpdated(int i, int i2, Companion.TaskSizeUpdate taskSizeUpdate) {
        Companion.ResizeTrigger resizeTrigger = taskSizeUpdate.getResizeTrigger();
        if (resizeTrigger == null) {
            resizeTrigger = Companion.ResizeTrigger.UNKNOWN_RESIZE_TRIGGER;
        }
        int trigger = resizeTrigger.getTrigger();
        Companion.InputMethod inputMethod = taskSizeUpdate.getInputMethod();
        if (inputMethod == null) {
            inputMethod = Companion.InputMethod.UNKNOWN_INPUT_METHOD;
        }
        int method = inputMethod.getMethod();
        int instanceId = taskSizeUpdate.getInstanceId();
        int uid = taskSizeUpdate.getUid();
        int taskHeight = taskSizeUpdate.getTaskHeight();
        int taskWidth = taskSizeUpdate.getTaskWidth();
        Integer displayArea = taskSizeUpdate.getDisplayArea();
        FrameworkStatsLog.write(DESKTOP_MODE_TASK_SIZE_UPDATED_ATOM_ID, trigger, i, method, i2, instanceId, uid, taskHeight, taskWidth, displayArea != null ? displayArea.intValue() : -1);
    }

    private final void logTaskUpdate(int i, int i2, Companion.TaskUpdate taskUpdate) {
        int instanceId = taskUpdate.getInstanceId();
        int uid = taskUpdate.getUid();
        int taskHeight = taskUpdate.getTaskHeight();
        int taskWidth = taskUpdate.getTaskWidth();
        int taskX = taskUpdate.getTaskX();
        int taskY = taskUpdate.getTaskY();
        Companion.MinimizeReason minimizeReason = taskUpdate.getMinimizeReason();
        int reason = minimizeReason != null ? minimizeReason.getReason() : 0;
        Companion.UnminimizeReason unminimizeReason = taskUpdate.getUnminimizeReason();
        int reason2 = unminimizeReason != null ? unminimizeReason.getReason() : 0;
        int visibleTaskCount = taskUpdate.getVisibleTaskCount();
        Companion.FocusReason focusReason = taskUpdate.getFocusReason();
        FrameworkStatsLog.write(DESKTOP_MODE_TASK_UPDATE_ATOM_ID, i, instanceId, uid, taskHeight, taskWidth, taskX, taskY, i2, reason, reason2, visibleTaskCount, focusReason != null ? focusReason.getReason() : 0);
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(taskUpdate.getInstanceId());
        Integer numValueOf3 = Integer.valueOf(taskUpdate.getUid());
        Integer numValueOf4 = Integer.valueOf(taskUpdate.getTaskHeight());
        Integer numValueOf5 = Integer.valueOf(taskUpdate.getTaskWidth());
        Integer numValueOf6 = Integer.valueOf(taskUpdate.getTaskX());
        Integer numValueOf7 = Integer.valueOf(taskUpdate.getTaskY());
        Integer numValueOf8 = Integer.valueOf(i2);
        Companion.MinimizeReason minimizeReason2 = taskUpdate.getMinimizeReason();
        Integer numValueOf9 = Integer.valueOf(minimizeReason2 != null ? minimizeReason2.getReason() : 0);
        Companion.UnminimizeReason unminimizeReason2 = taskUpdate.getUnminimizeReason();
        Integer numValueOf10 = Integer.valueOf(unminimizeReason2 != null ? unminimizeReason2.getReason() : 0);
        Integer numValueOf11 = Integer.valueOf(taskUpdate.getVisibleTaskCount());
        Companion.FocusReason focusReason2 = taskUpdate.getFocusReason();
        EventLog.writeEvent(EventLogTags.WM_SHELL_DESKTOP_MODE_TASK_UPDATE, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, numValueOf10, numValueOf11, Integer.valueOf(focusReason2 != null ? focusReason2.getReason() : 0));
    }

    public final AtomicInteger getCurrentSessionId() {
        return this.currentSessionId;
    }

    public final Map<Integer, Integer> getDeskToSessionId() {
        return this.deskToSessionId;
    }

    public final void logPendingSessionExit(int i, Companion.ExitReason exitReason) {
        Integer num = this.deskToSessionId.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: No session id found for logging exit from deskId: %d", new Object[]{Integer.valueOf(i)});
        } else {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session pending exit, session: %d deskId: %d reason: %s", new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(i), exitReason.name()});
            this.pendingLogSessionExit.put(Integer.valueOf(i), exitReason);
        }
    }

    public final void logScreenOff() {
        final Companion.ExitReason exitReason = Companion.ExitReason.SCREEN_OFF;
        this.deskToSessionId.forEach(new BiConsumer() { // from class: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logScreenOff.1
            @Override // java.util.function.BiConsumer
            public final void accept(Integer num, Integer num2) {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session exit, session: %d deskId: %d reason: %s", new Object[]{num2, num, exitReason.name()});
                FrameworkStatsLog.write(DesktopModeEventLogger.DESKTOP_MODE_ATOM_ID, 2, 0, exitReason.getReason(), num2.intValue());
                EventLog.writeEvent(EventLogTags.WM_SHELL_EXIT_DESKTOP_MODE, Integer.valueOf(exitReason.getReason()), num2);
            }
        });
        this.wasPreviousTransitionExitByScreenOff = true;
        this.deskToSessionId.clear();
    }

    public final void logSessionEnter(int i, Companion.EnterReason enterReason) {
        if (this.deskToSessionId.containsKey(Integer.valueOf(i))) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Existing desktop session: %d found on desk: %d mode enter", new Object[]{this.deskToSessionId.get(Integer.valueOf(i)), Integer.valueOf(i)});
        }
        int iGenerateSessionId = generateSessionId();
        this.deskToSessionId.put(Integer.valueOf(i), Integer.valueOf(iGenerateSessionId));
        if (this.wasPreviousTransitionExitByScreenOff && enterReason == Companion.EnterReason.UNKNOWN_ENTER) {
            this.wasPreviousTransitionExitByScreenOff = false;
            enterReason = Companion.EnterReason.SCREEN_ON;
        }
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session enter, session: %d deskId: %d reason: %s", new Object[]{Integer.valueOf(iGenerateSessionId), Integer.valueOf(i), enterReason.name()});
        FrameworkStatsLog.write(DESKTOP_MODE_ATOM_ID, 1, enterReason.getReason(), 0, iGenerateSessionId);
        EventLog.writeEvent(EventLogTags.WM_SHELL_ENTER_DESKTOP_MODE, Integer.valueOf(enterReason.getReason()), Integer.valueOf(iGenerateSessionId));
    }

    @Deprecated
    public final void logSessionExit(Companion.ExitReason exitReason) {
        int andSet = this.currentSessionId.getAndSet(0);
        if (andSet == 0) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: No session id found for logging exit from desktop mode", new Object[0]);
            return;
        }
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session exit, session: %d reason: %s", new Object[]{Integer.valueOf(andSet), exitReason.name()});
        FrameworkStatsLog.write(DESKTOP_MODE_ATOM_ID, 2, 0, exitReason.getReason(), andSet);
        EventLog.writeEvent(EventLogTags.WM_SHELL_EXIT_DESKTOP_MODE, Integer.valueOf(exitReason.getReason()), Integer.valueOf(andSet));
    }

    public final void logSessionExitIfNeeded() {
        this.pendingLogSessionExit.forEach(new BiConsumer() { // from class: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logSessionExitIfNeeded.1
            @Override // java.util.function.BiConsumer
            public final void accept(Integer num, Companion.ExitReason exitReason) {
                Integer num2 = DesktopModeEventLogger.this.getDeskToSessionId().get(num);
                if (num2 == null) {
                    num2 = 0;
                }
                int iIntValue = num2.intValue();
                if (iIntValue != 0) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session exit, session: %d deskId: %d reason: %s", new Object[]{Integer.valueOf(iIntValue), num, exitReason.name()});
                    FrameworkStatsLog.write(DesktopModeEventLogger.DESKTOP_MODE_ATOM_ID, 2, 0, exitReason.getReason(), iIntValue);
                    EventLog.writeEvent(EventLogTags.WM_SHELL_EXIT_DESKTOP_MODE, Integer.valueOf(exitReason.getReason()), Integer.valueOf(iIntValue));
                }
                DesktopModeEventLogger.this.getDeskToSessionId().remove(num);
            }
        });
        this.pendingLogSessionExit.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logTaskAdded(com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.TaskUpdate r4, java.lang.Integer r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L28
            int r0 = r5.intValue()
            r1 = -1
            if (r0 == r1) goto Lb
            r0 = r5
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L28
            int r0 = r0.intValue()
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r3.deskToSessionId
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r1.getOrDefault(r0, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L2e
        L28:
            java.util.concurrent.atomic.AtomicInteger r0 = r3.currentSessionId
            int r0 = r0.get()
        L2e:
            if (r0 != 0) goto L3c
            com.android.wm.shell.protolog.ShellProtoLogGroup r3 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r4 = "DesktopModeLogger: No session id found for logging task added in deskId: %d"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            com.android.internal.protolog.ProtoLog.w(r3, r4, r5)
            return
        L3c:
            com.android.wm.shell.protolog.ShellProtoLogGroup r5 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r2 = r4.getInstanceId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "DesktopModeLogger: Logging task added, session: %d taskId: %d"
            com.android.internal.protolog.ProtoLog.v(r5, r2, r1)
            r5 = 1
            r3.logTaskUpdate(r5, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logTaskAdded(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskUpdate, java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logTaskInfoChanged(com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.TaskUpdate r4, java.lang.Integer r5) {
        /*
            r3 = this;
            r0 = 0
            if (r5 == 0) goto L27
            int r1 = r5.intValue()
            r2 = -1
            if (r1 == r2) goto Lb
            goto Lc
        Lb:
            r5 = 0
        Lc:
            if (r5 == 0) goto L27
            int r5 = r5.intValue()
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r3.deskToSessionId
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object r5 = r1.getOrDefault(r5, r2)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            goto L2d
        L27:
            java.util.concurrent.atomic.AtomicInteger r5 = r3.currentSessionId
            int r5 = r5.get()
        L2d:
            if (r5 != 0) goto L39
            com.android.wm.shell.protolog.ShellProtoLogGroup r3 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r4 = "DesktopModeLogger: No session id found for logging task info changed"
            java.lang.Object[] r5 = new java.lang.Object[r0]
            com.android.internal.protolog.ProtoLog.w(r3, r4, r5)
            return
        L39:
            com.android.wm.shell.protolog.ShellProtoLogGroup r0 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            int r2 = r4.getInstanceId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "DesktopModeLogger: Logging task info changed, session: %d taskId: %d"
            com.android.internal.protolog.ProtoLog.v(r0, r2, r1)
            r0 = 3
            r3.logTaskUpdate(r0, r5, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logTaskInfoChanged(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskUpdate, java.lang.Integer):void");
    }

    public final void logTaskInfoStateInit() {
        logTaskUpdate(4, 0, new Companion.TaskUpdate(0, 0, 0, 0, 0, 0, null, null, 0, null, 704, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logTaskRemoved(com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.TaskUpdate r4, java.lang.Integer r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L28
            int r0 = r5.intValue()
            r1 = -1
            if (r0 == r1) goto Lb
            r0 = r5
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L28
            int r0 = r0.intValue()
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r3.deskToSessionId
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r1.getOrDefault(r0, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L2e
        L28:
            java.util.concurrent.atomic.AtomicInteger r0 = r3.currentSessionId
            int r0 = r0.get()
        L2e:
            if (r0 != 0) goto L3c
            com.android.wm.shell.protolog.ShellProtoLogGroup r3 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r4 = "DesktopModeLogger: No session id found for logging task removed in deskId: %d"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            com.android.internal.protolog.ProtoLog.w(r3, r4, r5)
            return
        L3c:
            com.android.wm.shell.protolog.ShellProtoLogGroup r5 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r2 = r4.getInstanceId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "DesktopModeLogger: Logging task remove, session: %d taskId: %d"
            com.android.internal.protolog.ProtoLog.v(r5, r2, r1)
            r5 = 2
            r3.logTaskUpdate(r5, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logTaskRemoved(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskUpdate, java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logTaskResizingEnded(com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.ResizeTrigger r8, com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.InputMethod r9, android.app.ActivityManager.RunningTaskInfo r10, java.lang.Integer r11, java.lang.Integer r12, com.android.wm.shell.common.DisplayController r13, java.lang.Integer r14) {
        /*
            r7 = this;
            android.window.DesktopModeFlags r0 = android.window.DesktopModeFlags.ENABLE_RESIZING_METRICS
            boolean r0 = r0.isTrue()
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 0
            if (r14 == 0) goto L30
            int r1 = r14.intValue()
            r2 = -1
            if (r1 == r2) goto L14
            goto L15
        L14:
            r14 = 0
        L15:
            if (r14 == 0) goto L30
            int r14 = r14.intValue()
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r7.deskToSessionId
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object r14 = r1.getOrDefault(r14, r2)
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            goto L36
        L30:
            java.util.concurrent.atomic.AtomicInteger r14 = r7.currentSessionId
            int r14 = r14.get()
        L36:
            if (r14 != 0) goto L42
            com.android.wm.shell.protolog.ShellProtoLogGroup r7 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r8 = "DesktopModeLogger: No session id found for logging end of task resizing"
            java.lang.Object[] r9 = new java.lang.Object[r0]
            com.android.internal.protolog.ProtoLog.w(r7, r8, r9)
            return
        L42:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskSizeUpdate r7 = r0.createTaskSizeUpdate(r1, r2, r3, r4, r5, r6)
            com.android.wm.shell.protolog.ShellProtoLogGroup r8 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.Integer r9 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r7}
            java.lang.String r10 = "DesktopModeLogger: Logging task resize is ending, session: %d, taskSizeUpdate: %s"
            com.android.internal.protolog.ProtoLog.v(r8, r10, r9)
            r8 = 2
            r0.logTaskSizeUpdated(r8, r14, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logTaskResizingEnded(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod, android.app.ActivityManager$RunningTaskInfo, java.lang.Integer, java.lang.Integer, com.android.wm.shell.common.DisplayController, java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logTaskResizingStarted(com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.ResizeTrigger r8, com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.InputMethod r9, android.app.ActivityManager.RunningTaskInfo r10, java.lang.Integer r11, java.lang.Integer r12, com.android.wm.shell.common.DisplayController r13, java.lang.Integer r14) {
        /*
            r7 = this;
            android.window.DesktopModeFlags r0 = android.window.DesktopModeFlags.ENABLE_RESIZING_METRICS
            boolean r0 = r0.isTrue()
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 0
            if (r14 == 0) goto L30
            int r1 = r14.intValue()
            r2 = -1
            if (r1 == r2) goto L14
            goto L15
        L14:
            r14 = 0
        L15:
            if (r14 == 0) goto L30
            int r14 = r14.intValue()
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r7.deskToSessionId
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object r14 = r1.getOrDefault(r14, r2)
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            goto L36
        L30:
            java.util.concurrent.atomic.AtomicInteger r14 = r7.currentSessionId
            int r14 = r14.get()
        L36:
            if (r14 != 0) goto L42
            com.android.wm.shell.protolog.ShellProtoLogGroup r7 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r8 = "DesktopModeLogger: No session id found for logging start of task resizing"
            java.lang.Object[] r9 = new java.lang.Object[r0]
            com.android.internal.protolog.ProtoLog.w(r7, r8, r9)
            return
        L42:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskSizeUpdate r7 = r0.createTaskSizeUpdate(r1, r2, r3, r4, r5, r6)
            com.android.wm.shell.protolog.ShellProtoLogGroup r8 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.Integer r9 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r7}
            java.lang.String r10 = "DesktopModeLogger: Logging task resize is starting, session: %d, taskSizeUpdate: %s"
            com.android.internal.protolog.ProtoLog.v(r8, r10, r9)
            r8 = 1
            r0.logTaskSizeUpdated(r8, r14, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logTaskResizingStarted(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod, android.app.ActivityManager$RunningTaskInfo, java.lang.Integer, java.lang.Integer, com.android.wm.shell.common.DisplayController, java.lang.Integer):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class EnterReason {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ EnterReason[] $VALUES;
            private final int reason;
            public static final EnterReason UNKNOWN_ENTER = new EnterReason("UNKNOWN_ENTER", 0, 0);
            public static final EnterReason OVERVIEW = new EnterReason("OVERVIEW", 1, 1);
            public static final EnterReason APP_HANDLE_DRAG = new EnterReason("APP_HANDLE_DRAG", 2, 2);
            public static final EnterReason APP_HANDLE_MENU_BUTTON = new EnterReason("APP_HANDLE_MENU_BUTTON", 3, 3);
            public static final EnterReason APP_FREEFORM_INTENT = new EnterReason("APP_FREEFORM_INTENT", 4, 4);
            public static final EnterReason KEYBOARD_SHORTCUT_ENTER = new EnterReason("KEYBOARD_SHORTCUT_ENTER", 5, 5);
            public static final EnterReason SCREEN_ON = new EnterReason("SCREEN_ON", 6, 6);
            public static final EnterReason OVERVIEW_TASK_MENU = new EnterReason("OVERVIEW_TASK_MENU", 7, 7);
            public static final EnterReason ADB_COMMAND = new EnterReason("ADB_COMMAND", 8, 8);
            public static final EnterReason RECENTS = new EnterReason("RECENTS", 9, 9);
            public static final EnterReason EXIT_PIP = new EnterReason("EXIT_PIP", 10, 10);
            public static final EnterReason DISPLAY_CONNECT = new EnterReason("DISPLAY_CONNECT", 11, 11);
            public static final EnterReason DESK_REPARENT = new EnterReason("DESK_REPARENT", 12, 12);
            public static final EnterReason APP_SELF_REPOSITION = new EnterReason("APP_SELF_REPOSITION", 13, 13);
            public static final EnterReason TASKBAR_ICON = new EnterReason("TASKBAR_ICON", 14, 14);
            public static final EnterReason TASK_LAUNCH = new EnterReason("TASK_LAUNCH", 15, 15);
            public static final EnterReason CLIENT_REQUEST_EXIT_FULLSCREEN = new EnterReason("CLIENT_REQUEST_EXIT_FULLSCREEN", 16, 16);

            private static final /* synthetic */ EnterReason[] $values() {
                return new EnterReason[]{UNKNOWN_ENTER, OVERVIEW, APP_HANDLE_DRAG, APP_HANDLE_MENU_BUTTON, APP_FREEFORM_INTENT, KEYBOARD_SHORTCUT_ENTER, SCREEN_ON, OVERVIEW_TASK_MENU, ADB_COMMAND, RECENTS, EXIT_PIP, DISPLAY_CONNECT, DESK_REPARENT, APP_SELF_REPOSITION, TASKBAR_ICON, TASK_LAUNCH, CLIENT_REQUEST_EXIT_FULLSCREEN};
            }

            static {
                EnterReason[] enterReasonArr$values = $values();
                $VALUES = enterReasonArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(enterReasonArr$values);
            }

            private EnterReason(String str, int i, int i2) {
                this.reason = i2;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static EnterReason valueOf(String str) {
                return (EnterReason) Enum.valueOf(EnterReason.class, str);
            }

            public static EnterReason[] values() {
                return (EnterReason[]) $VALUES.clone();
            }

            public final int getReason() {
                return this.reason;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class ExitReason {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ExitReason[] $VALUES;
            private final int reason;
            public static final ExitReason UNKNOWN_EXIT = new ExitReason("UNKNOWN_EXIT", 0, 0);
            public static final ExitReason DRAG_TO_EXIT = new ExitReason("DRAG_TO_EXIT", 1, 1);
            public static final ExitReason APP_HANDLE_MENU_BUTTON_EXIT = new ExitReason("APP_HANDLE_MENU_BUTTON_EXIT", 2, 2);
            public static final ExitReason KEYBOARD_SHORTCUT_EXIT = new ExitReason("KEYBOARD_SHORTCUT_EXIT", 3, 3);
            public static final ExitReason RETURN_HOME_OR_OVERVIEW = new ExitReason("RETURN_HOME_OR_OVERVIEW", 4, 4);
            public static final ExitReason TASK_FINISHED = new ExitReason("TASK_FINISHED", 5, 5);
            public static final ExitReason SCREEN_OFF = new ExitReason("SCREEN_OFF", 6, 6);
            public static final ExitReason TASK_MINIMIZED = new ExitReason("TASK_MINIMIZED", 7, 7);
            public static final ExitReason TASK_MOVED_TO_BACK = new ExitReason("TASK_MOVED_TO_BACK", 8, 8);
            public static final ExitReason DISPLAY_DISCONNECTED = new ExitReason("DISPLAY_DISCONNECTED", 9, 9);
            public static final ExitReason FULLSCREEN_LAUNCH = new ExitReason("FULLSCREEN_LAUNCH", 10, 10);
            public static final ExitReason ADB_COMMAND_EXIT = new ExitReason("ADB_COMMAND_EXIT", 11, 11);
            public static final ExitReason TASK_MOVED_FROM_DESK = new ExitReason("TASK_MOVED_FROM_DESK", 12, 12);
            public static final ExitReason RECENTS_DISMISS = new ExitReason("RECENTS_DISMISS", 13, 13);
            public static final ExitReason ENTER_PIP = new ExitReason("ENTER_PIP", 14, 14);
            public static final ExitReason ENTER_BUBBLE = new ExitReason("ENTER_BUBBLE", 15, 15);
            public static final ExitReason CLIENT_REQUEST_ENTER_FULLSCREEN = new ExitReason("CLIENT_REQUEST_ENTER_FULLSCREEN", 16, 16);

            private static final /* synthetic */ ExitReason[] $values() {
                return new ExitReason[]{UNKNOWN_EXIT, DRAG_TO_EXIT, APP_HANDLE_MENU_BUTTON_EXIT, KEYBOARD_SHORTCUT_EXIT, RETURN_HOME_OR_OVERVIEW, TASK_FINISHED, SCREEN_OFF, TASK_MINIMIZED, TASK_MOVED_TO_BACK, DISPLAY_DISCONNECTED, FULLSCREEN_LAUNCH, ADB_COMMAND_EXIT, TASK_MOVED_FROM_DESK, RECENTS_DISMISS, ENTER_PIP, ENTER_BUBBLE, CLIENT_REQUEST_ENTER_FULLSCREEN};
            }

            static {
                ExitReason[] exitReasonArr$values = $values();
                $VALUES = exitReasonArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(exitReasonArr$values);
            }

            private ExitReason(String str, int i, int i2) {
                this.reason = i2;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static ExitReason valueOf(String str) {
                return (ExitReason) Enum.valueOf(ExitReason.class, str);
            }

            public static ExitReason[] values() {
                return (ExitReason[]) $VALUES.clone();
            }

            public final int getReason() {
                return this.reason;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class FocusReason {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ FocusReason[] $VALUES;
            public static final FocusReason UNKNOWN = new FocusReason("UNKNOWN", 0, 1);
            private final int reason;

            private static final /* synthetic */ FocusReason[] $values() {
                return new FocusReason[]{UNKNOWN};
            }

            static {
                FocusReason[] focusReasonArr$values = $values();
                $VALUES = focusReasonArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(focusReasonArr$values);
            }

            private FocusReason(String str, int i, int i2) {
                this.reason = i2;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static FocusReason valueOf(String str) {
                return (FocusReason) Enum.valueOf(FocusReason.class, str);
            }

            public static FocusReason[] values() {
                return (FocusReason[]) $VALUES.clone();
            }

            public final int getReason() {
                return this.reason;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class InputMethod {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ InputMethod[] $VALUES;
            private final int method;
            public static final InputMethod UNKNOWN_INPUT_METHOD = new InputMethod("UNKNOWN_INPUT_METHOD", 0, 0);
            public static final InputMethod TOUCH = new InputMethod("TOUCH", 1, 1);
            public static final InputMethod STYLUS = new InputMethod("STYLUS", 2, 2);
            public static final InputMethod MOUSE = new InputMethod("MOUSE", 3, 3);
            public static final InputMethod TOUCHPAD = new InputMethod("TOUCHPAD", 4, 4);
            public static final InputMethod KEYBOARD = new InputMethod("KEYBOARD", 5, 5);
            public static final InputMethod ACCESSIBILITY = new InputMethod("ACCESSIBILITY", 6, 6);

            private static final /* synthetic */ InputMethod[] $values() {
                return new InputMethod[]{UNKNOWN_INPUT_METHOD, TOUCH, STYLUS, MOUSE, TOUCHPAD, KEYBOARD, ACCESSIBILITY};
            }

            static {
                InputMethod[] inputMethodArr$values = $values();
                $VALUES = inputMethodArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(inputMethodArr$values);
            }

            private InputMethod(String str, int i, int i2) {
                this.method = i2;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static InputMethod valueOf(String str) {
                return (InputMethod) Enum.valueOf(InputMethod.class, str);
            }

            public static InputMethod[] values() {
                return (InputMethod[]) $VALUES.clone();
            }

            public final int getMethod() {
                return this.method;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class MinimizeReason {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ MinimizeReason[] $VALUES;
            private final int reason;
            public static final MinimizeReason TASK_LIMIT = new MinimizeReason("TASK_LIMIT", 0, 1);
            public static final MinimizeReason MINIMIZE_BUTTON = new MinimizeReason("MINIMIZE_BUTTON", 1, 2);
            public static final MinimizeReason KEY_GESTURE = new MinimizeReason("KEY_GESTURE", 2, 3);
            public static final MinimizeReason MULTI_ACTIVITY_PIP = new MinimizeReason("MULTI_ACTIVITY_PIP", 3, 4);
            public static final MinimizeReason TASKBAR_ICON_TAP = new MinimizeReason("TASKBAR_ICON_TAP", 4, 5);

            private static final /* synthetic */ MinimizeReason[] $values() {
                return new MinimizeReason[]{TASK_LIMIT, MINIMIZE_BUTTON, KEY_GESTURE, MULTI_ACTIVITY_PIP, TASKBAR_ICON_TAP};
            }

            static {
                MinimizeReason[] minimizeReasonArr$values = $values();
                $VALUES = minimizeReasonArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(minimizeReasonArr$values);
            }

            private MinimizeReason(String str, int i, int i2) {
                this.reason = i2;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static MinimizeReason valueOf(String str) {
                return (MinimizeReason) Enum.valueOf(MinimizeReason.class, str);
            }

            public static MinimizeReason[] values() {
                return (MinimizeReason[]) $VALUES.clone();
            }

            public final int getReason() {
                return this.reason;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class ResizeTrigger {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ResizeTrigger[] $VALUES;
            private final int trigger;
            public static final ResizeTrigger UNKNOWN_RESIZE_TRIGGER = new ResizeTrigger("UNKNOWN_RESIZE_TRIGGER", 0, 0);
            public static final ResizeTrigger CORNER = new ResizeTrigger("CORNER", 1, 1);
            public static final ResizeTrigger EDGE = new ResizeTrigger("EDGE", 2, 2);
            public static final ResizeTrigger TILING_DIVIDER = new ResizeTrigger("TILING_DIVIDER", 3, 3);
            public static final ResizeTrigger MAXIMIZE_BUTTON = new ResizeTrigger("MAXIMIZE_BUTTON", 4, 4);
            public static final ResizeTrigger DOUBLE_TAP_APP_HEADER = new ResizeTrigger("DOUBLE_TAP_APP_HEADER", 5, 5);
            public static final ResizeTrigger DRAG_LEFT = new ResizeTrigger("DRAG_LEFT", 6, 6);
            public static final ResizeTrigger DRAG_RIGHT = new ResizeTrigger("DRAG_RIGHT", 7, 7);
            public static final ResizeTrigger SNAP_LEFT_MENU = new ResizeTrigger("SNAP_LEFT_MENU", 8, 8);
            public static final ResizeTrigger SNAP_RIGHT_MENU = new ResizeTrigger("SNAP_RIGHT_MENU", 9, 9);
            public static final ResizeTrigger MAXIMIZE_MENU = new ResizeTrigger("MAXIMIZE_MENU", 10, 10);
            public static final ResizeTrigger DRAG_TO_TOP_RESIZE_TRIGGER = new ResizeTrigger("DRAG_TO_TOP_RESIZE_TRIGGER", 11, 11);

            private static final /* synthetic */ ResizeTrigger[] $values() {
                return new ResizeTrigger[]{UNKNOWN_RESIZE_TRIGGER, CORNER, EDGE, TILING_DIVIDER, MAXIMIZE_BUTTON, DOUBLE_TAP_APP_HEADER, DRAG_LEFT, DRAG_RIGHT, SNAP_LEFT_MENU, SNAP_RIGHT_MENU, MAXIMIZE_MENU, DRAG_TO_TOP_RESIZE_TRIGGER};
            }

            static {
                ResizeTrigger[] resizeTriggerArr$values = $values();
                $VALUES = resizeTriggerArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(resizeTriggerArr$values);
            }

            private ResizeTrigger(String str, int i, int i2) {
                this.trigger = i2;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static ResizeTrigger valueOf(String str) {
                return (ResizeTrigger) Enum.valueOf(ResizeTrigger.class, str);
            }

            public static ResizeTrigger[] values() {
                return (ResizeTrigger[]) $VALUES.clone();
            }

            public final int getTrigger() {
                return this.trigger;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class UnminimizeReason {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ UnminimizeReason[] $VALUES;
            private final int reason;
            public static final UnminimizeReason UNKNOWN = new UnminimizeReason("UNKNOWN", 0, 1);
            public static final UnminimizeReason TASKBAR_TAP = new UnminimizeReason("TASKBAR_TAP", 1, 2);
            public static final UnminimizeReason ALT_TAB = new UnminimizeReason("ALT_TAB", 2, 3);
            public static final UnminimizeReason TASK_LAUNCH = new UnminimizeReason("TASK_LAUNCH", 3, 4);
            public static final UnminimizeReason APP_HANDLE_MENU_BUTTON = new UnminimizeReason("APP_HANDLE_MENU_BUTTON", 4, 5);
            public static final UnminimizeReason TASKBAR_MANAGE_WINDOW = new UnminimizeReason("TASKBAR_MANAGE_WINDOW", 5, 6);

            private static final /* synthetic */ UnminimizeReason[] $values() {
                return new UnminimizeReason[]{UNKNOWN, TASKBAR_TAP, ALT_TAB, TASK_LAUNCH, APP_HANDLE_MENU_BUTTON, TASKBAR_MANAGE_WINDOW};
            }

            static {
                UnminimizeReason[] unminimizeReasonArr$values = $values();
                $VALUES = unminimizeReasonArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(unminimizeReasonArr$values);
            }

            private UnminimizeReason(String str, int i, int i2) {
                this.reason = i2;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static UnminimizeReason valueOf(String str) {
                return (UnminimizeReason) Enum.valueOf(UnminimizeReason.class, str);
            }

            public static UnminimizeReason[] values() {
                return (UnminimizeReason[]) $VALUES.clone();
            }

            public final int getReason() {
                return this.reason;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DesktopModeTransitionSource.values().length];
                try {
                    iArr[DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DesktopModeTransitionSource.OVERVIEW_TASK_MENU.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DesktopModeTransitionSource.KEYBOARD_SHORTCUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DesktopModeTransitionSource.RECENTS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DesktopModeTransitionSource.TASK_DRAG.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DesktopModeTransitionSource.ADB_COMMAND.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DesktopModeTransitionSource.TASKBAR.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getNO_SESSION_ID$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getUNSET_FOCUS_REASON$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getUNSET_MINIMIZE_REASON$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getUNSET_UNMINIMIZE_REASON$annotations() {
        }

        public final EnterReason getEnterReason(DesktopModeTransitionSource desktopModeTransitionSource) {
            switch (WhenMappings.$EnumSwitchMapping$0[desktopModeTransitionSource.ordinal()]) {
                case 1:
                    return EnterReason.APP_HANDLE_MENU_BUTTON;
                case 2:
                    return EnterReason.OVERVIEW_TASK_MENU;
                case 3:
                    return EnterReason.KEYBOARD_SHORTCUT_ENTER;
                case 4:
                    return EnterReason.RECENTS;
                case 5:
                    return EnterReason.APP_HANDLE_DRAG;
                case 6:
                    return EnterReason.ADB_COMMAND;
                case 7:
                    return EnterReason.TASKBAR_ICON;
                default:
                    return EnterReason.UNKNOWN_ENTER;
            }
        }

        public final ExitReason getExitReason(DesktopModeTransitionSource desktopModeTransitionSource) {
            return WhenMappings.$EnumSwitchMapping$0[desktopModeTransitionSource.ordinal()] == 4 ? ExitReason.RECENTS_DISMISS : ExitReason.UNKNOWN_EXIT;
        }

        public final InputMethod getInputMethodFromMotionEvent(MotionEvent motionEvent) {
            if (motionEvent == null) {
                return InputMethod.UNKNOWN_INPUT_METHOD;
            }
            int toolType = motionEvent.getToolType(motionEvent.findPointerIndex(motionEvent.getPointerId(0)));
            return toolType == 2 ? InputMethod.STYLUS : toolType == 3 ? InputMethod.MOUSE : (toolType == 1 && motionEvent.getSource() == 8194) ? InputMethod.TOUCHPAD : (toolType == 1 && motionEvent.getSource() == 4098) ? InputMethod.TOUCH : InputMethod.UNKNOWN_INPUT_METHOD;
        }

        public final InputMethod getInputMethodType(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? InputMethod.UNKNOWN_INPUT_METHOD : InputMethod.TOUCHPAD : InputMethod.MOUSE : InputMethod.STYLUS : InputMethod.TOUCH;
        }

        private Companion() {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class TaskSizeUpdate {
            private final Integer displayArea;
            private final InputMethod inputMethod;
            private final int instanceId;
            private final ResizeTrigger resizeTrigger;
            private final int taskHeight;
            private final int taskWidth;
            private final int uid;

            public TaskSizeUpdate(ResizeTrigger resizeTrigger, InputMethod inputMethod, int i, int i2, int i3, int i4, Integer num) {
                this.resizeTrigger = resizeTrigger;
                this.inputMethod = inputMethod;
                this.instanceId = i;
                this.uid = i2;
                this.taskHeight = i3;
                this.taskWidth = i4;
                this.displayArea = num;
            }

            public static /* synthetic */ TaskSizeUpdate copy$default(TaskSizeUpdate taskSizeUpdate, ResizeTrigger resizeTrigger, InputMethod inputMethod, int i, int i2, int i3, int i4, Integer num, int i5, Object obj) {
                if ((i5 & 1) != 0) {
                    resizeTrigger = taskSizeUpdate.resizeTrigger;
                }
                if ((i5 & 2) != 0) {
                    inputMethod = taskSizeUpdate.inputMethod;
                }
                if ((i5 & 4) != 0) {
                    i = taskSizeUpdate.instanceId;
                }
                if ((i5 & 8) != 0) {
                    i2 = taskSizeUpdate.uid;
                }
                if ((i5 & 16) != 0) {
                    i3 = taskSizeUpdate.taskHeight;
                }
                if ((i5 & 32) != 0) {
                    i4 = taskSizeUpdate.taskWidth;
                }
                if ((i5 & 64) != 0) {
                    num = taskSizeUpdate.displayArea;
                }
                int i6 = i4;
                Integer num2 = num;
                int i7 = i3;
                int i8 = i;
                return taskSizeUpdate.copy(resizeTrigger, inputMethod, i8, i2, i7, i6, num2);
            }

            public final ResizeTrigger component1() {
                return this.resizeTrigger;
            }

            public final InputMethod component2() {
                return this.inputMethod;
            }

            public final int component3() {
                return this.instanceId;
            }

            public final int component4() {
                return this.uid;
            }

            public final int component5() {
                return this.taskHeight;
            }

            public final int component6() {
                return this.taskWidth;
            }

            public final Integer component7() {
                return this.displayArea;
            }

            public final TaskSizeUpdate copy(ResizeTrigger resizeTrigger, InputMethod inputMethod, int i, int i2, int i3, int i4, Integer num) {
                return new TaskSizeUpdate(resizeTrigger, inputMethod, i, i2, i3, i4, num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TaskSizeUpdate)) {
                    return false;
                }
                TaskSizeUpdate taskSizeUpdate = (TaskSizeUpdate) obj;
                return this.resizeTrigger == taskSizeUpdate.resizeTrigger && this.inputMethod == taskSizeUpdate.inputMethod && this.instanceId == taskSizeUpdate.instanceId && this.uid == taskSizeUpdate.uid && this.taskHeight == taskSizeUpdate.taskHeight && this.taskWidth == taskSizeUpdate.taskWidth && Intrinsics.areEqual(this.displayArea, taskSizeUpdate.displayArea);
            }

            public final Integer getDisplayArea() {
                return this.displayArea;
            }

            public final InputMethod getInputMethod() {
                return this.inputMethod;
            }

            public final int getInstanceId() {
                return this.instanceId;
            }

            public final ResizeTrigger getResizeTrigger() {
                return this.resizeTrigger;
            }

            public final int getTaskHeight() {
                return this.taskHeight;
            }

            public final int getTaskWidth() {
                return this.taskWidth;
            }

            public final int getUid() {
                return this.uid;
            }

            public int hashCode() {
                ResizeTrigger resizeTrigger = this.resizeTrigger;
                int iHashCode = (resizeTrigger == null ? 0 : resizeTrigger.hashCode()) * 31;
                InputMethod inputMethod = this.inputMethod;
                int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.taskWidth, MonoSpline$$ExternalSyntheticOutline0.m(this.taskHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.uid, MonoSpline$$ExternalSyntheticOutline0.m(this.instanceId, (iHashCode + (inputMethod == null ? 0 : inputMethod.hashCode())) * 31, 31), 31), 31), 31);
                Integer num = this.displayArea;
                return iM + (num != null ? num.hashCode() : 0);
            }

            public String toString() {
                ResizeTrigger resizeTrigger = this.resizeTrigger;
                InputMethod inputMethod = this.inputMethod;
                int i = this.instanceId;
                int i2 = this.uid;
                int i3 = this.taskHeight;
                int i4 = this.taskWidth;
                Integer num = this.displayArea;
                StringBuilder sb = new StringBuilder("TaskSizeUpdate(resizeTrigger=");
                sb.append(resizeTrigger);
                sb.append(", inputMethod=");
                sb.append(inputMethod);
                sb.append(", instanceId=");
                RectList$$ExternalSyntheticOutline0.m(i, i2, ", uid=", ", taskHeight=", sb);
                RectList$$ExternalSyntheticOutline0.m(i3, i4, ", taskWidth=", ", displayArea=", sb);
                sb.append(num);
                sb.append(")");
                return sb.toString();
            }

            public /* synthetic */ TaskSizeUpdate(ResizeTrigger resizeTrigger, InputMethod inputMethod, int i, int i2, int i3, int i4, Integer num, int i5, DefaultConstructorMarker defaultConstructorMarker) {
                this((i5 & 1) != 0 ? null : resizeTrigger, (i5 & 2) != 0 ? null : inputMethod, i, i2, i3, i4, num);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class TaskUpdate {
            private final FocusReason focusReason;
            private final int instanceId;
            private final MinimizeReason minimizeReason;
            private final int taskHeight;
            private final int taskWidth;
            private final int taskX;
            private final int taskY;
            private final int uid;
            private final UnminimizeReason unminimizeReason;
            private final int visibleTaskCount;

            public TaskUpdate(int i, int i2, int i3, int i4, int i5, int i6, MinimizeReason minimizeReason, UnminimizeReason unminimizeReason, int i7, FocusReason focusReason) {
                this.instanceId = i;
                this.uid = i2;
                this.taskHeight = i3;
                this.taskWidth = i4;
                this.taskX = i5;
                this.taskY = i6;
                this.minimizeReason = minimizeReason;
                this.unminimizeReason = unminimizeReason;
                this.visibleTaskCount = i7;
                this.focusReason = focusReason;
            }

            public static /* synthetic */ TaskUpdate copy$default(TaskUpdate taskUpdate, int i, int i2, int i3, int i4, int i5, int i6, MinimizeReason minimizeReason, UnminimizeReason unminimizeReason, int i7, FocusReason focusReason, int i8, Object obj) {
                if ((i8 & 1) != 0) {
                    i = taskUpdate.instanceId;
                }
                if ((i8 & 2) != 0) {
                    i2 = taskUpdate.uid;
                }
                if ((i8 & 4) != 0) {
                    i3 = taskUpdate.taskHeight;
                }
                if ((i8 & 8) != 0) {
                    i4 = taskUpdate.taskWidth;
                }
                if ((i8 & 16) != 0) {
                    i5 = taskUpdate.taskX;
                }
                if ((i8 & 32) != 0) {
                    i6 = taskUpdate.taskY;
                }
                if ((i8 & 64) != 0) {
                    minimizeReason = taskUpdate.minimizeReason;
                }
                if ((i8 & 128) != 0) {
                    unminimizeReason = taskUpdate.unminimizeReason;
                }
                if ((i8 & 256) != 0) {
                    i7 = taskUpdate.visibleTaskCount;
                }
                if ((i8 & 512) != 0) {
                    focusReason = taskUpdate.focusReason;
                }
                int i9 = i7;
                FocusReason focusReason2 = focusReason;
                MinimizeReason minimizeReason2 = minimizeReason;
                UnminimizeReason unminimizeReason2 = unminimizeReason;
                int i10 = i5;
                int i11 = i6;
                return taskUpdate.copy(i, i2, i3, i4, i10, i11, minimizeReason2, unminimizeReason2, i9, focusReason2);
            }

            public final int component1() {
                return this.instanceId;
            }

            public final FocusReason component10() {
                return this.focusReason;
            }

            public final int component2() {
                return this.uid;
            }

            public final int component3() {
                return this.taskHeight;
            }

            public final int component4() {
                return this.taskWidth;
            }

            public final int component5() {
                return this.taskX;
            }

            public final int component6() {
                return this.taskY;
            }

            public final MinimizeReason component7() {
                return this.minimizeReason;
            }

            public final UnminimizeReason component8() {
                return this.unminimizeReason;
            }

            public final int component9() {
                return this.visibleTaskCount;
            }

            public final TaskUpdate copy(int i, int i2, int i3, int i4, int i5, int i6, MinimizeReason minimizeReason, UnminimizeReason unminimizeReason, int i7, FocusReason focusReason) {
                return new TaskUpdate(i, i2, i3, i4, i5, i6, minimizeReason, unminimizeReason, i7, focusReason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TaskUpdate)) {
                    return false;
                }
                TaskUpdate taskUpdate = (TaskUpdate) obj;
                return this.instanceId == taskUpdate.instanceId && this.uid == taskUpdate.uid && this.taskHeight == taskUpdate.taskHeight && this.taskWidth == taskUpdate.taskWidth && this.taskX == taskUpdate.taskX && this.taskY == taskUpdate.taskY && this.minimizeReason == taskUpdate.minimizeReason && this.unminimizeReason == taskUpdate.unminimizeReason && this.visibleTaskCount == taskUpdate.visibleTaskCount && this.focusReason == taskUpdate.focusReason;
            }

            public final FocusReason getFocusReason() {
                return this.focusReason;
            }

            public final int getInstanceId() {
                return this.instanceId;
            }

            public final MinimizeReason getMinimizeReason() {
                return this.minimizeReason;
            }

            public final int getTaskHeight() {
                return this.taskHeight;
            }

            public final int getTaskWidth() {
                return this.taskWidth;
            }

            public final int getTaskX() {
                return this.taskX;
            }

            public final int getTaskY() {
                return this.taskY;
            }

            public final int getUid() {
                return this.uid;
            }

            public final UnminimizeReason getUnminimizeReason() {
                return this.unminimizeReason;
            }

            public final int getVisibleTaskCount() {
                return this.visibleTaskCount;
            }

            public int hashCode() {
                int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.taskY, MonoSpline$$ExternalSyntheticOutline0.m(this.taskX, MonoSpline$$ExternalSyntheticOutline0.m(this.taskWidth, MonoSpline$$ExternalSyntheticOutline0.m(this.taskHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.uid, Integer.hashCode(this.instanceId) * 31, 31), 31), 31), 31), 31);
                MinimizeReason minimizeReason = this.minimizeReason;
                int iHashCode = (iM + (minimizeReason == null ? 0 : minimizeReason.hashCode())) * 31;
                UnminimizeReason unminimizeReason = this.unminimizeReason;
                int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.visibleTaskCount, (iHashCode + (unminimizeReason == null ? 0 : unminimizeReason.hashCode())) * 31, 31);
                FocusReason focusReason = this.focusReason;
                return iM2 + (focusReason != null ? focusReason.hashCode() : 0);
            }

            public String toString() {
                int i = this.instanceId;
                int i2 = this.uid;
                int i3 = this.taskHeight;
                int i4 = this.taskWidth;
                int i5 = this.taskX;
                int i6 = this.taskY;
                MinimizeReason minimizeReason = this.minimizeReason;
                UnminimizeReason unminimizeReason = this.unminimizeReason;
                int i7 = this.visibleTaskCount;
                FocusReason focusReason = this.focusReason;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("TaskUpdate(instanceId=", i, i2, ", uid=", ", taskHeight=");
                RectList$$ExternalSyntheticOutline0.m(i3, i4, ", taskWidth=", ", taskX=", sbM);
                RectList$$ExternalSyntheticOutline0.m(i5, i6, ", taskY=", ", minimizeReason=", sbM);
                sbM.append(minimizeReason);
                sbM.append(", unminimizeReason=");
                sbM.append(unminimizeReason);
                sbM.append(", visibleTaskCount=");
                sbM.append(i7);
                sbM.append(", focusReason=");
                sbM.append(focusReason);
                sbM.append(")");
                return sbM.toString();
            }

            public /* synthetic */ TaskUpdate(int i, int i2, int i3, int i4, int i5, int i6, MinimizeReason minimizeReason, UnminimizeReason unminimizeReason, int i7, FocusReason focusReason, int i8, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, i2, i3, i4, i5, i6, (i8 & 64) != 0 ? null : minimizeReason, (i8 & 128) != 0 ? null : unminimizeReason, i7, (i8 & 512) != 0 ? null : focusReason);
            }
        }
    }

    @Deprecated
    public final void logSessionEnter(Companion.EnterReason enterReason) {
        int iGenerateSessionId = generateSessionId();
        int andSet = this.currentSessionId.getAndSet(iGenerateSessionId);
        if (andSet != 0) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Existing desktop mode session id: %d found on desktop mode enter", new Object[]{Integer.valueOf(andSet)});
        }
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session enter, session: %d reason: %s", new Object[]{Integer.valueOf(iGenerateSessionId), enterReason.name()});
        FrameworkStatsLog.write(DESKTOP_MODE_ATOM_ID, 1, enterReason.getReason(), 0, iGenerateSessionId);
        EventLog.writeEvent(EventLogTags.WM_SHELL_ENTER_DESKTOP_MODE, Integer.valueOf(enterReason.getReason()), Integer.valueOf(iGenerateSessionId));
    }
}
