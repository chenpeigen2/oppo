package com.oplus.systemui.qs.widget;

import android.view.MotionEvent;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplus.systemui.statusbar.clock.ui.ClockSecondsViewBinder;
import com.oplus.systemui.statusbar.util.StatusbarDetector;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SimpleQsClock$longPressDetector$2$1 implements StatusbarDetector.OnGestureListener {
    public /* synthetic */ SimpleQsClock this$0;

    @Override // com.oplus.systemui.statusbar.util.StatusbarDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        SimpleQsClock simpleQsClock = this.this$0;
        if (simpleQsClock.isAttachedToWindow() && simpleQsClock.isShown()) {
            ((ClockSecondsViewBinder) DependencyEx.sDependency.getDependency(ClockSecondsViewBinder.class)).toggleByLongPress(ClockSecondsStatisticsUtil.SOURCE_NOTIFICATION_CENTER);
            simpleQsClock.performHapticFeedback(0);
            simpleQsClock.setPressed(false);
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SimpleQsClock", "panel clock long press fired", null, 8);
        }
    }
}
