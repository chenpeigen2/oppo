package com.android.wm.shell.windowdecor;

import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface TaskDragResizer {
    void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener);

    void close();

    boolean isResizingOrAnimating();

    void removeDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener);
}
