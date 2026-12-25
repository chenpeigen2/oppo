package com.android.systemui.deviceentry.shared.model;

import com.oplus.keyguard.utils.KeyguardUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DeviceUnlockSource {
    public final boolean dismissesLockscreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BouncerInput extends DeviceUnlockSource {
        public static final BouncerInput INSTANCE = new BouncerInput(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof BouncerInput);
        }

        public final int hashCode() {
            return 2089338940;
        }

        public String toString() {
            return "BouncerInput";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FaceWithBypassOrUnlockIntent extends DeviceUnlockSource {
        public static final FaceWithBypassOrUnlockIntent INSTANCE = new FaceWithBypassOrUnlockIntent(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof FaceWithBypassOrUnlockIntent);
        }

        public final int hashCode() {
            return -1349557718;
        }

        public String toString() {
            return "FaceWithBypassOrUnlockIntent";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FaceWithoutBypass extends DeviceUnlockSource {
        public static final FaceWithoutBypass INSTANCE = new FaceWithoutBypass(false);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof FaceWithoutBypass);
        }

        public final int hashCode() {
            return 975857847;
        }

        public String toString() {
            return "FaceWithoutBypass";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Fingerprint extends DeviceUnlockSource {
        public static final Fingerprint INSTANCE = new Fingerprint(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Fingerprint);
        }

        public final int hashCode() {
            return -1818240984;
        }

        public String toString() {
            return KeyguardUtils.UNLOCK_BY_FP;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SecureLockDeviceTwoFactorAuth extends DeviceUnlockSource {
        public static final SecureLockDeviceTwoFactorAuth INSTANCE = new SecureLockDeviceTwoFactorAuth(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SecureLockDeviceTwoFactorAuth);
        }

        public final int hashCode() {
            return 579885551;
        }

        public String toString() {
            return "SecureLockDeviceTwoFactorAuth";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TrustAgent extends DeviceUnlockSource {
        public static final TrustAgent INSTANCE = new TrustAgent(false);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TrustAgent);
        }

        public final int hashCode() {
            return -1523751991;
        }

        public String toString() {
            return "TrustAgent";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnlockedPowerButtonGesture extends DeviceUnlockSource {
        public static final UnlockedPowerButtonGesture INSTANCE = new UnlockedPowerButtonGesture(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof UnlockedPowerButtonGesture);
        }

        public final int hashCode() {
            return -541516495;
        }

        public String toString() {
            return "UnlockedPowerButtonGesture";
        }
    }

    public DeviceUnlockSource(boolean z) {
        this.dismissesLockscreen = z;
    }

    public final boolean getDismissesLockscreen() {
        return this.dismissesLockscreen;
    }
}
