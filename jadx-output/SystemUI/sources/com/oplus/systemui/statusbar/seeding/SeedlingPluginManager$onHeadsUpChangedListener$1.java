package com.oplus.systemui.statusbar.seeding;

import android.os.Bundle;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeedlingPluginManager$onHeadsUpChangedListener$1 implements OnHeadsUpChangedListener {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpPinned(NotificationEntry notificationEntry) {
        this.this$0.onHeadsUpPinnedOrUnPinned(true, notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpPinnedModeChanged(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onHeadsUpPinnedModeChanged, inPinnedMode: ", "SeedlingPluginManager-->", "SystemUi--Statusbar", z);
        }
        Bundle bundle = new Bundle();
        bundle.putString("state", "headsUpNotificationPinnedMode");
        bundle.putBoolean("headsUpNotificationPinnedMode", z);
        SeedlingPlugin seedlingPlugin = this.this$0.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            seedlingPlugin.onStateChange(bundle);
        }
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpUnPinned(NotificationEntry notificationEntry) {
        this.this$0.onHeadsUpPinnedOrUnPinned(false, notificationEntry);
    }
}
