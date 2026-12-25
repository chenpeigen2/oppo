package com.android.systemui.biometrics.domain.interactor;

import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class FingerprintPropertyInteractor$sensorInfo$3 extends AdaptedFunctionReference implements Function3 {
    public static final FingerprintPropertyInteractor$sensorInfo$3 INSTANCE = new FingerprintPropertyInteractor$sensorInfo$3();

    public FingerprintPropertyInteractor$sensorInfo$3() {
        super(3, FingerprintSensorInfo.class, "<init>", "<init>(Lcom/android/systemui/biometrics/shared/model/FingerprintSensorType;Lcom/android/systemui/biometrics/shared/model/SensorStrength;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new FingerprintSensorInfo((FingerprintSensorType) obj, (SensorStrength) obj2);
    }
}
