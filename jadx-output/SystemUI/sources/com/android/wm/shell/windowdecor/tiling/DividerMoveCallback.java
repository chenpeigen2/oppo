package com.android.wm.shell.windowdecor.tiling;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DividerMoveCallback {
    boolean onDividerMove(int i);

    void onDividerMoveStart(int i, MotionEvent motionEvent);

    void onDividerMovedEnd(int i, MotionEvent motionEvent);
}
