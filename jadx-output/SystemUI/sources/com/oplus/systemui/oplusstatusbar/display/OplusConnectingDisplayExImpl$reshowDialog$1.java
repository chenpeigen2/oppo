package com.oplus.systemui.oplusstatusbar.display;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusConnectingDisplayExImpl$reshowDialog$1 implements Runnable {
    public /* synthetic */ OplusConnectingDisplayExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.clearData = false;
        this.this$0.hideDialog();
        try {
            OplusConnectingDisplayExImpl oplusConnectingDisplayExImpl = this.this$0;
            oplusConnectingDisplayExImpl.showDialog(oplusConnectingDisplayExImpl.currentPendingDisplay, this.this$0.isDesktopModeSupported, this.this$0.isInKioskMode, this.this$0.connectingExCallback);
        } finally {
            this.this$0.clearData = true;
        }
    }
}
