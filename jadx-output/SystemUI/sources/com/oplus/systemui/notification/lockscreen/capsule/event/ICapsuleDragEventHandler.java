package com.oplus.systemui.notification.lockscreen.capsule.event;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface ICapsuleDragEventHandler {
    default void onCancelDragScale(String str) {
    }

    default void onCapsuleDragEnd(MotionEvent motionEvent) {
    }

    default void onCapsuleDragExchangeToStack() {
    }

    default void onCapsuleDragStart(MotionEvent motionEvent) {
    }

    default void onCapsuleDragging(MotionEvent motionEvent) {
    }
}
