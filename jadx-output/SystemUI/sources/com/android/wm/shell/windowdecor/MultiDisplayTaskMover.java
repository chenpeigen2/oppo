package com.android.wm.shell.windowdecor;

import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayTopology;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.MultiDisplayDragMoveBoundsCalculator;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiDisplayTaskMover implements TaskMover, DisplayController.OnDisplaysChangedListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "MultiDisplayTaskMover";
    private final DisplayController displayController;
    private final Set<Integer> displayIds = new LinkedHashSet();
    private final MultiDisplayDragMoveIndicatorController indicatorController;
    private final Function0 transactionSupplier;

    public MultiDisplayTaskMover(DisplayController displayController, Function0 function0, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController) {
        this.displayController = displayController;
        this.transactionSupplier = function0;
        this.indicatorController = multiDisplayDragMoveIndicatorController;
        displayController.addDisplayWindowListener(this);
    }

    private final Rect calculateOnMoveRestoredBounds(Rect rect, Rect rect2, float f) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f2 = iWidth;
        float fWidth = f - ((int) (((f - rect2.left) / rect2.width()) * f2));
        int i = rect2.top;
        return new Rect((int) fWidth, i, (int) (fWidth + f2), iHeight + i);
    }

    @Override // com.android.wm.shell.windowdecor.TaskMover
    public void onMoveEnd(DragSession dragSession, int i, float f, float f2) {
        WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onMoveEnd: displayId=%d, x=%f, y=%f", Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(dragSession.getWindowDecoration().getTaskInfo().displayId);
        DisplayLayout displayLayout2 = this.displayController.getDisplayLayout(i);
        if (dragSession.getWindowDecoration().getTaskInfo().displayId == i || displayLayout == null || displayLayout2 == null) {
            WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onMoveEnd: falling back to single-display move (sameDisplay=%b, startLayout=%s, currentLayout=%s)", Boolean.valueOf(dragSession.getWindowDecoration().getTaskInfo().displayId == i), displayLayout, displayLayout2);
            DragPositioningCallbackUtility.updateTaskBounds(dragSession.getRepositionTaskBounds(), dragSession.getTaskBoundsAtDragStart(), dragSession.getRepositionStartPoint(), f, f2);
        } else {
            dragSession.getRepositionTaskBounds().set(MultiDisplayDragMoveBoundsCalculator.convertGlobalDpToLocalPxForRect(MultiDisplayDragMoveBoundsCalculator.calculateGlobalDpBoundsForDrag(displayLayout, dragSession.getRepositionStartPoint(), dragSession.getTaskBoundsAtDragStart(), displayLayout2, f, f2), displayLayout2));
        }
        WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onMoveEnd: bounds=%s", dragSession.getRepositionTaskBounds());
    }

    @Override // com.android.wm.shell.windowdecor.TaskMover
    public WindowContainerTransaction onMoveUpdate(DragSession dragSession, int i, float f, float f2) {
        DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_BOUNDS_RESTORING_ON_DRAG_EXIT;
        WindowContainerTransaction bounds = null;
        if (desktopExperienceFlags.isTrue() && dragSession.getPendingBoundsRestoreTransition() != null) {
            WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onMoveUpdate: deferring move due to ongoing bounds restore transition", new Object[0]);
            return null;
        }
        if (desktopExperienceFlags.isTrue() && dragSession.getShouldRestoreBoundsOnMove()) {
            dragSession.setShouldRestoreBoundsOnMove(false);
            DesktopRepository desktopRepository = dragSession.getDesktopRepository();
            Rect boundsBeforeSnapOrMaximize = desktopRepository != null ? desktopRepository.getBoundsBeforeSnapOrMaximize(dragSession.getWindowDecoration().getTaskInfo().taskId) : null;
            if (boundsBeforeSnapOrMaximize != null) {
                Rect rectCalculateOnMoveRestoredBounds = calculateOnMoveRestoredBounds(boundsBeforeSnapOrMaximize, dragSession.getWindowDecoration().getTaskInfo().configuration.windowConfiguration.getBounds(), f);
                WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onMoveUpdate: restoredBounds=%s", rectCalculateOnMoveRestoredBounds);
                dragSession.getTaskBoundsAtDragStart().set(rectCalculateOnMoveRestoredBounds);
                bounds = new WindowContainerTransaction().setBounds(dragSession.getWindowDecoration().getTaskInfo().token, dragSession.getTaskBoundsAtDragStart());
            }
            dragSession.getRepositionTaskBounds().set(dragSession.getTaskBoundsAtDragStart());
            return bounds;
        }
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.transactionSupplier.invoke();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(dragSession.getWindowDecoration().getTaskInfo().displayId);
        DisplayLayout displayLayout2 = this.displayController.getDisplayLayout(i);
        if (displayLayout == null || displayLayout2 == null) {
            WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onMoveUpdate: falling back to single-display move (startLayout=%s, currentLayout=%s)", displayLayout, displayLayout2);
            DragPositioningCallbackUtility.setPositionOnDrag(dragSession.getWindowDecoration(), dragSession.getRepositionTaskBounds(), dragSession.getTaskBoundsAtDragStart(), dragSession.getRepositionStartPoint(), transaction, f, f2);
        } else {
            RectF rectFCalculateGlobalDpBoundsForDrag = MultiDisplayDragMoveBoundsCalculator.calculateGlobalDpBoundsForDrag(displayLayout, dragSession.getRepositionStartPoint(), dragSession.getTaskBoundsAtDragStart(), displayLayout2, f, f2);
            dragSession.getRepositionTaskBounds().set(MultiDisplayDragMoveBoundsCalculator.convertGlobalDpToLocalPxForRect(rectFCalculateGlobalDpBoundsForDrag, displayLayout));
            this.indicatorController.onDragMove(rectFCalculateGlobalDpBoundsForDrag, i, dragSession.getWindowDecoration().getTaskInfo().displayId, dragSession.getWindowDecoration().getTaskSurface(), dragSession.getWindowDecoration().getTaskInfo(), this.displayIds, transaction);
            if (!dragSession.getHasMovedTaskSurfaceOffScreen()) {
                dragSession.setHasMovedTaskSurfaceOffScreen(true);
                transaction.setPosition(dragSession.getWindowDecoration().getTaskSurface(), displayLayout.width(), displayLayout.height());
            }
        }
        transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId());
        transaction.apply();
        return null;
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onTopologyChanged(DisplayTopology displayTopology) {
        this.displayIds.clear();
        if (displayTopology == null) {
            return;
        }
        this.displayIds.addAll(displayTopology.allNodesIdMap().keySet());
        WdLog.logD(TAG, "onTopologyChanged: displayIds=%s", this.displayIds);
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
