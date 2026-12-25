package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.GestureRecognizerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TouchpadEventsFilterKt {
    public static final boolean handleTouchpadMotionEvent(GestureRecognizer gestureRecognizer, MotionEvent motionEvent) {
        if (!TouchpadEventsFilter.INSTANCE.isTouchpadAndNonClickEvent(motionEvent)) {
            return false;
        }
        gestureRecognizer.accept(motionEvent);
        return true;
    }

    public static final boolean handleTouchpadMotionEvent(GestureRecognizerAdapter gestureRecognizerAdapter, MotionEvent motionEvent) {
        if (!TouchpadEventsFilter.INSTANCE.isTouchpadAndNonClickEvent(motionEvent)) {
            return false;
        }
        gestureRecognizerAdapter.accept(motionEvent);
        return true;
    }
}
