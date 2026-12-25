package com.oplus.systemui.notification.material;

import android.util.Log;
import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationSpotLightDelegate$uiModeListener$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationSpotLightDelegate this$0;

    public /* synthetic */ NotificationSpotLightDelegate$uiModeListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "NotificationSpotLightDelegate-->[NotifCard-SpotLight] uiMode change");
                }
                this.this$0.applySpotLightParamsForCurrentUiMode();
                View view = this.this$0.sessionHost;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                NotificationSpotLightDelegate.access$syncEnabledState(this.this$0);
                break;
        }
    }
}
