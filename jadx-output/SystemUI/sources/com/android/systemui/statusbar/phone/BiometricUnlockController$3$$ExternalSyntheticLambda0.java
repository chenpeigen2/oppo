package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.BiometricUnlockController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BiometricUnlockController$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BiometricUnlockController.AnonymousClass3 f$0;
    public /* synthetic */ BiometricUnlockController.PendingAuthenticated f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BiometricUnlockController.AnonymousClass3 anonymousClass3 = this.f$0;
        BiometricUnlockController.PendingAuthenticated pendingAuthenticated = this.f$1;
        BiometricUnlockController.this.onBiometricAuthenticated(pendingAuthenticated.userId, pendingAuthenticated.biometricSourceType, pendingAuthenticated.isStrongBiometric);
    }
}
