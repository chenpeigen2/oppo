package com.oplus.systemui.biometrics.finger.sidefps;

import android.hardware.biometrics.SensorLocationInternal;
import android.os.SystemProperties;
import com.android.systemui.biometrics.OplusSideFpsControllerEx;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSideFpsControllerExImpl extends OplusSideFpsControllerEx {
    public static final Companion Companion = new Companion();
    private static final String SFPS_SENSOR_HEIGHT_Y = "persist.vendor.fingerprint.side_fp.size";
    private static final String SFPS_SENSOR_LOCATION_Y = "persist.vendor.fingerprint.side_fp.location";
    private final Lazy fpSensorLocationY$delegate;
    private final Lazy fpSensorSize$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusSideFpsControllerExImpl() {
        final int i = 0;
        this.fpSensorLocationY$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.biometrics.finger.sidefps.OplusSideFpsControllerExImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return SystemProperties.get("persist.vendor.fingerprint.side_fp.location");
                    default:
                        return SystemProperties.get("persist.vendor.fingerprint.side_fp.size");
                }
            }
        });
        final int i2 = 1;
        this.fpSensorSize$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.biometrics.finger.sidefps.OplusSideFpsControllerExImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return SystemProperties.get("persist.vendor.fingerprint.side_fp.location");
                    default:
                        return SystemProperties.get("persist.vendor.fingerprint.side_fp.size");
                }
            }
        });
    }

    private final String getFpSensorLocationY() {
        return (String) this.fpSensorLocationY$delegate.getValue();
    }

    private final String getFpSensorSize() {
        return (String) this.fpSensorSize$delegate.getValue();
    }

    @Override // com.android.systemui.biometrics.OplusSideFpsControllerEx
    public SensorLocationInternal getOverlayOffsets(SensorLocationInternal sensorLocationInternal) {
        return new SensorLocationInternal(sensorLocationInternal.displayId, sensorLocationInternal.sensorLocationX, getFpSensorLocationY().length() == 0 ? sensorLocationInternal.sensorLocationY : Integer.parseInt(getFpSensorLocationY()), getFpSensorSize().length() == 0 ? sensorLocationInternal.sensorRadius : Integer.parseInt(getFpSensorSize()) / 2);
    }
}
