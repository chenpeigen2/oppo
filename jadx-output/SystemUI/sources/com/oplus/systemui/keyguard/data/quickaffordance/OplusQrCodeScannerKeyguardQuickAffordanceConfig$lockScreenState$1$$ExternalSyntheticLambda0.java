package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusQrCodeScannerKeyguardQuickAffordanceConfig f$0;
    public /* synthetic */ OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusQrCodeScannerKeyguardQuickAffordanceConfig oplusQrCodeScannerKeyguardQuickAffordanceConfig = this.f$0;
        OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 = this.f$1;
        ((QRCodeScannerController) oplusQrCodeScannerKeyguardQuickAffordanceConfig.controller.get()).unregisterQRCodeScannerChangeObservers(0, 1);
        ((QRCodeScannerController) oplusQrCodeScannerKeyguardQuickAffordanceConfig.controller.get()).removeCallback((QRCodeScannerController.Callback) oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1);
        return Unit.INSTANCE;
    }
}
