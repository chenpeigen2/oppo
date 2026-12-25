package com.oplus.systemui.notification.interruption;

import com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;
import com.oplus.systemui.statusbar.observer.InCallUIFloatingWindowObserver;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PeekInCallUIFloating extends VisualInterruptionCondition {
    private final InCallUIFloatingWindowObserver inCallUIFloatingWindowObserver;

    public PeekInCallUIFloating(InCallUIFloatingWindowObserver inCallUIFloatingWindowObserver) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "suppress by os policy--suppressForCall");
        this.inCallUIFloatingWindowObserver = inCallUIFloatingWindowObserver;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return this.inCallUIFloatingWindowObserver.getShowing();
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public final void start() {
        this.inCallUIFloatingWindowObserver.observe();
    }
}
