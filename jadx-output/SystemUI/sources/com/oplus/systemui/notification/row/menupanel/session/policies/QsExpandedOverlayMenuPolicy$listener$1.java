package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.view.View;
import com.android.systemui.plugins.statusbar.SysUiStateController;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QsExpandedOverlayMenuPolicy$listener$1 implements SysUiStateController.ISysUiStateListener {
    public /* synthetic */ QsExpandedOverlayMenuPolicy this$0;

    @Override // com.android.systemui.plugins.statusbar.SysUiStateController.ISysUiStateListener
    public final void onPanelExpandedChanged(boolean z, View view) {
        OverlayMenuInterruptSink overlayMenuInterruptSink;
        QsExpandedOverlayMenuPolicy qsExpandedOverlayMenuPolicy = this.this$0;
        if (!z || (overlayMenuInterruptSink = qsExpandedOverlayMenuPolicy.sink) == null) {
            return;
        }
        ((OverlayMenuSessionController$startWatching$sink$1) overlayMenuInterruptSink).interrupt(qsExpandedOverlayMenuPolicy.getId());
    }
}
