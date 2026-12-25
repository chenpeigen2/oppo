package com.android.systemui.dreams.touch;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DismissTouchHandler implements TouchHandler {
    private final DismissCallback dismissCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DismissCallback {
    }

    public DismissTouchHandler(DismissCallback dismissCallback) {
        this.dismissCallback = dismissCallback;
    }

    public final DismissCallback getDismissCallback() {
        return this.dismissCallback;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public void onSessionStart(final TouchHandler.TouchSession touchSession) {
        ((TouchMonitor.TouchSessionImpl) touchSession).registerGestureListener(new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.dreams.touch.DismissTouchHandler.onSessionStart.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                TouchHandler.TouchSession touchSession2 = touchSession;
                DismissTouchHandler dismissTouchHandler = this;
                DismissTouchHandler$onSessionStart$1$onDown$1 dismissTouchHandler$onSessionStart$1$onDown$1 = new DismissTouchHandler$onSessionStart$1$onDown$1();
                dismissTouchHandler$onSessionStart$1$onDown$1.$session = touchSession2;
                dismissTouchHandler$onSessionStart$1$onDown$1.this$0 = dismissTouchHandler;
                VarHandle.storeStoreFence();
                ((TouchMonitor.TouchSessionImpl) touchSession2).mEventListeners.add(dismissTouchHandler$onSessionStart$1$onDown$1);
                return true;
            }
        });
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public /* bridge */ /* synthetic */ void setIsEnabled(Boolean bool) {
        super.setIsEnabled(bool);
    }
}
