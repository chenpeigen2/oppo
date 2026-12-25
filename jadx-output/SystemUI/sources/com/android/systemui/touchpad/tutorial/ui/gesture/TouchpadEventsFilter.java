package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchpadEventsFilter {
    public static final TouchpadEventsFilter INSTANCE = new TouchpadEventsFilter();

    public final boolean isTouchpadAndNonClickEvent(MotionEvent motionEvent) {
        return (motionEvent.isFromSource(8194) && motionEvent.getToolType(0) == 1) && !(motionEvent.getActionMasked() == 0 && motionEvent.isButtonPressed(1));
    }
}
