package com.oplus.systemui.qs;

import android.view.MotionEvent;
import com.oplus.systemui.qs.widget.OplusQSClock;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplus.systemui.statusbar.util.StatusbarDetector;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterViewController$$ExternalSyntheticLambda5 implements StatusbarDetector.OnGestureListener {
    public /* synthetic */ OplusQSFooterViewController f$0;
    public /* synthetic */ OplusQSClock f$1;

    @Override // com.oplus.systemui.statusbar.util.StatusbarDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        OplusQSFooterViewController oplusQSFooterViewController = this.f$0;
        OplusQSClock oplusQSClock = this.f$1;
        if (oplusQSClock.isAttachedToWindow() && oplusQSClock.isShown()) {
            oplusQSFooterViewController.mClockSecondsViewBinder.toggleByLongPress(ClockSecondsStatisticsUtil.SOURCE_NOTIFICATION_CENTER);
            oplusQSClock.performHapticFeedback(0);
            oplusQSClock.setPressed(false);
            LogUtil.i(LogUtil.TAG_STATUSBAR, "OplusQSFooterViewController", "panel clock long press fired");
        }
    }
}
