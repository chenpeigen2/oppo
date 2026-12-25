package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConfigChangeOverlayMenuPolicy implements OverlayMenuPolicy {
    private final ConfigurationController configurationController;
    private final String id = "config_change";
    private final ConfigChangeOverlayMenuPolicy$listener$1 listener;
    public boolean listening;
    private OverlayMenuInterruptSink sink;

    public ConfigChangeOverlayMenuPolicy(ConfigurationController configurationController) {
        this.configurationController = configurationController;
        ConfigChangeOverlayMenuPolicy$listener$1 configChangeOverlayMenuPolicy$listener$1 = new ConfigChangeOverlayMenuPolicy$listener$1();
        configChangeOverlayMenuPolicy$listener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listener = configChangeOverlayMenuPolicy$listener$1;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        return OverlayMenuGateResult.Allow.INSTANCE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        this.sink = overlayMenuInterruptSink;
        if (this.listening) {
            return;
        }
        this.configurationController.addCallback(this.listener);
        this.listening = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            this.configurationController.removeCallback(this.listener);
            this.sink = null;
            this.listening = false;
        }
    }
}
