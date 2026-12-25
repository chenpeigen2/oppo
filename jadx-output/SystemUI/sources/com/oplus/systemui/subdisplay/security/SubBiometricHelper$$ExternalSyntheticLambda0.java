package com.oplus.systemui.subdisplay.security;

import com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SubBiometricHelper$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ SubKeyguardStateCallback f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((WeakReference) obj).get() == this.f$0;
    }
}
