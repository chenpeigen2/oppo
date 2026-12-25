package com.android.systemui.keyguard.shared.model;

import com.android.systemui.deviceentry.shared.model.DeviceUnlockSource;
import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BiometricUnlockModelKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricUnlockSource.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BiometricUnlockSource.Companion companion = BiometricUnlockSource.Companion;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BiometricUnlockMode.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BiometricUnlockMode.Companion companion2 = BiometricUnlockMode.Companion;
                iArr2[4] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                BiometricUnlockMode.Companion companion3 = BiometricUnlockMode.Companion;
                iArr2[5] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                BiometricUnlockMode.Companion companion4 = BiometricUnlockMode.Companion;
                iArr2[7] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                BiometricUnlockMode.Companion companion5 = BiometricUnlockMode.Companion;
                iArr2[8] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                BiometricUnlockMode.Companion companion6 = BiometricUnlockMode.Companion;
                iArr2[2] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                BiometricUnlockMode.Companion companion7 = BiometricUnlockMode.Companion;
                iArr2[9] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                BiometricUnlockMode.Companion companion8 = BiometricUnlockMode.Companion;
                iArr2[3] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                BiometricUnlockMode.Companion companion9 = BiometricUnlockMode.Companion;
                iArr2[1] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                BiometricUnlockMode.Companion companion10 = BiometricUnlockMode.Companion;
                iArr2[6] = 10;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static final DeviceUnlockSource toDeviceUnlockSource(BiometricUnlockModel biometricUnlockModel) {
        switch (biometricUnlockModel.getMode().ordinal()) {
            case 1:
            case 6:
                BiometricUnlockSource source = biometricUnlockModel.getSource();
                if ((source != null ? WhenMappings.$EnumSwitchMapping$0[source.ordinal()] : -1) == 2) {
                    return DeviceUnlockSource.FaceWithoutBypass.INSTANCE;
                }
            case 0:
            case 4:
            case 5:
                return null;
            case 2:
            case 3:
            case 7:
            case 8:
            case 9:
                BiometricUnlockSource source2 = biometricUnlockModel.getSource();
                int i = source2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[source2.ordinal()];
                if (i == -1) {
                    return null;
                }
                if (i == 1) {
                    return DeviceUnlockSource.Fingerprint.INSTANCE;
                }
                if (i == 2) {
                    return DeviceUnlockSource.FaceWithBypassOrUnlockIntent.INSTANCE;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }
}
