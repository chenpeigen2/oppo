package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.os.Handler;
import android.view.MotionEvent;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.gesture.swipeupgesture.SwipeUpGestureManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemGesturesPointerTraceDetector {
    public int mBottomSwipeStartThreshold;
    public SwipeUpGestureManager.AnonymousClass1 mCallbacks;
    public long mDownTime;
    public float mDownX;
    public float mDownY;
    public int mReason;
    public float mScreenHeight;
    public SystemGesturesPointerTraceDetector$$ExternalSyntheticLambda0 mSwipeUpFailRunnable;
    public boolean mSwipeUpFireable;
    public Handler mSwipeUpGestureUIHandler;
    public int mTopSwipeStartThreshold;

    public final void captureDown(MotionEvent motionEvent) {
        this.mDownX = motionEvent.getX();
        this.mDownY = motionEvent.getY();
        this.mDownTime = motionEvent.getDownTime();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "SystemGesturesPointerTraceDetector", "down x=" + this.mDownX + " y=" + this.mDownY);
        }
    }

    public final void removeFailCallback() {
        Handler handler = this.mSwipeUpGestureUIHandler;
        SystemGesturesPointerTraceDetector$$ExternalSyntheticLambda0 systemGesturesPointerTraceDetector$$ExternalSyntheticLambda0 = this.mSwipeUpFailRunnable;
        if (handler.hasCallbacks(systemGesturesPointerTraceDetector$$ExternalSyntheticLambda0)) {
            handler.removeCallbacks(systemGesturesPointerTraceDetector$$ExternalSyntheticLambda0);
        }
    }

    public void setSwipeUpThreshold(int i) {
        this.mBottomSwipeStartThreshold = i;
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mBottomSwipeStartThreshold, LogUtil.TAG_NAVBAR, "SystemGesturesPointerTraceDetector", new StringBuilder(" mBottomSwipeStartThreshold="));
        }
    }
}
