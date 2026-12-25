package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.os.SystemClock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SwipeUpGesturePostProcess$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SwipeUpGesturePostProcess f$0;

    public /* synthetic */ SwipeUpGesturePostProcess$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SwipeUpGesturePostProcess swipeUpGesturePostProcess = this.f$0;
        switch (i) {
            case 0:
                swipeUpGesturePostProcess.mHasSwipeOnceInMisTouch = false;
                break;
            case 1:
                long jUptimeMillis = SystemClock.uptimeMillis();
                swipeUpGesturePostProcess.mDownTime = jUptimeMillis;
                swipeUpGesturePostProcess.sendEvent(4, 0, jUptimeMillis);
                swipeUpGesturePostProcess.sendEvent(4, 1, swipeUpGesturePostProcess.mDownTime);
                break;
            default:
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                swipeUpGesturePostProcess.mDownTime = jUptimeMillis2;
                swipeUpGesturePostProcess.sendEvent(3, 0, jUptimeMillis2);
                swipeUpGesturePostProcess.sendEvent(3, 1, swipeUpGesturePostProcess.mDownTime);
                break;
        }
    }
}
