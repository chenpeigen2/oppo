package com.android.wm.shell.windowdecor;

import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FluidTaskResizer implements TaskResizer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "FluidTaskResizer";
    private final DragPositioningCallbackUtility.ChangeBoundsResult changeBoundsResult = new DragPositioningCallbackUtility.ChangeBoundsResult();
    private final DesktopState desktopState;
    private final DisplayController displayController;
    private final ShellTaskOrganizer taskOrganizer;

    public FluidTaskResizer(ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DesktopState desktopState) {
        this.taskOrganizer = shellTaskOrganizer;
        this.displayController = displayController;
        this.desktopState = desktopState;
    }

    @Override // com.android.wm.shell.windowdecor.TaskResizer
    public void cleanup(DragSession dragSession) {
        WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "cleanup", new Object[0]);
    }

    @Override // com.android.wm.shell.windowdecor.TaskResizer
    public WindowContainerTransaction onResizeEnd(DragSession dragSession, float f, float f2) {
        Iterator<DragPositioningCallbackUtility.DragEventListener> it = dragSession.getResizeEventListeners().iterator();
        while (it.hasNext()) {
            it.next().onDragResizeEnded(dragSession.getWindowDecoration().getTaskInfo().taskId, dragSession.getResizeTrigger(), dragSession.getInputMethod(), dragSession.getRepositionTaskBounds());
        }
        DragPositioningCallbackUtility.changeBounds(dragSession.getCtrlType(), dragSession.getRepositionTaskBounds(), dragSession.getTaskBoundsAtDragStart(), dragSession.getStableBounds(), DragPositioningCallbackUtility.calculateDelta(f, f2, dragSession.getRepositionStartPoint()), this.displayController, dragSession.getWindowDecoration(), this.desktopState.canEnterDesktopMode(), this.changeBoundsResult);
        WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onResizeEnd: isResizingOrAnimatingResize=%b, boundsChanged=%b, bounds=%s", Boolean.valueOf(dragSession.isResizingOrAnimatingResize()), Boolean.valueOf(this.changeBoundsResult.boundsChanged), dragSession.getRepositionTaskBounds());
        if (!dragSession.isResizingOrAnimatingResize() && !this.changeBoundsResult.boundsChanged) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (dragSession.isResizingOrAnimatingResize()) {
            windowContainerTransaction.setDragResizing(dragSession.getWindowDecoration().getTaskInfo().token, false);
        }
        if (this.changeBoundsResult.boundsChanged) {
            windowContainerTransaction.setBounds(dragSession.getWindowDecoration().getTaskInfo().token, dragSession.getRepositionTaskBounds());
        }
        return windowContainerTransaction;
    }

    @Override // com.android.wm.shell.windowdecor.TaskResizer
    public void onResizeStart(DragSession dragSession) {
        Iterator<DragPositioningCallbackUtility.DragEventListener> it = dragSession.getResizeEventListeners().iterator();
        while (it.hasNext()) {
            it.next().onDragResizeStarted(dragSession.getWindowDecoration().getTaskInfo().taskId, dragSession.getResizeTrigger(), dragSession.getInputMethod(), dragSession.getTaskBoundsAtDragStart());
        }
    }

    @Override // com.android.wm.shell.windowdecor.TaskResizer
    public boolean onResizeUpdate(DragSession dragSession, float f, float f2) {
        DesktopRepository desktopRepository;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        DragPositioningCallbackUtility.changeBounds(dragSession.getCtrlType(), dragSession.getRepositionTaskBounds(), dragSession.getTaskBoundsAtDragStart(), dragSession.getStableBounds(), DragPositioningCallbackUtility.calculateDelta(f, f2, dragSession.getRepositionStartPoint()), this.displayController, dragSession.getWindowDecoration(), this.desktopState.canEnterDesktopMode(), this.changeBoundsResult);
        if (this.changeBoundsResult.boundsChanged) {
            if (!dragSession.isResizingOrAnimatingResize()) {
                windowContainerTransaction.setDragResizing(dragSession.getWindowDecoration().getTaskInfo().token, true);
                Iterator<DragPositioningCallbackUtility.DragEventListener> it = dragSession.getResizeEventListeners().iterator();
                while (it.hasNext()) {
                    it.next().onDragMove(dragSession.getWindowDecoration().getTaskInfo().taskId);
                }
                if (DesktopExperienceFlags.ENABLE_BOUNDS_RESTORING_ON_DRAG_EXIT.isTrue() && (desktopRepository = dragSession.getDesktopRepository()) != null) {
                    desktopRepository.removeBoundsBeforeSnapOrMaximize(dragSession.getWindowDecoration().getTaskInfo().taskId);
                }
                dragSession.setResizingOrAnimatingResize(true);
            }
            windowContainerTransaction.setBounds(dragSession.getWindowDecoration().getTaskInfo().token, dragSession.getRepositionTaskBounds());
            this.taskOrganizer.applyTransaction(windowContainerTransaction);
        }
        return this.changeBoundsResult.violatingSizeConstraints;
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
