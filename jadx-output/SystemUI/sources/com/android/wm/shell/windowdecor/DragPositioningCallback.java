package com.android.wm.shell.windowdecor;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DragPositioningCallback {
    public static final int CTRL_TYPE_BOTTOM = 8;
    public static final int CTRL_TYPE_LEFT = 1;
    public static final int CTRL_TYPE_RIGHT = 2;
    public static final int CTRL_TYPE_TOP = 4;
    public static final int CTRL_TYPE_UNDEFINED = 0;
    public static final int INPUT_METHOD_TYPE_MOUSE = 3;
    public static final int INPUT_METHOD_TYPE_STYLUS = 2;
    public static final int INPUT_METHOD_TYPE_TOUCH = 1;
    public static final int INPUT_METHOD_TYPE_TOUCHPAD = 4;
    public static final int INPUT_METHOD_TYPE_UNKNOWN = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public @interface CtrlType {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public @interface InputMethodType {
    }

    Rect onDragPositioningEnd(int i, float f, float f2);

    Rect onDragPositioningMove(int i, float f, float f2);

    Rect onDragPositioningStart(@CtrlType int i, int i2, float f, float f2, @InputMethodType int i3);
}
