package com.android.systemui.biometrics.shared.model;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PromptKind {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Biometric implements PromptKind {
        private final BiometricModalities activeModalities;
        private final PaneType paneType;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PaneType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ PaneType[] $VALUES;
            public static final PaneType ONE_PANE_LARGE_SCREEN_LANDSCAPE;
            public static final PaneType ONE_PANE_NO_SENSOR_LANDSCAPE;
            public static final PaneType ONE_PANE_PORTRAIT;
            public static final PaneType TWO_PANE_LANDSCAPE;

            static {
                PaneType paneType = new PaneType("TWO_PANE_LANDSCAPE", 0);
                TWO_PANE_LANDSCAPE = paneType;
                PaneType paneType2 = new PaneType("ONE_PANE_PORTRAIT", 1);
                ONE_PANE_PORTRAIT = paneType2;
                PaneType paneType3 = new PaneType("ONE_PANE_NO_SENSOR_LANDSCAPE", 2);
                ONE_PANE_NO_SENSOR_LANDSCAPE = paneType3;
                PaneType paneType4 = new PaneType("ONE_PANE_LARGE_SCREEN_LANDSCAPE", 3);
                ONE_PANE_LARGE_SCREEN_LANDSCAPE = paneType4;
                PaneType[] paneTypeArr = {paneType, paneType2, paneType3, paneType4};
                $VALUES = paneTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(paneTypeArr);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static PaneType valueOf(String str) {
                return (PaneType) Enum.valueOf(PaneType.class, str);
            }

            public static PaneType[] values() {
                return (PaneType[]) $VALUES.clone();
            }
        }

        public Biometric(BiometricModalities biometricModalities, PaneType paneType) {
            this.activeModalities = biometricModalities;
            this.paneType = paneType;
        }

        @Deprecated
        public static /* synthetic */ void getActiveModalities$annotations() {
        }

        public final BiometricModalities component1() {
            return this.activeModalities;
        }

        public final PaneType component2() {
            return this.paneType;
        }

        public final Biometric copy(BiometricModalities biometricModalities, PaneType paneType) {
            return new Biometric(biometricModalities, paneType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Biometric)) {
                return false;
            }
            Biometric biometric = (Biometric) obj;
            return Intrinsics.areEqual(this.activeModalities, biometric.activeModalities) && this.paneType == biometric.paneType;
        }

        public final BiometricModalities getActiveModalities() {
            return this.activeModalities;
        }

        public final PaneType getPaneType() {
            return this.paneType;
        }

        public final int hashCode() {
            return this.paneType.hashCode() + (this.activeModalities.hashCode() * 31);
        }

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return true;
        }

        public String toString() {
            return "Biometric(activeModalities=" + this.activeModalities + ", paneType=" + this.paneType + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class None implements PromptKind {
        public static final None INSTANCE = new None();

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Password implements PromptKind {
        public static final Password INSTANCE = new Password();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Password);
        }

        public final int hashCode() {
            return 1266244087;
        }

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return false;
        }

        public String toString() {
            return "Password";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Pattern implements PromptKind {
        public static final Pattern INSTANCE = new Pattern();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Pattern);
        }

        public final int hashCode() {
            return 873066676;
        }

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return false;
        }

        public String toString() {
            return "Pattern";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Pin implements PromptKind {
        public static final Pin INSTANCE = new Pin();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Pin);
        }

        public final int hashCode() {
            return -693442375;
        }

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return false;
        }

        public String toString() {
            return "Pin";
        }
    }

    boolean isBiometric();

    default boolean isCredential() {
        return (this instanceof Pin) || (this instanceof Pattern) || (this instanceof Password);
    }

    default boolean isOnePaneNoSensorLandscapeBiometric() {
        Biometric biometric = this instanceof Biometric ? (Biometric) this : null;
        return (biometric != null ? biometric.getPaneType() : null) == Biometric.PaneType.ONE_PANE_NO_SENSOR_LANDSCAPE;
    }
}
