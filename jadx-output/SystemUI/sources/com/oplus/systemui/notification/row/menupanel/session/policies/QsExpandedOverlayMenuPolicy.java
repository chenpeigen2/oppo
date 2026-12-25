package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuTrack;
import com.oplus.systemui.statusbar.SysUiStateControllerImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QsExpandedOverlayMenuPolicy implements OverlayMenuPolicy {
    private final String id = "qs_expanded";
    private final QsExpandedOverlayMenuPolicy$listener$1 listener;
    public boolean listening;
    private OverlayMenuInterruptSink sink;
    private final SysUiStateControllerImpl sysUiStateController;

    public QsExpandedOverlayMenuPolicy(SysUiStateControllerImpl sysUiStateControllerImpl) {
        this.sysUiStateController = sysUiStateControllerImpl;
        QsExpandedOverlayMenuPolicy$listener$1 qsExpandedOverlayMenuPolicy$listener$1 = new QsExpandedOverlayMenuPolicy$listener$1();
        qsExpandedOverlayMenuPolicy$listener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listener = qsExpandedOverlayMenuPolicy$listener$1;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return overlayMenuSessionContext.getTrack() == OverlayMenuTrack.CUSTOM;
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
        this.sysUiStateController.addListener(this.listener);
        this.listening = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            this.sysUiStateController.removeListener(this.listener);
            this.sink = null;
            this.listening = false;
        }
    }
}
