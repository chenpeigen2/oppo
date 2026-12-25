package com.android.keyguard;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda8 implements Supplier {
    public /* synthetic */ KeyguardSecurityContainerController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        KeyguardSecurityContainerController keyguardSecurityContainerController = this.f$0;
        return keyguardSecurityContainerController.mSecurityModel.getSecurityMode(keyguardSecurityContainerController.mSelectedUserInteractor.getSelectedUserId());
    }
}
