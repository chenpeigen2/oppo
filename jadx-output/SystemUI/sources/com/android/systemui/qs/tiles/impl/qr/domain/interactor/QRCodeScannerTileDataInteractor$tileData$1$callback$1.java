package com.android.systemui.qs.tiles.impl.qr.domain.interactor;

import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QRCodeScannerTileDataInteractor$tileData$1$callback$1 implements QRCodeScannerController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ QRCodeScannerTileDataInteractor this$0;

    @Override // com.android.systemui.qrcodescanner.controller.QRCodeScannerController.Callback
    public final void onQRCodeScannerActivityChanged() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(QRCodeScannerTileDataInteractor.access$generateModel(this.this$0));
    }
}
