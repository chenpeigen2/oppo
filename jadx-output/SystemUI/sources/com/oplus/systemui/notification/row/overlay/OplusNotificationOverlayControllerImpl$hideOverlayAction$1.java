package com.oplus.systemui.notification.row.overlay;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNotificationOverlayControllerImpl$hideOverlayAction$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNotificationOverlayControllerImpl this$0;

    public /* synthetic */ OplusNotificationOverlayControllerImpl$hideOverlayAction$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusNotificationOverlayControllerImpl oplusNotificationOverlayControllerImpl = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(oplusNotificationOverlayControllerImpl.hashCode(), "hideOverlayAction(", ")", "OplusNotificationOverlayController-->", "SystemUi--Notification");
                }
                this.this$0.fadeSpringAnimation.animateToFinalPosition(0.0f);
                break;
            case 1:
                OplusNotificationOverlayControllerImpl oplusNotificationOverlayControllerImpl2 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(oplusNotificationOverlayControllerImpl2.hashCode(), "hideOverlayActionNoAnimation(", ")", "OplusNotificationOverlayController-->", "SystemUi--Notification");
                }
                this.this$0.setOverlayAlpha(0.0f);
                this.this$0.fadeSpringAnimation.setStartValue(0.0f);
                this.this$0.fadeSpringAnimation.animateToFinalPosition(0.0f);
                this.this$0.fadeSpringAnimation.skipToEnd();
                break;
            case 2:
                OplusNotificationOverlayControllerImpl oplusNotificationOverlayControllerImpl3 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(oplusNotificationOverlayControllerImpl3.hashCode(), "showOverlayAction(", ")", "OplusNotificationOverlayController-->", "SystemUi--Notification");
                }
                this.this$0.fadeSpringAnimation.animateToFinalPosition(1.0f);
                break;
            default:
                OplusNotificationOverlayControllerImpl oplusNotificationOverlayControllerImpl4 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(oplusNotificationOverlayControllerImpl4.hashCode(), "showOverlayActionNoAnimation(", ")", "OplusNotificationOverlayController-->", "SystemUi--Notification");
                }
                this.this$0.setOverlayAlpha(1.0f);
                this.this$0.fadeSpringAnimation.setStartValue(1.0f);
                this.this$0.fadeSpringAnimation.animateToFinalPosition(1.0f);
                this.this$0.fadeSpringAnimation.skipToEnd();
                break;
        }
    }
}
