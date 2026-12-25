package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.shared.model.ErrorFingerprintAuthenticationStatus;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class BiometricMessageInteractor$fingerprintErrorMessage$4 extends AdaptedFunctionReference implements Function3 {
    public static final BiometricMessageInteractor$fingerprintErrorMessage$4 INSTANCE = new BiometricMessageInteractor$fingerprintErrorMessage$4();

    public BiometricMessageInteractor$fingerprintErrorMessage$4() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new Pair((ErrorFingerprintAuthenticationStatus) obj, Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
    }
}
