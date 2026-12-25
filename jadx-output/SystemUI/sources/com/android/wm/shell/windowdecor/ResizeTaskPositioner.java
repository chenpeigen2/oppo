package com.android.wm.shell.windowdecor;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.oplus.onehanded.OneHandedConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ResizeTaskPositioner implements TaskPositioner, Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    private static final long LONG_CUJ_TIMEOUT_MS = 10000;
    private static final String TAG = "ResizeTaskPositioner";
    private final DesktopTasksController desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private DragSession dragSession;
    private final Handler handler;
    private final InteractionJankMonitor interactionJankMonitor;
    private final List<DragPositioningCallbackUtility.DragEventListener> resizeEventListeners = new ArrayList();
    private final TaskMover taskMover;
    private final TaskResizer taskResizer;
    private final Transitions transitions;
    private final WindowDecorationWrapper windowDecoration;

    public ResizeTaskPositioner(WindowDecorationWrapper windowDecorationWrapper, DisplayController displayController, TaskMover taskMover, TaskResizer taskResizer, Transitions transitions, Handler handler, DesktopTasksController desktopTasksController, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor) {
        this.windowDecoration = windowDecorationWrapper;
        this.displayController = displayController;
        this.taskMover = taskMover;
        this.taskResizer = taskResizer;
        this.transitions = transitions;
        this.handler = handler;
        this.desktopTasksController = desktopTasksController;
        this.desktopUserRepositories = desktopUserRepositories;
        this.interactionJankMonitor = interactionJankMonitor;
    }

    private final InteractionJankMonitor.Configuration.Builder createLongTimeoutJankConfigBuilder(int i) {
        return InteractionJankMonitor.Configuration.Builder.withSurface(i, this.windowDecoration.getDecorWindowContext(), this.windowDecoration.getTaskSurface(), this.handler).setTimeout(LONG_CUJ_TIMEOUT_MS);
    }

    private final boolean isResizing() {
        DragSession dragSession = this.dragSession;
        if (dragSession != null) {
            return ((dragSession.getCtrlType() & 4) == 0 && (dragSession.getCtrlType() & 8) == 0 && (dragSession.getCtrlType() & 1) == 0 && (dragSession.getCtrlType() & 2) == 0) ? false : true;
        }
        return false;
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.resizeEventListeners.add(dragEventListener);
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void close() {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public boolean isResizingOrAnimating() {
        DragSession dragSession = this.dragSession;
        if (dragSession != null) {
            return dragSession.isResizingOrAnimatingResize();
        }
        return false;
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningEnd(int i, float f, float f2) {
        WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningEnd: taskId=%d, displayId=%d, x=%f, y=%f", Integer.valueOf(this.windowDecoration.getTaskInfo().taskId), Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
        DragSession dragSession = this.dragSession;
        if (dragSession == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("DragSession must not be null when ending a drag.");
            return null;
        }
        if (isResizing()) {
            WindowContainerTransaction windowContainerTransactionOnResizeEnd = this.taskResizer.onResizeEnd(dragSession, f, f2);
            if (windowContainerTransactionOnResizeEnd != null) {
                IBinder iBinderStartTransition = this.transitions.startTransition(6, windowContainerTransactionOnResizeEnd, this);
                DesktopTasksController desktopTasksController = this.desktopTasksController;
                iBinderStartTransition.getClass();
                desktopTasksController.onDragResizeTransitionStarted(iBinderStartTransition);
                dragSession.setDragResizeEndTransition(iBinderStartTransition);
            } else {
                WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningEnd: no transition started, clearing session", new Object[0]);
                this.dragSession = null;
            }
        } else {
            this.taskMover.onMoveEnd(dragSession, i, f, f2);
            this.dragSession = null;
        }
        return new Rect(dragSession.getRepositionTaskBounds());
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningMove(int i, float f, float f2) {
        if (!Intrinsics.areEqual(Looper.myLooper(), this.handler.getLooper())) {
            Path$$ExternalSyntheticBUOutline0.m$1("This method must run on the shell main thread.");
            return null;
        }
        WdLog.motionEventLogD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningMove: displayId=%d, x=%f, y=%f", Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
        DragSession dragSession = this.dragSession;
        if (dragSession == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("DragSession must not be null during a move.");
            return null;
        }
        if (isResizing()) {
            this.taskResizer.onResizeUpdate(dragSession, f, f2);
        } else {
            WindowContainerTransaction windowContainerTransactionOnMoveUpdate = this.taskMover.onMoveUpdate(dragSession, i, f, f2);
            if (windowContainerTransactionOnMoveUpdate != null) {
                dragSession.setPendingBoundsRestoreTransition(this.transitions.startTransition(6, windowContainerTransactionOnMoveUpdate, this));
            }
        }
        if (!dragSession.getHasFirstMoveEventConsumed()) {
            this.desktopTasksController.getDesktopScrimController().updateDesktopScrimOnResize(i, this.windowDecoration.getTaskInfo().taskId, new Rect(dragSession.getRepositionTaskBounds()));
            dragSession.setHasFirstMoveEventConsumed(true);
            if (!isResizing()) {
                this.interactionJankMonitor.begin(createLongTimeoutJankConfigBuilder(OneHandedConstant.ARROW_BITMAP_WIDTH));
            }
        }
        return new Rect(dragSession.getRepositionTaskBounds());
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningStart(int i, int i2, float f, float f2, int i3) {
        Rect rect = new Rect(this.windowDecoration.getTaskInfo().configuration.windowConfiguration.getBounds());
        WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningStart: taskId=%d, ctrlType=%d, displayId=%d, x=%f, y=%f, taskBounds=%s", Integer.valueOf(this.windowDecoration.getTaskInfo().taskId), Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Float.valueOf(f2), rect);
        int displayRotation = this.windowDecoration.getTaskInfo().configuration.windowConfiguration.getDisplayRotation();
        DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger = (i == 1 || i == 2 || i == 4 || i == 8) ? DesktopModeEventLogger.Companion.ResizeTrigger.EDGE : DesktopModeEventLogger.Companion.ResizeTrigger.CORNER;
        DragSession dragSession = new DragSession(this.windowDecoration, i, new Rect(rect), new PointF(f, f2), new Rect(rect), null, displayRotation, false, false, null, false, null, false, null, resizeTrigger, DesktopModeEventLogger.Companion.getInputMethodType(i3), this.resizeEventListeners, 15264, null);
        this.dragSession = dragSession;
        if (DesktopExperienceFlags.ENABLE_BOUNDS_RESTORING_ON_DRAG_EXIT.isTrue()) {
            DesktopRepository profile = this.desktopUserRepositories.getProfile(this.windowDecoration.getTaskInfo().userId);
            dragSession.setDesktopRepository(profile);
            dragSession.setShouldRestoreBoundsOnMove(profile.hasBoundsBeforeSnapOrMaximize(this.windowDecoration.getTaskInfo()));
            WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningStart: shouldRestoreBoundsOnMove=%b", Boolean.valueOf(dragSession.getShouldRestoreBoundsOnMove()));
        }
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.windowDecoration.getTaskInfo().displayId);
        if (displayLayout != null) {
            displayLayout.getStableBounds(dragSession.getStableBounds());
        }
        if (isResizing()) {
            this.taskResizer.onResizeStart(dragSession);
            this.interactionJankMonitor.begin(createLongTimeoutJankConfigBuilder(106));
        }
        return new Rect(dragSession.getRepositionTaskBounds());
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        DragSession dragSession = this.dragSession;
        if (dragSession == null || !Intrinsics.areEqual(dragSession.getDragResizeEndTransition(), iBinder)) {
            return;
        }
        this.taskResizer.cleanup(dragSession);
        this.dragSession = null;
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void removeDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.resizeEventListeners.remove(dragEventListener);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null) {
                SurfaceControl leash = change.getLeash();
                Rect endAbsBounds = change.getEndAbsBounds();
                Point endRelOffset = change.getEndRelOffset();
                transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
                transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            }
        }
        transaction.apply();
        DragSession dragSession = this.dragSession;
        if (dragSession != null) {
            if (Intrinsics.areEqual(dragSession.getPendingBoundsRestoreTransition(), iBinder)) {
                dragSession.setPendingBoundsRestoreTransition(null);
            } else if (Intrinsics.areEqual(dragSession.getDragResizeEndTransition(), iBinder)) {
                this.taskResizer.cleanup(dragSession);
                this.dragSession = null;
            }
        }
        transitionFinishCallback.onTransitionFinished(null);
        this.interactionJankMonitor.end(106);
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
