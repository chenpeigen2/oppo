package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPhase;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardOccludedOverlayMenuPolicy implements OverlayMenuPolicy {
    private final KeyguardOccludedOverlayMenuPolicy$callback$1 callback;
    private final String id = "keyguard_occluded";
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public boolean listening;
    public boolean requestOccluded;
    private OverlayMenuInterruptSink sink;

    public KeyguardOccludedOverlayMenuPolicy(KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        KeyguardOccludedOverlayMenuPolicy$callback$1 keyguardOccludedOverlayMenuPolicy$callback$1 = new KeyguardOccludedOverlayMenuPolicy$callback$1();
        keyguardOccludedOverlayMenuPolicy$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = keyguardOccludedOverlayMenuPolicy$callback$1;
    }

    public static final void access$maybeInterrupt(KeyguardOccludedOverlayMenuPolicy keyguardOccludedOverlayMenuPolicy) {
        OverlayMenuInterruptSink overlayMenuInterruptSink;
        if (keyguardOccludedOverlayMenuPolicy.requestOccluded) {
            return;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardOccludedOverlayMenuPolicy.keyguardUpdateMonitor;
        if (keyguardUpdateMonitor.mKeyguardShowing && keyguardUpdateMonitor.mKeyguardOccluded && (overlayMenuInterruptSink = keyguardOccludedOverlayMenuPolicy.sink) != null) {
            ((OverlayMenuSessionController$startWatching$sink$1) overlayMenuInterruptSink).interrupt(keyguardOccludedOverlayMenuPolicy.getId());
        }
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        boolean z = keyguardUpdateMonitor.mKeyguardShowing && keyguardUpdateMonitor.mKeyguardOccluded;
        return (overlayMenuSessionContext.getPhase() == OverlayMenuPhase.REQUEST && z) ? OverlayMenuGateResult.Allow.INSTANCE : (this.requestOccluded || !z) ? OverlayMenuGateResult.Allow.INSTANCE : new OverlayMenuGateResult.Deny(getId());
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        this.sink = overlayMenuInterruptSink;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        this.requestOccluded = keyguardUpdateMonitor.mKeyguardOccluded;
        if (this.listening) {
            return;
        }
        keyguardUpdateMonitor.registerCallback(this.callback);
        this.listening = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            this.keyguardUpdateMonitor.removeCallback(this.callback);
            this.sink = null;
            this.requestOccluded = false;
            this.listening = false;
        }
    }
}
