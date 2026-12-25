package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuHost;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockscreenShowBlockedOverlayMenuPolicy implements OverlayMenuPolicy {
    private final String id = "lockscreen_show_blocked";
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;

    public LockscreenShowBlockedOverlayMenuPolicy(KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return overlayMenuSessionContext.getHost() == OverlayMenuHost.LOCKSCREEN;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        return (keyguardUpdateMonitor.mKeyguardGoingAway || !keyguardUpdateMonitor.mKeyguardShowing) ? new OverlayMenuGateResult.Deny(getId()) : OverlayMenuGateResult.Allow.INSTANCE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public /* bridge */ /* synthetic */ void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        super.startWatching(overlayMenuSessionContext, overlayMenuInterruptSink);
    }
}
