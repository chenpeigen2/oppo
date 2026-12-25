package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WakefulnessOverlayMenuPolicy$observer$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ WakefulnessOverlayMenuPolicy this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        WakefulnessOverlayMenuPolicy wakefulnessOverlayMenuPolicy = this.this$0;
        OverlayMenuInterruptSink overlayMenuInterruptSink = wakefulnessOverlayMenuPolicy.sink;
        if (overlayMenuInterruptSink != null) {
            ((OverlayMenuSessionController$startWatching$sink$1) overlayMenuInterruptSink).interrupt(wakefulnessOverlayMenuPolicy.getId());
        }
    }
}
