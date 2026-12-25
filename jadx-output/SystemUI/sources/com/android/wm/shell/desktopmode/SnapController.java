package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SnapController implements SnapEventHandler {
    private static final String TAG = "SnapController";
    private SnapEventHandler snapEventHandler;
    public static final Companion Companion = new Companion(null);
    private static final Rect UNUSED_RECT = new Rect();

    private final <T> T delegateIfRunning(Function0 function0) {
        if (this.snapEventHandler != null) {
            return (T) function0.invoke();
        }
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "SnapController: SnapController is not running! SnapEventHandler missing!", new Object[0]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect getDividerBounds$lambda$13(SnapController snapController, int i) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        return snapEventHandler.getDividerBounds(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect getLeftSnapBoundsIfTiled$lambda$6(SnapController snapController, int i) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        return snapEventHandler.getLeftSnapBoundsIfTiled(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect getRightSnapBoundsIfTiled$lambda$7(SnapController snapController, int i) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        return snapEventHandler.getRightSnapBoundsIfTiled(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean moveTaskToFrontIfTiled$lambda$5(SnapController snapController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        return snapEventHandler.moveTaskToFrontIfTiled(runningTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit notifyTilingOfExplodedViewReorder$lambda$12(SnapController snapController, int i, int i2) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.notifyTilingOfExplodedViewReorder(i, i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeskActivated$lambda$10(SnapController snapController, int i, int i2) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onDeskActivated(i, i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeskDeactivated$lambda$8(SnapController snapController, int i) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onDeskDeactivated(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeskRemoved$lambda$11(SnapController snapController, int i) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onDeskRemoved(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeskSwitchAnimationEnded$lambda$17(SnapController snapController, int i, int i2) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onDeskSwitchAnimationEnded(i, i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeskSwitchAnimationStarting$lambda$16(SnapController snapController, int i, int i2, int i3) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onDeskSwitchAnimationStarting(i, i2, i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDisplayDisconnected$lambda$9(SnapController snapController, int i) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onDisplayDisconnected(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDisplayLayoutChange$lambda$14(SnapController snapController, int i, Configuration configuration, Rect rect, double d) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onDisplayLayoutChange(i, configuration, rect, d);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRecentsAnimationEndedToSameDesk$lambda$4(SnapController snapController) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onRecentsAnimationEndedToSameDesk();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTaskLaunchStarted$lambda$15(SnapController snapController) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onTaskLaunchStarted();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUserChange$lambda$3(SnapController snapController, int i) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.onUserChange(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeTaskIfTiled$lambda$2(SnapController snapController, int i, int i2) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        snapEventHandler.removeTaskIfTiled(i, i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean snapPersistedTaskToHalfScreen$lambda$1(SnapController snapController, ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, DesktopTasksController.SnapPosition snapPosition) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        return snapEventHandler.snapPersistedTaskToHalfScreen(runningTaskInfo, rect, snapPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean snapToHalfScreen$lambda$0(SnapController snapController, ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, DesktopTasksController.SnapPosition snapPosition) {
        SnapEventHandler snapEventHandler = snapController.snapEventHandler;
        if (snapEventHandler == null) {
            snapEventHandler = null;
        }
        return snapEventHandler.snapToHalfScreen(runningTaskInfo, rect, snapPosition);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public Rect getDividerBounds(int i) {
        SnapController$$ExternalSyntheticLambda0 snapController$$ExternalSyntheticLambda0 = new SnapController$$ExternalSyntheticLambda0(5);
        snapController$$ExternalSyntheticLambda0.f$0 = this;
        snapController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        Rect rect = (Rect) delegateIfRunning(snapController$$ExternalSyntheticLambda0);
        return rect == null ? UNUSED_RECT : rect;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public Rect getLeftSnapBoundsIfTiled(int i) {
        SnapController$$ExternalSyntheticLambda0 snapController$$ExternalSyntheticLambda0 = new SnapController$$ExternalSyntheticLambda0(3);
        snapController$$ExternalSyntheticLambda0.f$0 = this;
        snapController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        Rect rect = (Rect) delegateIfRunning(snapController$$ExternalSyntheticLambda0);
        return rect == null ? UNUSED_RECT : rect;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public Rect getRightSnapBoundsIfTiled(int i) {
        SnapController$$ExternalSyntheticLambda0 snapController$$ExternalSyntheticLambda0 = new SnapController$$ExternalSyntheticLambda0(2);
        snapController$$ExternalSyntheticLambda0.f$0 = this;
        snapController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        Rect rect = (Rect) delegateIfRunning(snapController$$ExternalSyntheticLambda0);
        return rect == null ? UNUSED_RECT : rect;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public boolean moveTaskToFrontIfTiled(ActivityManager.RunningTaskInfo runningTaskInfo) {
        SnapController$$ExternalSyntheticLambda7 snapController$$ExternalSyntheticLambda7 = new SnapController$$ExternalSyntheticLambda7();
        snapController$$ExternalSyntheticLambda7.f$0 = this;
        snapController$$ExternalSyntheticLambda7.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        Boolean bool = (Boolean) delegateIfRunning(snapController$$ExternalSyntheticLambda7);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void notifyTilingOfExplodedViewReorder(int i, int i2) {
        SnapController$$ExternalSyntheticLambda2 snapController$$ExternalSyntheticLambda2 = new SnapController$$ExternalSyntheticLambda2(3);
        snapController$$ExternalSyntheticLambda2.f$0 = this;
        snapController$$ExternalSyntheticLambda2.f$1 = i;
        snapController$$ExternalSyntheticLambda2.f$2 = i2;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskActivated(int i, int i2) {
        SnapController$$ExternalSyntheticLambda2 snapController$$ExternalSyntheticLambda2 = new SnapController$$ExternalSyntheticLambda2(1);
        snapController$$ExternalSyntheticLambda2.f$0 = this;
        snapController$$ExternalSyntheticLambda2.f$1 = i;
        snapController$$ExternalSyntheticLambda2.f$2 = i2;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskDeactivated(int i) {
        SnapController$$ExternalSyntheticLambda0 snapController$$ExternalSyntheticLambda0 = new SnapController$$ExternalSyntheticLambda0(4);
        snapController$$ExternalSyntheticLambda0.f$0 = this;
        snapController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskRemoved(int i) {
        SnapController$$ExternalSyntheticLambda0 snapController$$ExternalSyntheticLambda0 = new SnapController$$ExternalSyntheticLambda0(6);
        snapController$$ExternalSyntheticLambda0.f$0 = this;
        snapController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskSwitchAnimationEnded(int i, int i2) {
        SnapController$$ExternalSyntheticLambda2 snapController$$ExternalSyntheticLambda2 = new SnapController$$ExternalSyntheticLambda2(2);
        snapController$$ExternalSyntheticLambda2.f$0 = this;
        snapController$$ExternalSyntheticLambda2.f$1 = i;
        snapController$$ExternalSyntheticLambda2.f$2 = i2;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskSwitchAnimationStarting(int i, int i2, int i3) {
        SnapController$$ExternalSyntheticLambda13 snapController$$ExternalSyntheticLambda13 = new SnapController$$ExternalSyntheticLambda13();
        snapController$$ExternalSyntheticLambda13.f$0 = this;
        snapController$$ExternalSyntheticLambda13.f$1 = i;
        snapController$$ExternalSyntheticLambda13.f$2 = i2;
        snapController$$ExternalSyntheticLambda13.f$3 = i3;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda13);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDisplayDisconnected(int i) {
        SnapController$$ExternalSyntheticLambda0 snapController$$ExternalSyntheticLambda0 = new SnapController$$ExternalSyntheticLambda0(1);
        snapController$$ExternalSyntheticLambda0.f$0 = this;
        snapController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDisplayLayoutChange(int i, Configuration configuration, Rect rect, double d) {
        SnapController$$ExternalSyntheticLambda5 snapController$$ExternalSyntheticLambda5 = new SnapController$$ExternalSyntheticLambda5();
        snapController$$ExternalSyntheticLambda5.f$0 = this;
        snapController$$ExternalSyntheticLambda5.f$1 = i;
        snapController$$ExternalSyntheticLambda5.f$2 = configuration;
        snapController$$ExternalSyntheticLambda5.f$3 = rect;
        snapController$$ExternalSyntheticLambda5.f$4 = d;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda5);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onRecentsAnimationEndedToSameDesk() {
        SnapController$$ExternalSyntheticLambda14 snapController$$ExternalSyntheticLambda14 = new SnapController$$ExternalSyntheticLambda14(0);
        snapController$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda14);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onTaskLaunchStarted() {
        SnapController$$ExternalSyntheticLambda14 snapController$$ExternalSyntheticLambda14 = new SnapController$$ExternalSyntheticLambda14(1);
        snapController$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda14);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onUserChange(int i) {
        SnapController$$ExternalSyntheticLambda0 snapController$$ExternalSyntheticLambda0 = new SnapController$$ExternalSyntheticLambda0(0);
        snapController$$ExternalSyntheticLambda0.f$0 = this;
        snapController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void removeTaskIfTiled(int i, int i2) {
        SnapController$$ExternalSyntheticLambda2 snapController$$ExternalSyntheticLambda2 = new SnapController$$ExternalSyntheticLambda2(0);
        snapController$$ExternalSyntheticLambda2.f$0 = this;
        snapController$$ExternalSyntheticLambda2.f$1 = i;
        snapController$$ExternalSyntheticLambda2.f$2 = i2;
        VarHandle.storeStoreFence();
        delegateIfRunning(snapController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public boolean snapPersistedTaskToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, DesktopTasksController.SnapPosition snapPosition) {
        SnapController$$ExternalSyntheticLambda9 snapController$$ExternalSyntheticLambda9 = new SnapController$$ExternalSyntheticLambda9(0);
        snapController$$ExternalSyntheticLambda9.f$0 = this;
        snapController$$ExternalSyntheticLambda9.f$1 = runningTaskInfo;
        snapController$$ExternalSyntheticLambda9.f$2 = rect;
        snapController$$ExternalSyntheticLambda9.f$3 = snapPosition;
        VarHandle.storeStoreFence();
        Boolean bool = (Boolean) delegateIfRunning(snapController$$ExternalSyntheticLambda9);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public boolean snapToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, DesktopTasksController.SnapPosition snapPosition) {
        SnapController$$ExternalSyntheticLambda9 snapController$$ExternalSyntheticLambda9 = new SnapController$$ExternalSyntheticLambda9(1);
        snapController$$ExternalSyntheticLambda9.f$0 = this;
        snapController$$ExternalSyntheticLambda9.f$1 = runningTaskInfo;
        snapController$$ExternalSyntheticLambda9.f$2 = rect;
        snapController$$ExternalSyntheticLambda9.f$3 = snapPosition;
        VarHandle.storeStoreFence();
        Boolean bool = (Boolean) delegateIfRunning(snapController$$ExternalSyntheticLambda9);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void start(SnapEventHandler snapEventHandler) {
        this.snapEventHandler = snapEventHandler;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getUNUSED_RECT$annotations() {
        }

        private Companion() {
        }
    }
}
