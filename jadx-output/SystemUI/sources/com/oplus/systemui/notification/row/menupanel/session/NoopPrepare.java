package com.oplus.systemui.notification.row.menupanel.session;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NoopPrepare implements OverlayMenuPrepare {
    public static final NoopPrepare INSTANCE = new NoopPrepare();

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        overlayMenuPrepareCallback.onReady();
    }
}
