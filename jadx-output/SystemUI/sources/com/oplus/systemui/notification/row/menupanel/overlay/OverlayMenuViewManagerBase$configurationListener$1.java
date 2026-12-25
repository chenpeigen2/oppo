package com.oplus.systemui.notification.row.menupanel.overlay;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuViewManagerBase$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OverlayMenuViewManagerBase this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        this.this$0.refreshOverlayResources(configuration);
    }
}
