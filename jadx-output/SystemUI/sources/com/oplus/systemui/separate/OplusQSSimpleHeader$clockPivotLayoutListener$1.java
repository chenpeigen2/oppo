package com.oplus.systemui.separate;

import android.util.Log;
import android.view.ViewTreeObserver;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.widget.OplusQSClock;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSSimpleHeader$clockPivotLayoutListener$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ OplusQSSimpleHeader this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        OplusQSClock oplusQSClock = this.this$0.clockView;
        if (oplusQSClock == null || oplusQSClock.getWidth() <= 0 || oplusQSClock.getHeight() <= 0 || oplusQSClock.getBaseline() < 0) {
            return;
        }
        this.this$0.removeClockPivotLayoutListener();
        oplusQSClock.setPivotX(DeviceUtil.isRtl() ? oplusQSClock.getWidth() : 0.0f);
        oplusQSClock.setPivotY(oplusQSClock.getBaseline());
        this.this$0.getQsFakeController().updateClockPivot$1();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", NotificationPanelViewController$$ExternalSyntheticOutline0.m(oplusQSClock.getWidth(), oplusQSClock.getHeight(), ",clockView.height: ", "OplusQSSimpleHeader-->", MonoSpline$$ExternalSyntheticOutline0.m("onGlobalLayout updateClockPivot clockView?.pivotY: ", oplusQSClock.getPivotY(), ",clockView.pivotX: ", oplusQSClock.getPivotX(), ",clockView.width: ")));
        }
        if (this.this$0.getPanelAnimationEx().getPanelExpandFraction().getRawFraction() == 1.0f) {
            this.this$0.getQsFakeController().updateQSClockScale(1.0f);
        }
    }
}
