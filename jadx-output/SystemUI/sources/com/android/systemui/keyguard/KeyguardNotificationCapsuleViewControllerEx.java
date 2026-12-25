package com.android.systemui.keyguard;

import android.graphics.RectF;
import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardNotificationCapsuleViewControllerEx {
    default RectF getPositionRegion() {
        return new RectF();
    }

    default boolean handleTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    default boolean onIntercept(MotionEvent motionEvent) {
        return false;
    }

    default boolean registerObserver(KeyguardNotificationCapsuleViewObserver keyguardNotificationCapsuleViewObserver) {
        return false;
    }

    default void setup(OplusKeyguardBottomAreaControllerEx oplusKeyguardBottomAreaControllerEx) {
    }

    default boolean unRegisterObserver(KeyguardNotificationCapsuleViewObserver keyguardNotificationCapsuleViewObserver) {
        return false;
    }

    default Object updateKeyguardNotificationCapsuleView(Continuation continuation) {
        return Unit.INSTANCE;
    }

    default Object updateNotificationCapsuleGotoState(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
