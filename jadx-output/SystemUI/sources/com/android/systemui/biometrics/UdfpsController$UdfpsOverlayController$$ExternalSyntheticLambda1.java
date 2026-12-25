package com.android.systemui.biometrics;

import android.hardware.fingerprint.IUdfpsOverlayControllerCallback;
import com.android.systemui.biometrics.UdfpsController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ UdfpsController.UdfpsOverlayController f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ IUdfpsOverlayControllerCallback f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$showUdfpsOverlay$1(this.f$1, this.f$2, this.f$3);
    }
}
