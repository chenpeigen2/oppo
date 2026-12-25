package com.android.systemui.securelockdevice.domain.interactor;

import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class SecureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1 extends AdaptedFunctionReference implements Function5 {
    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ((SecureLockDeviceInteractor) this.receiver).getClass();
        return SecureLockDeviceInteractor.getBiometricModalities(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (FingerprintSensorInfo) obj3, (FaceSensorInfo) obj4);
    }
}
