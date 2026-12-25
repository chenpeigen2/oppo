package com.android.systemui.biometrics;

import android.app.KeyguardManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class AuthController$$ExternalSyntheticLambda0 implements KeyguardManager.KeyguardLockedStateListener {
    public /* synthetic */ AuthController f$0;

    @Override // android.app.KeyguardManager.KeyguardLockedStateListener
    public final void onKeyguardLockedStateChanged(boolean z) {
        AuthController authController = this.f$0;
        if (z) {
            authController.closeDialog(3, "Device lock");
        }
    }
}
