package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConfigChangeOverlayMenuPolicy$listener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ConfigChangeOverlayMenuPolicy this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        ConfigChangeOverlayMenuPolicy configChangeOverlayMenuPolicy = this.this$0;
        OverlayMenuInterruptSink overlayMenuInterruptSink = configChangeOverlayMenuPolicy.sink;
        if (overlayMenuInterruptSink != null) {
            ((OverlayMenuSessionController$startWatching$sink$1) overlayMenuInterruptSink).interrupt(configChangeOverlayMenuPolicy.getId());
        }
    }
}
