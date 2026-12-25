package com.android.systemui.qrcodescanner.controller;

import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QRCodeScannerController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((QRCodeScannerController) obj).updateQRCodeScannerActivityDetails();
                break;
            case 1:
                ((QRCodeScannerController) obj).updateQRCodeScannerPreferenceDetails(true);
                break;
            case 2:
                ((QRCodeScannerController) obj).updateQRCodeScannerActivityDetails();
                break;
            default:
                ((QRCodeScannerController.AnonymousClass1) obj).this$0.updateQRCodeScannerPreferenceDetails(false);
                break;
        }
    }
}
