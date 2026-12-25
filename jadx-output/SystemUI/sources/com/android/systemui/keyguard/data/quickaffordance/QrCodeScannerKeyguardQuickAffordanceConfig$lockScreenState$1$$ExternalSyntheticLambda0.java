package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QrCodeScannerKeyguardQuickAffordanceConfig f$0;
    public /* synthetic */ QrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QrCodeScannerKeyguardQuickAffordanceConfig qrCodeScannerKeyguardQuickAffordanceConfig = this.f$0;
        QrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 qrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 = this.f$1;
        qrCodeScannerKeyguardQuickAffordanceConfig.controller.unregisterQRCodeScannerChangeObservers(0, 1);
        qrCodeScannerKeyguardQuickAffordanceConfig.controller.removeCallback((QRCodeScannerController.Callback) qrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1);
        return Unit.INSTANCE;
    }
}
