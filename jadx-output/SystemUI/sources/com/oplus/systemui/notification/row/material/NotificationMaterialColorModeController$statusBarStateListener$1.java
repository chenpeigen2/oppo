package com.oplus.systemui.notification.row.material;

import android.util.Log;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationMaterialColorModeController$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ NotificationMaterialColorModeController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        NotificationMaterialColorModeController notificationMaterialColorModeController = this.this$0;
        if (((Number) notificationMaterialColorModeController.getStatusBarState().getValue()).intValue() != i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "MaterialColorController-->".concat("onStateChanged: newState: " + i + ", last state=" + notificationMaterialColorModeController.getStatusBarState().getValue()));
            }
            notificationMaterialColorModeController._statusBarState.setValue(Integer.valueOf(i));
        }
    }
}
