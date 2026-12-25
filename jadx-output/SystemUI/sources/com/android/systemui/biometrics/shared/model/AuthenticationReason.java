package com.android.systemui.biometrics.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AuthenticationReason {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class BiometricPromptAuthentication implements AuthenticationReason {
        public static final BiometricPromptAuthentication INSTANCE = new BiometricPromptAuthentication();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof BiometricPromptAuthentication);
        }

        public final int hashCode() {
            return -1668294596;
        }

        public String toString() {
            return "BiometricPromptAuthentication";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DeviceEntryAuthentication implements AuthenticationReason {
        public static final DeviceEntryAuthentication INSTANCE = new DeviceEntryAuthentication();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DeviceEntryAuthentication);
        }

        public final int hashCode() {
            return 268387260;
        }

        public String toString() {
            return "DeviceEntryAuthentication";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotRunning implements AuthenticationReason {
        public static final NotRunning INSTANCE = new NotRunning();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NotRunning);
        }

        public final int hashCode() {
            return 1553231364;
        }

        public String toString() {
            return "NotRunning";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OtherAuthentication implements AuthenticationReason {
        public static final OtherAuthentication INSTANCE = new OtherAuthentication();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof OtherAuthentication);
        }

        public final int hashCode() {
            return 1596116496;
        }

        public String toString() {
            return "OtherAuthentication";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SettingsAuthentication implements AuthenticationReason {
        private final SettingsOperations settingsOperation;

        public SettingsAuthentication(SettingsOperations settingsOperations) {
            this.settingsOperation = settingsOperations;
        }

        public final SettingsOperations component1() {
            return this.settingsOperation;
        }

        public final SettingsAuthentication copy(SettingsOperations settingsOperations) {
            return new SettingsAuthentication(settingsOperations);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SettingsAuthentication) && this.settingsOperation == ((SettingsAuthentication) obj).settingsOperation;
        }

        public final SettingsOperations getSettingsOperation() {
            return this.settingsOperation;
        }

        public final int hashCode() {
            return this.settingsOperation.hashCode();
        }

        public String toString() {
            return "SettingsAuthentication(settingsOperation=" + this.settingsOperation + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SettingsOperations {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SettingsOperations[] $VALUES;
        public static final SettingsOperations ENROLL_ENROLLING;
        public static final SettingsOperations ENROLL_FIND_SENSOR;
        public static final SettingsOperations OTHER;

        static {
            SettingsOperations settingsOperations = new SettingsOperations("ENROLL_ENROLLING", 0);
            ENROLL_ENROLLING = settingsOperations;
            SettingsOperations settingsOperations2 = new SettingsOperations("ENROLL_FIND_SENSOR", 1);
            ENROLL_FIND_SENSOR = settingsOperations2;
            SettingsOperations settingsOperations3 = new SettingsOperations("OTHER", 2);
            OTHER = settingsOperations3;
            SettingsOperations[] settingsOperationsArr = {settingsOperations, settingsOperations2, settingsOperations3};
            $VALUES = settingsOperationsArr;
            $ENTRIES = EnumEntriesKt.enumEntries(settingsOperationsArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SettingsOperations valueOf(String str) {
            return (SettingsOperations) Enum.valueOf(SettingsOperations.class, str);
        }

        public static SettingsOperations[] values() {
            return (SettingsOperations[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Unknown implements AuthenticationReason {
        public static final Unknown INSTANCE = new Unknown();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        public final int hashCode() {
            return 367281330;
        }

        public String toString() {
            return "Unknown";
        }
    }
}
