package com.oplus.systemui.statusbar.phone;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardNearbyUnlockControllerImpl$performNearbyUnlockKeyguard$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ KeyguardNearbyUnlockControllerImpl f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ byte[] f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyguardNearbyUnlockControllerImpl keyguardNearbyUnlockControllerImpl = this.f$0;
        long j = this.f$1;
        byte[] bArr = this.f$2;
        if (((Boolean) obj).booleanValue()) {
            KeyguardNearbyUnlockControllerImpl.access$checkPswToken(keyguardNearbyUnlockControllerImpl, j, bArr, new KeyguardNearbyUnlockControllerImpl$performNearbyUnlockKeyguard$1$1$1(1, keyguardNearbyUnlockControllerImpl, KeyguardNearbyUnlockControllerImpl.class, "performNearbyUnlockKeyguardInner", "performNearbyUnlockKeyguardInner(Z)V", 0));
        } else {
            KeyguardNearbyUnlockControllerImpl.access$performNearbyUnlockKeyguardInner(keyguardNearbyUnlockControllerImpl, false);
        }
        return Unit.INSTANCE;
    }
}
