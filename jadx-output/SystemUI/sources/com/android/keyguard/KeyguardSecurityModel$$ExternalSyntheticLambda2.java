package com.android.keyguard;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityModel$$ExternalSyntheticLambda2 implements Supplier {
    public /* synthetic */ KeyguardSecurityModel f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        KeyguardSecurityModel keyguardSecurityModel = this.f$0;
        return Integer.valueOf(keyguardSecurityModel.mLockPatternUtils.getCredentialTypeForUser(this.f$1));
    }
}
