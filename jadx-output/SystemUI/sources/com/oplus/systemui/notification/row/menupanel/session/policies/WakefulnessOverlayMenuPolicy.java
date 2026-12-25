package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WakefulnessOverlayMenuPolicy implements OverlayMenuPolicy {
    private final String id = "wakefulness";
    public boolean listening;
    private final WakefulnessOverlayMenuPolicy$observer$1 observer;
    private OverlayMenuInterruptSink sink;
    private final WakefulnessLifecycle wakefulnessLifecycle;

    public WakefulnessOverlayMenuPolicy(WakefulnessLifecycle wakefulnessLifecycle) {
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        WakefulnessOverlayMenuPolicy$observer$1 wakefulnessOverlayMenuPolicy$observer$1 = new WakefulnessOverlayMenuPolicy$observer$1();
        wakefulnessOverlayMenuPolicy$observer$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.observer = wakefulnessOverlayMenuPolicy$observer$1;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        return this.wakefulnessLifecycle.getWakefulness() != 2 ? new OverlayMenuGateResult.Deny(getId()) : OverlayMenuGateResult.Allow.INSTANCE;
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
        this.wakefulnessLifecycle.addObserver(this.observer);
        this.listening = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            this.wakefulnessLifecycle.removeObserver(this.observer);
            this.sink = null;
            this.listening = false;
        }
    }
}
