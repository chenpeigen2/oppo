package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SystemGesturesPointerTraceDetector$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SystemGesturesPointerTraceDetector f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SystemGesturesPointerTraceDetector systemGesturesPointerTraceDetector = this.f$0;
        if (systemGesturesPointerTraceDetector.mSwipeUpFireable) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "SystemGesturesPointerTraceDetector", "SIWPE_TOUCH_EVENT_GAP_TIME  TIME OUT");
            }
            systemGesturesPointerTraceDetector.mSwipeUpFireable = false;
            systemGesturesPointerTraceDetector.mCallbacks.getClass();
            LogUtil.i(LogUtil.TAG_NAVBAR, "SwipeUpGestureManager", "mSystemGesturesCallbacks   onSwipeFail ");
            SwipeUpGestureManager.injectAllEvent();
        }
    }
}
