package com.android.systemui.qrcodescanner.controller;

import android.provider.DeviceConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QRCodeScannerController$$ExternalSyntheticLambda3 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ QRCodeScannerController f$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        QRCodeScannerController qRCodeScannerController = this.f$0;
        qRCodeScannerController.getClass();
        if ("systemui".equals(properties.getNamespace()) && properties.getKeyset().contains("default_qr_code_scanner")) {
            qRCodeScannerController.updateQRCodeScannerActivityDetails();
            qRCodeScannerController.updateQRCodeScannerPreferenceDetails(true);
        }
    }
}
