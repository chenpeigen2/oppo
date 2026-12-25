package com.android.systemui.keyguard.util;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IndicationHelper {
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricSourceType.values().length];
            try {
                iArr[BiometricSourceType.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometricSourceType.FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public IndicationHelper(KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
    }

    public final KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return this.keyguardUpdateMonitor;
    }

    public final boolean shouldSuppressErrorMsg(BiometricSourceType biometricSourceType, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[biometricSourceType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return false;
            }
            if ((this.keyguardUpdateMonitor.isUnlockingWithBiometricAllowed() || i == 7 || i == 9) && i != 5 && i != 2) {
                return false;
            }
        } else if ((this.keyguardUpdateMonitor.isUnlockingWithBiometricAllowed() || i == 7 || i == 9) && i != 5 && i != 10 && i != 19) {
            return false;
        }
        return true;
    }
}
