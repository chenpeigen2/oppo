package com.android.wm.shell.windowdecor;

import android.graphics.Rect;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VeiledTaskResizer implements TaskResizer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "VeiledTaskResizer";
    private final DragPositioningCallbackUtility.ChangeBoundsResult changeBoundsResult = new DragPositioningCallbackUtility.ChangeBoundsResult();
    private final DesktopState desktopState;
    private final DisplayController displayController;

    public VeiledTaskResizer(DisplayController displayController, DesktopState desktopState) {
        this.displayController = displayController;
        this.desktopState = desktopState;
    }

    private final void endDragResizeSession(DragSession dragSession) {
        if (dragSession.isResizingOrAnimatingResize()) {
            dragSession.getWindowDecoration().hideResizeVeil();
            dragSession.setResizingOrAnimatingResize(false);
        }
    }

    @Override // com.android.wm.shell.windowdecor.TaskResizer
    public void cleanup(DragSession dragSession) {
        WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "cleanup", new Object[0]);
        endDragResizeSession(dragSession);
    }

    @Override // com.android.wm.shell.windowdecor.TaskResizer
    public WindowContainerTransaction onResizeEnd(DragSession dragSession, float f, float f2) {
        Iterator<DragPositioningCallbackUtility.DragEventListener> it = dragSession.getResizeEventListeners().iterator();
        while (it.hasNext()) {
            it.next().onDragResizeEnded(dragSession.getWindowDecoration().getTaskInfo().taskId, dragSession.getResizeTrigger(), dragSession.getInputMethod(), dragSession.getRepositionTaskBounds());
        }
        DragPositioningCallbackUtility.changeBounds(dragSession.getCtrlType(), dragSession.getRepositionTaskBounds(), dragSession.getTaskBoundsAtDragStart(), dragSession.getStableBounds(), DragPositioningCallbackUtility.calculateDelta(f, f2, dragSession.getRepositionStartPoint()), this.displayController, dragSession.getWindowDecoration(), this.desktopState.canEnterDesktopMode(), this.changeBoundsResult);
        dragSession.getWindowDecoration().updateResizeVeil(dragSession.getRepositionTaskBounds());
        boolean zAreEqual = Intrinsics.areEqual(dragSession.getTaskBoundsAtDragStart(), dragSession.getRepositionTaskBounds());
        WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onResizeEnd: boundsChanged=%b, bounds=%s", Boolean.valueOf(!zAreEqual), dragSession.getRepositionTaskBounds());
        if (zAreEqual) {
            endDragResizeSession(dragSession);
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(dragSession.getWindowDecoration().getTaskInfo().token, dragSession.getRepositionTaskBounds());
        int freeformCaptionInsets = DesktopModeUtils.getFreeformCaptionInsets(dragSession.getWindowDecoration().getTaskInfo());
        if (freeformCaptionInsets != 0) {
            WdLog.logD(TAG, dragSession.getWindowDecoration().getTaskInfo().taskId, "onResizeEnd: resetting app bounds for caption insets=%d", Integer.valueOf(freeformCaptionInsets));
            windowContainerTransaction.setAppBounds(dragSession.getWindowDecoration().getTaskInfo().token, (Rect) null);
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
        DragPositioningCallbackUtility.changeBounds(dragSession.getCtrlType(), dragSession.getRepositionTaskBounds(), dragSession.getTaskBoundsAtDragStart(), dragSession.getStableBounds(), DragPositioningCallbackUtility.calculateDelta(f, f2, dragSession.getRepositionStartPoint()), this.displayController, dragSession.getWindowDecoration(), this.desktopState.canEnterDesktopMode(), this.changeBoundsResult);
        if (this.changeBoundsResult.boundsChanged) {
            if (dragSession.isResizingOrAnimatingResize()) {
                dragSession.getWindowDecoration().updateResizeVeil(dragSession.getRepositionTaskBounds());
            } else {
                Iterator<DragPositioningCallbackUtility.DragEventListener> it = dragSession.getResizeEventListeners().iterator();
                while (it.hasNext()) {
                    it.next().onDragMove(dragSession.getWindowDecoration().getTaskInfo().taskId);
                }
                dragSession.getWindowDecoration().showResizeVeil(dragSession.getRepositionTaskBounds());
                if (DesktopExperienceFlags.ENABLE_BOUNDS_RESTORING_ON_DRAG_EXIT.isTrue() && (desktopRepository = dragSession.getDesktopRepository()) != null) {
                    desktopRepository.removeBoundsBeforeSnapOrMaximize(dragSession.getWindowDecoration().getTaskInfo().taskId);
                }
                dragSession.setResizingOrAnimatingResize(true);
            }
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
