package com.android.keyguard;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Handler;
import android.os.PowerManager;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import dagger.Lazy;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActiveUnlockConfig implements Dumpable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ActiveUnlockConfig";
    private final ContentResolver contentResolver;
    private final Handler handler;
    private final Lazy keyguardUpdateMonitor;
    public boolean requestActiveUnlockOnBioFail;
    public boolean requestActiveUnlockOnUnlockIntent;
    public boolean requestActiveUnlockOnUnlockIntentLegacy;
    public boolean requestActiveUnlockOnWakeup;
    private final SecureSettings secureSettings;
    private final SelectedUserInteractor selectedUserInteractor;
    private final ActiveUnlockConfig$settingsObserver$1 settingsObserver;
    private Set<Integer> faceErrorsToTriggerBiometricFailOn = new LinkedHashSet();
    private Set<Integer> faceAcquireInfoToTriggerBiometricFailOn = new LinkedHashSet();
    private Set<Integer> onUnlockIntentWhenBiometricEnrolled = new LinkedHashSet();
    private Set<Integer> wakeupsConsideredUnlockIntents = new LinkedHashSet();
    private Set<Integer> wakeupsToForceDismissKeyguard = new LinkedHashSet();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ActiveUnlockRequestOrigin {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActiveUnlockRequestOrigin[] $VALUES;
        public static final ActiveUnlockRequestOrigin ASSISTANT;
        public static final ActiveUnlockRequestOrigin BIOMETRIC_FAIL;
        public static final ActiveUnlockRequestOrigin UNLOCK_INTENT;
        public static final ActiveUnlockRequestOrigin UNLOCK_INTENT_LEGACY;
        public static final ActiveUnlockRequestOrigin WAKE;

        static {
            ActiveUnlockRequestOrigin activeUnlockRequestOrigin = new ActiveUnlockRequestOrigin("WAKE", 0);
            WAKE = activeUnlockRequestOrigin;
            ActiveUnlockRequestOrigin activeUnlockRequestOrigin2 = new ActiveUnlockRequestOrigin("UNLOCK_INTENT", 1);
            UNLOCK_INTENT = activeUnlockRequestOrigin2;
            ActiveUnlockRequestOrigin activeUnlockRequestOrigin3 = new ActiveUnlockRequestOrigin("BIOMETRIC_FAIL", 2);
            BIOMETRIC_FAIL = activeUnlockRequestOrigin3;
            ActiveUnlockRequestOrigin activeUnlockRequestOrigin4 = new ActiveUnlockRequestOrigin("ASSISTANT", 3);
            ASSISTANT = activeUnlockRequestOrigin4;
            ActiveUnlockRequestOrigin activeUnlockRequestOrigin5 = new ActiveUnlockRequestOrigin("UNLOCK_INTENT_LEGACY", 4);
            UNLOCK_INTENT_LEGACY = activeUnlockRequestOrigin5;
            ActiveUnlockRequestOrigin[] activeUnlockRequestOriginArr = {activeUnlockRequestOrigin, activeUnlockRequestOrigin2, activeUnlockRequestOrigin3, activeUnlockRequestOrigin4, activeUnlockRequestOrigin5};
            $VALUES = activeUnlockRequestOriginArr;
            $ENTRIES = EnumEntriesKt.enumEntries(activeUnlockRequestOriginArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ActiveUnlockRequestOrigin valueOf(String str) {
            return (ActiveUnlockRequestOrigin) Enum.valueOf(ActiveUnlockRequestOrigin.class, str);
        }

        public static ActiveUnlockRequestOrigin[] values() {
            return (ActiveUnlockRequestOrigin[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BiometricType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BiometricType[] $VALUES;
        public static final BiometricType ANY_FACE;
        public static final BiometricType ANY_FINGERPRINT;
        public static final BiometricType NONE;
        public static final BiometricType UNDER_DISPLAY_FINGERPRINT;
        private final int intValue;

        static {
            BiometricType biometricType = new BiometricType("NONE", 0, 0);
            NONE = biometricType;
            BiometricType biometricType2 = new BiometricType("ANY_FACE", 1, 1);
            ANY_FACE = biometricType2;
            BiometricType biometricType3 = new BiometricType("ANY_FINGERPRINT", 2, 2);
            ANY_FINGERPRINT = biometricType3;
            BiometricType biometricType4 = new BiometricType("UNDER_DISPLAY_FINGERPRINT", 3, 3);
            UNDER_DISPLAY_FINGERPRINT = biometricType4;
            BiometricType[] biometricTypeArr = {biometricType, biometricType2, biometricType3, biometricType4};
            $VALUES = biometricTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(biometricTypeArr);
        }

        public BiometricType(String str, int i, int i2) {
            this.intValue = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static BiometricType valueOf(String str) {
            return (BiometricType) Enum.valueOf(BiometricType.class, str);
        }

        public static BiometricType[] values() {
            return (BiometricType[]) $VALUES.clone();
        }

        public final int getIntValue() {
            return this.intValue;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public ActiveUnlockConfig(Handler handler, SecureSettings secureSettings, ContentResolver contentResolver, SelectedUserInteractor selectedUserInteractor, Lazy lazy, DumpManager dumpManager) {
        this.handler = handler;
        this.secureSettings = secureSettings;
        this.contentResolver = contentResolver;
        this.selectedUserInteractor = selectedUserInteractor;
        this.keyguardUpdateMonitor = lazy;
        ActiveUnlockConfig$settingsObserver$1 activeUnlockConfig$settingsObserver$1 = new ActiveUnlockConfig$settingsObserver$1(this, handler);
        this.settingsObserver = activeUnlockConfig$settingsObserver$1;
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Uri[]{activeUnlockConfig$settingsObserver$1.wakeUri, activeUnlockConfig$settingsObserver$1.unlockIntentUri, activeUnlockConfig$settingsObserver$1.bioFailUri, activeUnlockConfig$settingsObserver$1.faceErrorsUri, activeUnlockConfig$settingsObserver$1.faceAcquireInfoUri, activeUnlockConfig$settingsObserver$1.unlockIntentWhenBiometricEnrolledUri, activeUnlockConfig$settingsObserver$1.wakeupsConsideredUnlockIntentsUri, activeUnlockConfig$settingsObserver$1.wakeupsToForceDismissKeyguardUri}).iterator();
        while (it.hasNext()) {
            activeUnlockConfig$settingsObserver$1.this$0.contentResolver.registerContentObserver((Uri) it.next(), false, activeUnlockConfig$settingsObserver$1, -1);
        }
        activeUnlockConfig$settingsObserver$1.onChange(true, new ArrayList(), 0, activeUnlockConfig$settingsObserver$1.this$0.selectedUserInteractor.getSelectedUserId());
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        String strName;
        printWriter.println("Settings:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "   requestActiveUnlockOnWakeup=", this.requestActiveUnlockOnWakeup);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "   requestActiveUnlockOnUnlockIntentLegacy=", this.requestActiveUnlockOnUnlockIntentLegacy);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "   requestActiveUnlockOnUnlockIntent=", this.requestActiveUnlockOnUnlockIntent);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "   requestActiveUnlockOnBioFail=", this.requestActiveUnlockOnBioFail);
        Set<Integer> set = this.onUnlockIntentWhenBiometricEnrolled;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            BiometricType[] biometricTypeArrValues = BiometricType.values();
            int length = biometricTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    strName = "UNKNOWN";
                    break;
                }
                BiometricType biometricType = biometricTypeArrValues[i];
                if (biometricType.getIntValue() == iIntValue) {
                    strName = biometricType.name();
                    break;
                }
                i++;
            }
            arrayList.add(strName);
        }
        printWriter.println("   requestActiveUnlockOnUnlockIntentWhenBiometricEnrolled=" + arrayList);
        printWriter.println("   requestActiveUnlockOnFaceError=" + this.faceErrorsToTriggerBiometricFailOn);
        printWriter.println("   requestActiveUnlockOnFaceAcquireInfo=" + this.faceAcquireInfoToTriggerBiometricFailOn);
        Set<Integer> set2 = this.wakeupsConsideredUnlockIntents;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator<T> it2 = set2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(PowerManager.wakeReasonToString(((Number) it2.next()).intValue()));
        }
        printWriter.println("   activeUnlockWakeupsConsideredUnlockIntents=" + arrayList2);
        Set<Integer> set3 = this.wakeupsToForceDismissKeyguard;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
        Iterator<T> it3 = set3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(PowerManager.wakeReasonToString(((Number) it3.next()).intValue()));
        }
        printWriter.println("   activeUnlockFromWakeupsToAlwaysDismissKeyguard=" + arrayList3);
        printWriter.println("Current state:");
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get();
        printWriter.println("   shouldRequestActiveUnlockOnUnlockIntentFromBiometricEnrollment=" + shouldRequestActiveUnlockOnUnlockIntentFromBiometricEnrollment());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "   isFaceEnabledAndEnrolled=", keyguardUpdateMonitor.isFaceEnabledAndEnrolled());
        printWriter.println("   fpUnlockPossible=" + keyguardUpdateMonitor.isUnlockWithFingerprintPossible(this.selectedUserInteractor.getSelectedUserId()));
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "   udfpsEnrolled=", keyguardUpdateMonitor.isUdfpsEnrolled());
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0053 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldAllowActiveUnlockFromOrigin(com.android.keyguard.ActiveUnlockConfig.ActiveUnlockRequestOrigin r4) {
        /*
            r3 = this;
            int r4 = r4.ordinal()
            if (r4 == 0) goto L54
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L3f
            r2 = 2
            if (r4 == r2) goto L2e
            r2 = 3
            if (r4 == r2) goto L1b
            r0 = 4
            if (r4 != r0) goto L16
            boolean r3 = r3.requestActiveUnlockOnUnlockIntentLegacy
            return r3
        L16:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            r3 = 0
            return r3
        L1b:
            boolean r4 = r3.requestActiveUnlockOnWakeup
            if (r4 != 0) goto L2d
            boolean r4 = r3.requestActiveUnlockOnUnlockIntent
            if (r4 != 0) goto L2d
            boolean r4 = r3.requestActiveUnlockOnBioFail
            if (r4 != 0) goto L2d
            boolean r3 = r3.requestActiveUnlockOnUnlockIntentLegacy
            if (r3 == 0) goto L2c
            goto L2d
        L2c:
            return r0
        L2d:
            return r1
        L2e:
            boolean r4 = r3.requestActiveUnlockOnBioFail
            if (r4 != 0) goto L53
            boolean r4 = r3.requestActiveUnlockOnUnlockIntentLegacy
            if (r4 != 0) goto L53
            boolean r4 = r3.requestActiveUnlockOnUnlockIntent
            if (r4 != 0) goto L53
            boolean r3 = r3.requestActiveUnlockOnWakeup
            if (r3 == 0) goto L52
            goto L53
        L3f:
            boolean r4 = r3.requestActiveUnlockOnUnlockIntent
            if (r4 != 0) goto L53
            boolean r4 = r3.requestActiveUnlockOnUnlockIntentLegacy
            if (r4 != 0) goto L53
            boolean r4 = r3.requestActiveUnlockOnWakeup
            if (r4 != 0) goto L53
            boolean r3 = r3.shouldRequestActiveUnlockOnUnlockIntentFromBiometricEnrollment()
            if (r3 == 0) goto L52
            goto L53
        L52:
            return r0
        L53:
            return r1
        L54:
            boolean r3 = r3.requestActiveUnlockOnWakeup
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.ActiveUnlockConfig.shouldAllowActiveUnlockFromOrigin(com.android.keyguard.ActiveUnlockConfig$ActiveUnlockRequestOrigin):boolean");
    }

    public final boolean shouldRequestActiveUnlockOnFaceAcquireInfo(int i) {
        return this.faceAcquireInfoToTriggerBiometricFailOn.contains(Integer.valueOf(i));
    }

    public final boolean shouldRequestActiveUnlockOnFaceError(int i) {
        return this.faceErrorsToTriggerBiometricFailOn.contains(Integer.valueOf(i));
    }

    public final boolean shouldRequestActiveUnlockOnUnlockIntentFromBiometricEnrollment() {
        if (!this.requestActiveUnlockOnBioFail) {
            return false;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get();
        boolean zIsFaceEnabledAndEnrolled = keyguardUpdateMonitor.isFaceEnabledAndEnrolled();
        boolean zIsUnlockWithFingerprintPossible = keyguardUpdateMonitor.isUnlockWithFingerprintPossible(this.selectedUserInteractor.getSelectedUserId());
        boolean zIsUdfpsEnrolled = keyguardUpdateMonitor.isUdfpsEnrolled();
        if (!zIsFaceEnabledAndEnrolled && !zIsUnlockWithFingerprintPossible) {
            return this.onUnlockIntentWhenBiometricEnrolled.contains(Integer.valueOf(BiometricType.NONE.getIntValue()));
        }
        if (!zIsFaceEnabledAndEnrolled && zIsUnlockWithFingerprintPossible) {
            if (this.onUnlockIntentWhenBiometricEnrolled.contains(Integer.valueOf(BiometricType.ANY_FINGERPRINT.getIntValue()))) {
                return true;
            }
            return zIsUdfpsEnrolled && this.onUnlockIntentWhenBiometricEnrolled.contains(Integer.valueOf(BiometricType.UNDER_DISPLAY_FINGERPRINT.getIntValue()));
        }
        if (zIsUnlockWithFingerprintPossible || !zIsFaceEnabledAndEnrolled) {
            return false;
        }
        return this.onUnlockIntentWhenBiometricEnrolled.contains(Integer.valueOf(BiometricType.ANY_FACE.getIntValue()));
    }
}
