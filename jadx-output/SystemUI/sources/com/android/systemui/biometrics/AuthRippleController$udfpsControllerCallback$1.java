package com.android.systemui.biometrics;

import com.android.systemui.biometrics.UdfpsController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthRippleController$udfpsControllerCallback$1 implements UdfpsController.Callback {
    public /* synthetic */ AuthRippleController this$0;

    @Override // com.android.systemui.biometrics.UdfpsController.Callback
    public final void onFingerDown() {
        AuthRippleController authRippleController = this.this$0;
        if (authRippleController.keyguardUpdateMonitor.isFingerprintDetectionRunning()) {
            AuthRippleController.access$showDwellRipple(authRippleController);
        }
    }

    @Override // com.android.systemui.biometrics.UdfpsController.Callback
    public final void onFingerUp() {
        ((AuthRippleView) this.this$0.mView).retractDwellRipple();
    }
}
