package com.oplus.systemui.notification.blur;

import android.util.Log;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationTiltShiftBlurController$nsslSizeChangedListener$1 implements NotificationStackScrollLayoutControllerExt.OnSizeChangedListener {
    public /* synthetic */ OplusNotificationTiltShiftBlurController this$0;

    public final void onSizeChanged(int i, int i2) {
        Integer numComputeTargetHeight;
        OplusNotificationTiltShiftBlurController oplusNotificationTiltShiftBlurController = this.this$0;
        if (i == i2) {
            return;
        }
        View view = oplusNotificationTiltShiftBlurController.lockIconContainer;
        int iIntValue = (view == null || (numComputeTargetHeight = oplusNotificationTiltShiftBlurController.computeTargetHeight(oplusNotificationTiltShiftBlurController.lastQsSimpleHeaderHeight, view)) == null) ? 0 : numComputeTargetHeight.intValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", NotificationPanelViewController$$ExternalSyntheticOutline0.m(iIntValue, oplusNotificationTiltShiftBlurController.lastQsSimpleHeaderHeight, " ", "OplusNotificationTiltShiftBlurController-->", FloatList$$ExternalSyntheticOutline0.m("nsslSizeChanged width ", i2, i, " -> ", "; height=")));
        }
        OplusNotificationTiltShiftBlurContainer oplusNotificationTiltShiftBlurContainer = oplusNotificationTiltShiftBlurController.container;
        if (oplusNotificationTiltShiftBlurContainer != null) {
            oplusNotificationTiltShiftBlurContainer.updateTiltShiftBlurtSize(i, iIntValue);
        }
        oplusNotificationTiltShiftBlurController.updateNsslAlphaAreaHeight(iIntValue);
    }
}
