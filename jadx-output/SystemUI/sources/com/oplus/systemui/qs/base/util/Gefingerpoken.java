package com.oplus.systemui.qs.base.util;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface Gefingerpoken {
    default boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    default boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    default boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
