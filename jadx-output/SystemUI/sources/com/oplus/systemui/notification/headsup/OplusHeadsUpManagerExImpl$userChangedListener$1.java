package com.oplus.systemui.notification.headsup;

import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHeadsUpManagerExImpl$userChangedListener$1 implements NotificationLockscreenUserManager.UserChangedListener {
    public /* synthetic */ OplusHeadsUpManagerExImpl this$0;

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
    public final void onUserChanged(int i) {
        OplusHeadsUpManagerExImpl oplusHeadsUpManagerExImpl = this.this$0;
        ((HeadsUpManagerImpl) oplusHeadsUpManagerExImpl.headsUpManager.get()).cleanSnoozePkgs("user changed");
        oplusHeadsUpManagerExImpl.context.getContentResolver().unregisterContentObserver(oplusHeadsUpManagerExImpl.settingsObserver);
        oplusHeadsUpManagerExImpl.user = i;
        oplusHeadsUpManagerExImpl.loadSnoozeMode("user changed:" + i);
        oplusHeadsUpManagerExImpl.context.getContentResolver().registerContentObserver(oplusHeadsUpManagerExImpl.suppressBannerModeUri, false, oplusHeadsUpManagerExImpl.settingsObserver, oplusHeadsUpManagerExImpl.user);
    }
}
