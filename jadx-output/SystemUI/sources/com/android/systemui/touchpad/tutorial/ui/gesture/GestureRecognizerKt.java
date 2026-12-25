package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class GestureRecognizerKt {
    public static final boolean isFourFingerTouchpadSwipe(MotionEvent motionEvent) {
        return motionEvent.getClassification() == 4 && motionEvent.getAxisValue(53) == 4.0f;
    }

    public static final boolean isMultifingerTouchpadSwipe(MotionEvent motionEvent) {
        return motionEvent.getClassification() == 4 || motionEvent.getClassification() == 3;
    }

    public static final boolean isThreeFingerTouchpadSwipe(MotionEvent motionEvent) {
        return motionEvent.getClassification() == 4 && motionEvent.getAxisValue(53) == 3.0f;
    }

    public static final boolean isTwoFingerSwipe(MotionEvent motionEvent) {
        return motionEvent.getClassification() == 3;
    }
}
