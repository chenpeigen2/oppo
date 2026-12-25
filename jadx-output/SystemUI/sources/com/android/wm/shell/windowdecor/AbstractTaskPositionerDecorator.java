package com.android.wm.shell.windowdecor;

import android.graphics.Rect;
import com.android.wm.shell.windowdecor.DragPositioningCallback;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AbstractTaskPositionerDecorator implements TaskPositioner {
    private final TaskPositioner taskPositioner;

    public AbstractTaskPositionerDecorator(TaskPositioner taskPositioner) {
        this.taskPositioner = taskPositioner;
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.taskPositioner.addDragEventListener(dragEventListener);
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void close() {
        this.taskPositioner.close();
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public boolean isResizingOrAnimating() {
        return this.taskPositioner.isResizingOrAnimating();
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningEnd(int i, float f, float f2) {
        return this.taskPositioner.onDragPositioningEnd(i, f, f2);
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningMove(int i, float f, float f2) {
        return this.taskPositioner.onDragPositioningMove(i, f, f2);
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningStart(@DragPositioningCallback.CtrlType int i, int i2, float f, float f2, @DragPositioningCallback.InputMethodType int i3) {
        return this.taskPositioner.onDragPositioningStart(i, i2, f, f2, i3);
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void removeDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.taskPositioner.removeDragEventListener(dragEventListener);
    }
}
