package com.oplus.systemui.notification.row.menupanel.session;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuSessionController$createPrepareCallback$1 implements OverlayMenuPrepareCallback {
    public /* synthetic */ int $generation;
    public /* synthetic */ OverlayMenuSessionRequest $request;
    public /* synthetic */ OverlayMenuSessionController this$0;

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareCallback
    public final void onFailed(String str) {
        OverlayMenuSessionController.access$onPrepareFailed(this.this$0, this.$request, this.$generation, str);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareCallback
    public final void onReady() {
        OverlayMenuSessionController.access$onPrepareReady(this.this$0, this.$request, this.$generation);
    }
}
