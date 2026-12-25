package com.android.systemui.qrcodescanner.controller;

import android.database.ContentObserver;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QRCodeScannerController$$ExternalSyntheticLambda4 implements BiConsumer {
    public /* synthetic */ QRCodeScannerController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.mSecureSettings.unregisterContentObserverSync((ContentObserver) obj2);
    }
}
