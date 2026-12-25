package com.oplus.systemui.statusbar.seeding;

import android.os.Bundle;
import com.android.systemui.statusbar.seedling.ReceiveLauncherNotifyEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ReceiveLauncherNotifyExImpl extends ReceiveLauncherNotifyEx {
    private final SeedlingPluginManager seedlingPluginManager;

    public ReceiveLauncherNotifyExImpl(SeedlingPluginManager seedlingPluginManager) {
        this.seedlingPluginManager = seedlingPluginManager;
    }

    @Override // com.android.systemui.statusbar.seedling.ReceiveLauncherNotifyEx
    public void notifyAppTransition(Bundle bundle) {
        this.seedlingPluginManager.notifyAppTransition(bundle);
    }

    @Override // com.android.systemui.statusbar.seedling.ReceiveLauncherNotifyEx
    public final void onOverviewProxyServiceInit() {
        this.seedlingPluginManager.onOverviewProxyServiceInit();
    }
}
