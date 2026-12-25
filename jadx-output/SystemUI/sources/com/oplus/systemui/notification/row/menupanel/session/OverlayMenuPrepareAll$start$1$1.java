package com.oplus.systemui.notification.row.menupanel.session;

import android.os.Handler;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPrepareAll$start$1$1 implements OverlayMenuPrepareCallback {
    public /* synthetic */ OverlayMenuPrepareCallback $callback;
    public /* synthetic */ OverlayMenuPrepareAll this$0;

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareCallback
    public final void onFailed(String str) {
        OverlayMenuPrepareAll overlayMenuPrepareAll = this.this$0;
        Handler handler = overlayMenuPrepareAll.mainHandler;
        OverlayMenuPrepareCallback overlayMenuPrepareCallback = this.$callback;
        OverlayMenuPrepareAll$start$1$1$onFailed$1 overlayMenuPrepareAll$start$1$1$onFailed$1 = new OverlayMenuPrepareAll$start$1$1$onFailed$1();
        overlayMenuPrepareAll$start$1$1$onFailed$1.this$0 = overlayMenuPrepareAll;
        overlayMenuPrepareAll$start$1$1$onFailed$1.$callback = overlayMenuPrepareCallback;
        overlayMenuPrepareAll$start$1$1$onFailed$1.$reason = str;
        VarHandle.storeStoreFence();
        handler.post(overlayMenuPrepareAll$start$1$1$onFailed$1);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareCallback
    public final void onReady() {
        OverlayMenuPrepareAll overlayMenuPrepareAll = this.this$0;
        Handler handler = overlayMenuPrepareAll.mainHandler;
        OverlayMenuPrepareCallback overlayMenuPrepareCallback = this.$callback;
        OverlayMenuPrepareAll$start$1$1$onReady$1 overlayMenuPrepareAll$start$1$1$onReady$1 = new OverlayMenuPrepareAll$start$1$1$onReady$1();
        overlayMenuPrepareAll$start$1$1$onReady$1.this$0 = overlayMenuPrepareAll;
        overlayMenuPrepareAll$start$1$1$onReady$1.$callback = overlayMenuPrepareCallback;
        VarHandle.storeStoreFence();
        handler.post(overlayMenuPrepareAll$start$1$1$onReady$1);
    }
}
