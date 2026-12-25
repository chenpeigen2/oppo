package com.android.wm.shell.common;

import android.annotation.SuppressLint;
import android.app.IActivityTaskManager;
import android.content.Context;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.FocusTransitionObserver;
import java.util.Optional;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SuppressLint({"MissingPermission"})
/* loaded from: classes4.dex */
public final class QuitFocusedAppKeyGestureHandler implements InputManager.KeyGestureEventHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "QuitFocusedAppKeyGestureHandler";
    private final IActivityTaskManager activityTaskManagerService;
    private final Context context;
    private final Optional<DesktopModeKeyGestureHandler> desktopModeKeyGestureHandler;
    private final DisplayController displayController;
    private final ShellExecutor executor;
    private final FocusTransitionObserver focusTransitionObserver;
    private final LockTaskChangeListener lockTaskChangeListener;

    public QuitFocusedAppKeyGestureHandler(Context context, InputManager inputManager, DisplayController displayController, LockTaskChangeListener lockTaskChangeListener, Optional<DesktopModeKeyGestureHandler> optional, IActivityTaskManager iActivityTaskManager, FocusTransitionObserver focusTransitionObserver, @ShellMainThread ShellExecutor shellExecutor) {
        this.context = context;
        this.displayController = displayController;
        this.lockTaskChangeListener = lockTaskChangeListener;
        this.desktopModeKeyGestureHandler = optional;
        this.activityTaskManagerService = iActivityTaskManager;
        this.focusTransitionObserver = focusTransitionObserver;
        this.executor = shellExecutor;
        inputManager.registerKeyGestureEventHandler(CollectionsKt__CollectionsJVMKt.listOf(80), this);
    }

    private final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final IActivityTaskManager getActivityTaskManagerService() {
        return this.activityTaskManagerService;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Optional<DesktopModeKeyGestureHandler> getDesktopModeKeyGestureHandler() {
        return this.desktopModeKeyGestureHandler;
    }

    public final DisplayController getDisplayController() {
        return this.displayController;
    }

    public final ShellExecutor getExecutor() {
        return this.executor;
    }

    public final FocusTransitionObserver getFocusTransitionObserver() {
        return this.focusTransitionObserver;
    }

    public final LockTaskChangeListener getLockTaskChangeListener() {
        return this.lockTaskChangeListener;
    }

    public void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        if (keyGestureEvent.getKeyGestureType() != 80) {
            logW("Unsupported key gesture received %s", keyGestureEvent);
            return;
        }
        if (keyGestureEvent.getAction() == 1 || keyGestureEvent.isCancelled()) {
            logV("Quit focused app gesture not complete or cancelled", new Object[0]);
            return;
        }
        DesktopModeKeyGestureHandler desktopModeKeyGestureHandlerOrElse = this.desktopModeKeyGestureHandler.orElse(null);
        if (desktopModeKeyGestureHandlerOrElse != null && desktopModeKeyGestureHandlerOrElse.quitFocusedDesktopTask()) {
            logV("Closed focused desktop task", new Object[0]);
            return;
        }
        if (this.lockTaskChangeListener.isTaskLocked()) {
            logW("Device in lock task mode: Unable to quit", new Object[0]);
            return;
        }
        try {
            int globallyFocusedTaskId = this.focusTransitionObserver.getGloballyFocusedTaskId();
            if (globallyFocusedTaskId == -1) {
                logW("The global focused task not found: Unable to quit", new Object[0]);
            } else {
                this.activityTaskManagerService.removeTask(globallyFocusedTaskId);
            }
        } catch (RemoteException e) {
            logE("Unable to quit focused task %s", e);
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
