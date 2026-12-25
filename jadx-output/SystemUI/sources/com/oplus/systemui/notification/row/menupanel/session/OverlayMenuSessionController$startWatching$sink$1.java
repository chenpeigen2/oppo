package com.oplus.systemui.notification.row.menupanel.session;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuSessionController$startWatching$sink$1 implements OverlayMenuInterruptSink {
    public /* synthetic */ OverlayMenuSessionController this$0;

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink
    public final void interrupt(String str) {
        this.this$0.requestHide(str, false, null);
    }
}
