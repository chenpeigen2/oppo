package com.android.systemui.deviceentry.domain.interactor;

import kotlin.Triple;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class DeviceUnlockedInteractor$faceOrFingerprintOrTrustEnabled$3 extends AdaptedFunctionReference implements Function4 {
    public static final DeviceUnlockedInteractor$faceOrFingerprintOrTrustEnabled$3 INSTANCE = new DeviceUnlockedInteractor$faceOrFingerprintOrTrustEnabled$3();

    public DeviceUnlockedInteractor$faceOrFingerprintOrTrustEnabled$3() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return new Triple(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()), Boxing.boxBoolean(((Boolean) obj3).booleanValue()));
    }
}
