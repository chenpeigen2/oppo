package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 implements QRCodeScannerController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusQrCodeScannerKeyguardQuickAffordanceConfig this$0;

    @Override // com.android.systemui.qrcodescanner.controller.QRCodeScannerController.Callback
    public final void onQRCodeScannerActivityChanged() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, OplusQrCodeScannerKeyguardQuickAffordanceConfig.access$state(this.this$0), "OplusQrCodeScannerKeyguardQuickAffordanceConfig", "updated state");
    }

    @Override // com.android.systemui.qrcodescanner.controller.QRCodeScannerController.Callback
    public final void onQRCodeScannerPreferenceChanged() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, OplusQrCodeScannerKeyguardQuickAffordanceConfig.access$state(this.this$0), "OplusQrCodeScannerKeyguardQuickAffordanceConfig", "updated state");
    }
}
