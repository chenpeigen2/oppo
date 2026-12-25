package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.content.res.Resources;
import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SwipeUpGestureManager$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SwipeUpGestureManager f$0;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        SwipeUpGestureManager swipeUpGestureManager = this.f$0;
        MotionEvent motionEvent = swipeUpGestureManager.mCancelEvent;
        if (motionEvent != null) {
            swipeUpGestureManager.addPointerEvent(motionEvent);
            if (swipeUpGestureManager.mCancelEvent != null) {
                swipeUpGestureManager.mCancelEvent = null;
            }
            swipeUpGestureManager.mHasMoveEvent = false;
            swipeUpGestureManager.mIsValidTouchEvent = false;
            swipeUpGestureManager.mIsSendDownEvent = false;
            swipeUpGestureManager.mGestureDownState = 1001;
        }
    }
}
