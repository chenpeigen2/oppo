package com.oplus.systemui.notification.aonaccess;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.oplus.systemui.notification.aon.AonAuthManager;
import com.oplus.systemui.notification.data.NotificationListenerDelayImpl;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AonAuthStarter$closeRunnable$1 implements Runnable {
    public /* synthetic */ AonAuthStarter this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (((NotificationListenerDelayImpl) this.this$0.notificationListenerDelayImpl.get()).hasAnyWaitingForAonResult() || !((Boolean) this.this$0.getHeadsUpCoordinatorIsEmpty().invoke()).booleanValue() || ((HeadsUpManager) this.this$0.headsUpManager.get()).hasNotifications() || ((HeadsUpManager) this.this$0.headsUpManager.get()).hasPinnedHeadsUp() || ((FullScreenBannerHelper) this.this$0.fullScreenBannerHelper.get()).mIsBannerShowing) {
            return;
        }
        ((AonAuthManager) this.this$0.aonAuthManager.get()).closeCamera(false);
    }
}
