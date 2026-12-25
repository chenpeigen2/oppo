package com.android.wm.shell.windowdecor;

import android.window.WindowContainerTransaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface TaskResizer {
    void cleanup(DragSession dragSession);

    WindowContainerTransaction onResizeEnd(DragSession dragSession, float f, float f2);

    void onResizeStart(DragSession dragSession);

    boolean onResizeUpdate(DragSession dragSession, float f, float f2);
}
