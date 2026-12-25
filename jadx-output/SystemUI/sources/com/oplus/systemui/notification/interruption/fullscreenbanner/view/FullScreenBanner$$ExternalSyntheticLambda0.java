package com.oplus.systemui.notification.interruption.fullscreenbanner.view;

import android.app.Notification;
import android.app.PendingIntent;
import android.view.View;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$$ExternalSyntheticLambda10;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner;
import com.oplus.systemui.notification.utlils.OplusNotificationUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBanner$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ FullScreenBanner.Callback f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FullScreenBanner.Callback callback = this.f$0;
        FullScreenBanner.ReplySendListener replySendListener = FullScreenBanner.sSendBtnListener;
        FullScreenBannerHelper.AnonymousClass8 anonymousClass8 = (FullScreenBannerHelper.AnonymousClass8) callback;
        NotificationEntry notificationEntry = anonymousClass8.val$entry;
        FullScreenBannerHelper fullScreenBannerHelper = anonymousClass8.this$0;
        fullScreenBannerHelper.mBannerOperator = "1";
        if (fullScreenBannerHelper.mBannerZoom) {
            fullScreenBannerHelper.hideBanner(new Runnable[0]);
            fullScreenBannerHelper.pipReply(notificationEntry.getSbn(), null);
            return;
        }
        Notification notification = anonymousClass8.val$notification;
        PendingIntent pendingIntent = notification.fullScreenIntent;
        if (pendingIntent == null) {
            pendingIntent = notification.contentIntent;
        }
        if (pendingIntent != null) {
            FullScreenBannerHelper$$ExternalSyntheticLambda10 fullScreenBannerHelper$$ExternalSyntheticLambda10 = new FullScreenBannerHelper$$ExternalSyntheticLambda10();
            fullScreenBannerHelper$$ExternalSyntheticLambda10.f$0 = fullScreenBannerHelper;
            fullScreenBannerHelper$$ExternalSyntheticLambda10.f$1 = pendingIntent;
            VarHandle.storeStoreFence();
            fullScreenBannerHelper.hideBanner(fullScreenBannerHelper$$ExternalSyntheticLambda10);
        } else {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "bannerClick intent == null");
            }
            fullScreenBannerHelper.hideBanner(new Runnable[0]);
        }
        OplusNotificationUtil.notifyClickToNms(notificationEntry.getKey());
    }
}
