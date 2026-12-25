package com.android.keyguard;

import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardBiometricLockoutLogger implements CoreStartable {
    public static final Companion Companion = new Companion();
    public boolean encryptedOrLockdown;
    public boolean faceLockedOut;
    public boolean fingerprintLockedOut;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    private final SelectedUserInteractor selectedUserInteractor;
    private final SessionTracker sessionTracker;
    public boolean timeout;
    private final UiEventLogger uiEventLogger;
    public boolean unattendedUpdate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public final class PrimaryAuthRequiredEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PrimaryAuthRequiredEvent[] $VALUES;
        public static final PrimaryAuthRequiredEvent PRIMARY_AUTH_REQUIRED_ENCRYPTED_OR_LOCKDOWN;
        public static final PrimaryAuthRequiredEvent PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT;
        public static final PrimaryAuthRequiredEvent PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT_RESET;
        public static final PrimaryAuthRequiredEvent PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT;
        public static final PrimaryAuthRequiredEvent PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT_RESET;
        public static final PrimaryAuthRequiredEvent PRIMARY_AUTH_REQUIRED_TIMEOUT;
        public static final PrimaryAuthRequiredEvent PRIMARY_AUTH_REQUIRED_UNATTENDED_UPDATE;
        private final int mId;

        static {
            PrimaryAuthRequiredEvent primaryAuthRequiredEvent = new PrimaryAuthRequiredEvent("PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT", 0, 924);
            PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT = primaryAuthRequiredEvent;
            PrimaryAuthRequiredEvent primaryAuthRequiredEvent2 = new PrimaryAuthRequiredEvent("PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT_RESET", 1, 925);
            PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT_RESET = primaryAuthRequiredEvent2;
            PrimaryAuthRequiredEvent primaryAuthRequiredEvent3 = new PrimaryAuthRequiredEvent("PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT", 2, 926);
            PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT = primaryAuthRequiredEvent3;
            PrimaryAuthRequiredEvent primaryAuthRequiredEvent4 = new PrimaryAuthRequiredEvent("PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT_RESET", 3, 927);
            PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT_RESET = primaryAuthRequiredEvent4;
            PrimaryAuthRequiredEvent primaryAuthRequiredEvent5 = new PrimaryAuthRequiredEvent("PRIMARY_AUTH_REQUIRED_ENCRYPTED_OR_LOCKDOWN", 4, 928);
            PRIMARY_AUTH_REQUIRED_ENCRYPTED_OR_LOCKDOWN = primaryAuthRequiredEvent5;
            PrimaryAuthRequiredEvent primaryAuthRequiredEvent6 = new PrimaryAuthRequiredEvent("PRIMARY_AUTH_REQUIRED_TIMEOUT", 5, 929);
            PRIMARY_AUTH_REQUIRED_TIMEOUT = primaryAuthRequiredEvent6;
            PrimaryAuthRequiredEvent primaryAuthRequiredEvent7 = new PrimaryAuthRequiredEvent("PRIMARY_AUTH_REQUIRED_UNATTENDED_UPDATE", 6, 931);
            PRIMARY_AUTH_REQUIRED_UNATTENDED_UPDATE = primaryAuthRequiredEvent7;
            PrimaryAuthRequiredEvent[] primaryAuthRequiredEventArr = {primaryAuthRequiredEvent, primaryAuthRequiredEvent2, primaryAuthRequiredEvent3, primaryAuthRequiredEvent4, primaryAuthRequiredEvent5, primaryAuthRequiredEvent6, primaryAuthRequiredEvent7};
            $VALUES = primaryAuthRequiredEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(primaryAuthRequiredEventArr);
        }

        public PrimaryAuthRequiredEvent(String str, int i, int i2) {
            this.mId = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PrimaryAuthRequiredEvent valueOf(String str) {
            return (PrimaryAuthRequiredEvent) Enum.valueOf(PrimaryAuthRequiredEvent.class, str);
        }

        public static PrimaryAuthRequiredEvent[] values() {
            return (PrimaryAuthRequiredEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    public KeyguardBiometricLockoutLogger(UiEventLogger uiEventLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, SessionTracker sessionTracker, SelectedUserInteractor selectedUserInteractor) {
        this.uiEventLogger = uiEventLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.sessionTracker = sessionTracker;
        this.selectedUserInteractor = selectedUserInteractor;
        KeyguardBiometricLockoutLogger$mKeyguardUpdateMonitorCallback$1 keyguardBiometricLockoutLogger$mKeyguardUpdateMonitorCallback$1 = new KeyguardBiometricLockoutLogger$mKeyguardUpdateMonitorCallback$1();
        keyguardBiometricLockoutLogger$mKeyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = keyguardBiometricLockoutLogger$mKeyguardUpdateMonitorCallback$1;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  mFingerprintLockedOut=", this.fingerprintLockedOut);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  mFaceLockedOut=", this.faceLockedOut);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  mIsEncryptedOrLockdown=", this.encryptedOrLockdown);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  mIsUnattendedUpdate=", this.unattendedUpdate);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  mIsTimeout=", this.timeout);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mKeyguardUpdateMonitorCallback.onStrongAuthStateChanged(this.selectedUserInteractor.getSelectedUserId());
        this.keyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
    }
}
