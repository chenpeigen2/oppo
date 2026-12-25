package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.app.PendingIntent;
import android.content.Intent;
import android.view.animation.Interpolator;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner;
import com.oplus.systemui.util.NotificationUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerHelper$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ FullScreenBannerHelper f$0;
    public /* synthetic */ PendingIntent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        FullScreenBannerHelper fullScreenBannerHelper = this.f$0;
        PendingIntent pendingIntent = this.f$1;
        Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
        try {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->Notification bannerClick handler invoked for intent: " + pendingIntent.getIntent());
            }
            FullScreenBanner fullScreenBanner = fullScreenBannerHelper.mFullScreenBanner;
            NotificationUtil.sendPendingIntent((fullScreenBanner == null || fullScreenBanner.getDisplay() == null) ? 0 : fullScreenBanner.getDisplay().getDisplayId(), pendingIntent, true);
            Intent intent = new Intent("oplus.intent.action.CANCEL_NOTIFICAITON");
            intent.setPackage(fullScreenBannerHelper.mContext.getPackageName());
            fullScreenBannerHelper.mContext.sendBroadcast(intent);
        } catch (PendingIntent.CanceledException e) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->Sending contentIntent failed: " + e.getMessage(), e);
        }
    }
}
