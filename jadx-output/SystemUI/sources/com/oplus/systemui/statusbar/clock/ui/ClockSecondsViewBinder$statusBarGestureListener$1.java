package com.oplus.systemui.statusbar.clock.ui;

import android.view.MotionEvent;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplus.systemui.statusbar.util.StatusbarDetector;
import com.oplus.systemui.statusbar.widget.StatClock;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockSecondsViewBinder$statusBarGestureListener$1 implements StatusbarDetector.OnGestureListener {
    public /* synthetic */ ClockSecondsViewBinder this$0;

    @Override // com.oplus.systemui.statusbar.util.StatusbarDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        ClockSecondsViewBinder clockSecondsViewBinder = this.this$0;
        StatClock statClock = clockSecondsViewBinder.statusBarClock;
        if (statClock != null && statClock.isAttachedToWindow() && statClock.isShown()) {
            clockSecondsViewBinder.controller.toggleByLongPress(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR);
            statClock.performHapticFeedback(0);
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "ClockSecondsViewBinder", "status bar clock long press fired", null, 8);
        }
    }
}
