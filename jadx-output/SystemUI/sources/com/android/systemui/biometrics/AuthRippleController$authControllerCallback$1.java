package com.android.systemui.biometrics;

import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthRippleController$authControllerCallback$1 implements AuthController.Callback {
    public /* synthetic */ AuthRippleController this$0;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onAllAuthenticatorsRegistered(int i) {
        this.this$0.updateUdfpsDependentParams();
    }

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onUdfpsLocationChanged(UdfpsOverlayParams udfpsOverlayParams) {
        this.this$0.updateUdfpsDependentParams();
    }
}
