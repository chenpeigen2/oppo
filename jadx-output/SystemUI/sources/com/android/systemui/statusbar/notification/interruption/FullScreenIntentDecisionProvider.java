package com.android.systemui.statusbar.notification.interruption;

import android.app.Notification;
import android.os.PowerManager;
import android.service.notification.StatusBarNotification;
import com.android.internal.hidden_from_bootclasspath.android.service.notification.Flags;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.notification.interruption.OplusInterrupt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FullScreenIntentDecisionProvider {
    private final DeviceProvisionedController deviceProvisionedController;
    private final KeyguardStateController keyguardStateController;
    private final PowerManager powerManager;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Decision {
        VisualInterruptionSuppressor.EventLogData getEventLogData();

        String getLogReason();

        boolean getShouldFsi();

        boolean getShouldLog();

        UiEventLogger.UiEventEnum getUiEventId();

        boolean getWouldFsiWithoutDnd();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DecisionImpl implements Decision {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DecisionImpl[] $VALUES;
        public static final DecisionImpl FSI_DEVICE_DREAMING;
        public static final DecisionImpl FSI_DEVICE_NOT_INTERACTIVE;
        public static final DecisionImpl FSI_DEVICE_NOT_PROVISIONED;
        public static final DecisionImpl FSI_EXPECTED_NOT_TO_HUN_THIRD_CALL;
        public static final DecisionImpl FSI_KEYGUARD_OCCLUDED;
        public static final DecisionImpl FSI_KEYGUARD_SHOWING;
        public static final DecisionImpl FSI_LOCKED_SHADE;
        public static final DecisionImpl FSI_USER_SETUP_INCOMPLETE;
        public static final DecisionImpl NO_FSI_EXPECTED_TO_HUN;
        public static final DecisionImpl NO_FSI_IS_GOOGLE_CALL_FOLDING;
        public static final DecisionImpl NO_FSI_IS_WECHAT_CALL_FOLDING;
        public static final DecisionImpl NO_FSI_NOT_IMPORTANT_ENOUGH;
        public static final DecisionImpl NO_FSI_NO_FULL_SCREEN_INTENT;
        public static final DecisionImpl NO_FSI_NO_HUN_OR_KEYGUARD;
        public static final DecisionImpl NO_FSI_PACKAGE_SUSPENDED;
        public static final DecisionImpl NO_FSI_SHOW_STICKY_HUN;
        public static final DecisionImpl NO_FSI_SUPPRESSED_BY_DND;
        public static final DecisionImpl NO_FSI_SUPPRESSED_ONLY_BY_DND;
        public static final DecisionImpl NO_FSI_SUPPRESSIVE_BUBBLE_METADATA;
        public static final DecisionImpl NO_FSI_SUPPRESSIVE_GROUP_ALERT_BEHAVIOR;
        public static final DecisionImpl NO_FSI_SUPPRESSIVE_SILENT_NOTIFICATION;
        private final VisualInterruptionSuppressor.EventLogData eventLogData;
        private final boolean isWarning;
        private final String logReason;
        private final boolean shouldFsi;
        private final boolean shouldLog;
        private final boolean supersedesDnd;
        private final UiEventLogger.UiEventEnum uiEventId;
        private final boolean wouldFsiWithoutDnd;

        static {
            DecisionImpl decisionImpl = new DecisionImpl("NO_FSI_NO_FULL_SCREEN_INTENT", 0, false, "no full-screen intent", false, null, null, 228);
            NO_FSI_NO_FULL_SCREEN_INTENT = decisionImpl;
            DecisionImpl decisionImpl2 = new DecisionImpl("NO_FSI_SHOW_STICKY_HUN", 1, false, "full-screen intents are disabled", false, null, null, 244);
            NO_FSI_SHOW_STICKY_HUN = decisionImpl2;
            DecisionImpl decisionImpl3 = new DecisionImpl("NO_FSI_NOT_IMPORTANT_ENOUGH", 2, false, "not important enough", false, null, null, 252);
            NO_FSI_NOT_IMPORTANT_ENOUGH = decisionImpl3;
            DecisionImpl decisionImpl4 = new DecisionImpl("NO_FSI_SUPPRESSIVE_GROUP_ALERT_BEHAVIOR", 3, false, "suppressive group alert behavior", false, NotificationInterruptStateProviderImpl$NotificationInterruptEvent.FSI_SUPPRESSED_SUPPRESSIVE_GROUP_ALERT_BEHAVIOR, new VisualInterruptionSuppressor.EventLogData("231322873", "groupAlertBehavior"), 28);
            NO_FSI_SUPPRESSIVE_GROUP_ALERT_BEHAVIOR = decisionImpl4;
            DecisionImpl decisionImpl5 = new DecisionImpl("NO_FSI_SUPPRESSIVE_BUBBLE_METADATA", 4, false, "suppressive bubble metadata", false, NotificationInterruptStateProviderImpl$NotificationInterruptEvent.FSI_SUPPRESSED_SUPPRESSIVE_BUBBLE_METADATA, new VisualInterruptionSuppressor.EventLogData("274759612", "bubbleMetadata"), 28);
            NO_FSI_SUPPRESSIVE_BUBBLE_METADATA = decisionImpl5;
            DecisionImpl decisionImpl6 = new DecisionImpl("NO_FSI_SUPPRESSIVE_SILENT_NOTIFICATION", 5, false, "suppressive setSilent notification", false, null, null, 252);
            NO_FSI_SUPPRESSIVE_SILENT_NOTIFICATION = decisionImpl6;
            DecisionImpl decisionImpl7 = new DecisionImpl("NO_FSI_PACKAGE_SUSPENDED", 6, false, "package suspended", false, null, null, 252);
            NO_FSI_PACKAGE_SUSPENDED = decisionImpl7;
            DecisionImpl decisionImpl8 = new DecisionImpl("FSI_DEVICE_NOT_INTERACTIVE", 7, true, "device is not interactive", false, null, null, 252);
            FSI_DEVICE_NOT_INTERACTIVE = decisionImpl8;
            DecisionImpl decisionImpl9 = new DecisionImpl("FSI_DEVICE_DREAMING", 8, true, "device is dreaming", false, null, null, 252);
            FSI_DEVICE_DREAMING = decisionImpl9;
            DecisionImpl decisionImpl10 = new DecisionImpl("FSI_KEYGUARD_SHOWING", 9, true, "keyguard is showing", false, null, null, 252);
            FSI_KEYGUARD_SHOWING = decisionImpl10;
            DecisionImpl decisionImpl11 = new DecisionImpl("NO_FSI_EXPECTED_TO_HUN", 10, false, "expected to heads-up instead", false, null, null, 252);
            NO_FSI_EXPECTED_TO_HUN = decisionImpl11;
            DecisionImpl decisionImpl12 = new DecisionImpl("FSI_KEYGUARD_OCCLUDED", 11, true, "keyguard is occluded", false, null, null, 252);
            FSI_KEYGUARD_OCCLUDED = decisionImpl12;
            DecisionImpl decisionImpl13 = new DecisionImpl("FSI_LOCKED_SHADE", 12, true, "locked shade", false, null, null, 252);
            FSI_LOCKED_SHADE = decisionImpl13;
            DecisionImpl decisionImpl14 = new DecisionImpl("FSI_DEVICE_NOT_PROVISIONED", 13, true, "device not provisioned", false, null, null, 252);
            FSI_DEVICE_NOT_PROVISIONED = decisionImpl14;
            DecisionImpl decisionImpl15 = new DecisionImpl("FSI_USER_SETUP_INCOMPLETE", 14, true, "user setup incomplete", false, null, null, 252);
            FSI_USER_SETUP_INCOMPLETE = decisionImpl15;
            DecisionImpl decisionImpl16 = new DecisionImpl("NO_FSI_NO_HUN_OR_KEYGUARD", 15, false, "no HUN or keyguard", false, NotificationInterruptStateProviderImpl$NotificationInterruptEvent.FSI_SUPPRESSED_NO_HUN_OR_KEYGUARD, new VisualInterruptionSuppressor.EventLogData("231322873", "no hun or keyguard"), 28);
            NO_FSI_NO_HUN_OR_KEYGUARD = decisionImpl16;
            DecisionImpl decisionImpl17 = new DecisionImpl("NO_FSI_SUPPRESSED_BY_DND", 16, false, "suppressed by DND", false, null, null, 248);
            NO_FSI_SUPPRESSED_BY_DND = decisionImpl17;
            DecisionImpl decisionImpl18 = new DecisionImpl("NO_FSI_SUPPRESSED_ONLY_BY_DND", 17, false, "suppressed only by DND", true, null, null, 248);
            NO_FSI_SUPPRESSED_ONLY_BY_DND = decisionImpl18;
            DecisionImpl decisionImpl19 = new DecisionImpl("NO_FSI_IS_WECHAT_CALL_FOLDING", 18, false, "suppressed by wechat call and folding", false, null, null, 252);
            NO_FSI_IS_WECHAT_CALL_FOLDING = decisionImpl19;
            DecisionImpl decisionImpl20 = new DecisionImpl("NO_FSI_IS_GOOGLE_CALL_FOLDING", 19, false, "suppressed by google call and folding", false, null, null, 252);
            NO_FSI_IS_GOOGLE_CALL_FOLDING = decisionImpl20;
            DecisionImpl decisionImpl21 = new DecisionImpl("FSI_EXPECTED_NOT_TO_HUN_THIRD_CALL", 20, true, "third call not hun", false, null, null, 252);
            FSI_EXPECTED_NOT_TO_HUN_THIRD_CALL = decisionImpl21;
            DecisionImpl[] decisionImplArr = {decisionImpl, decisionImpl2, decisionImpl3, decisionImpl4, decisionImpl5, decisionImpl6, decisionImpl7, decisionImpl8, decisionImpl9, decisionImpl10, decisionImpl11, decisionImpl12, decisionImpl13, decisionImpl14, decisionImpl15, decisionImpl16, decisionImpl17, decisionImpl18, decisionImpl19, decisionImpl20, decisionImpl21};
            $VALUES = decisionImplArr;
            $ENTRIES = EnumEntriesKt.enumEntries(decisionImplArr);
        }

        public DecisionImpl(String str, int i, boolean z, String str2, boolean z2, NotificationInterruptStateProviderImpl$NotificationInterruptEvent notificationInterruptStateProviderImpl$NotificationInterruptEvent, VisualInterruptionSuppressor.EventLogData eventLogData, int i2) {
            z2 = (i2 & 4) != 0 ? z : z2;
            boolean z3 = (i2 & 8) == 0;
            boolean z4 = (i2 & 16) != 0;
            boolean z5 = (i2 & 32) == 0;
            notificationInterruptStateProviderImpl$NotificationInterruptEvent = (i2 & 64) != 0 ? null : notificationInterruptStateProviderImpl$NotificationInterruptEvent;
            eventLogData = (i2 & 128) != 0 ? null : eventLogData;
            this.shouldFsi = z;
            this.logReason = str2;
            this.wouldFsiWithoutDnd = z2;
            this.supersedesDnd = z3;
            this.shouldLog = z4;
            this.isWarning = z5;
            this.uiEventId = notificationInterruptStateProviderImpl$NotificationInterruptEvent;
            this.eventLogData = eventLogData;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DecisionImpl valueOf(String str) {
            return (DecisionImpl) Enum.valueOf(DecisionImpl.class, str);
        }

        public static DecisionImpl[] values() {
            return (DecisionImpl[]) $VALUES.clone();
        }

        @Override // com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider.Decision
        public VisualInterruptionSuppressor.EventLogData getEventLogData() {
            return this.eventLogData;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider.Decision
        public String getLogReason() {
            return this.logReason;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider.Decision
        public boolean getShouldFsi() {
            return this.shouldFsi;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider.Decision
        public boolean getShouldLog() {
            return this.shouldLog;
        }

        public final boolean getSupersedesDnd() {
            return this.supersedesDnd;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider.Decision
        public UiEventLogger.UiEventEnum getUiEventId() {
            return this.uiEventId;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider.Decision
        public boolean getWouldFsiWithoutDnd() {
            return this.wouldFsiWithoutDnd;
        }

        public final boolean isWarning() {
            return this.isWarning;
        }
    }

    public FullScreenIntentDecisionProvider(DeviceProvisionedController deviceProvisionedController, KeyguardStateController keyguardStateController, PowerManager powerManager, StatusBarStateController statusBarStateController) {
        this.deviceProvisionedController = deviceProvisionedController;
        this.keyguardStateController = keyguardStateController;
        this.powerManager = powerManager;
        this.statusBarStateController = statusBarStateController;
    }

    public final Decision makeFullScreenIntentDecision(NotificationEntry notificationEntry, boolean z) {
        DecisionImpl extendFullScreenIntentDecisionLast;
        StatusBarNotification sbn = notificationEntry.getSbn();
        Notification notification = sbn.getNotification();
        notification.getClass();
        if (notification.fullScreenIntent == null) {
            extendFullScreenIntentDecisionLast = notificationEntry.isStickyAndNotDemoted() ? DecisionImpl.NO_FSI_SHOW_STICKY_HUN : DecisionImpl.NO_FSI_NO_FULL_SCREEN_INTENT;
        } else if (notificationEntry.getImportance() < 4) {
            extendFullScreenIntentDecisionLast = DecisionImpl.NO_FSI_NOT_IMPORTANT_ENOUGH;
        } else if (sbn.isGroup() && notification.suppressAlertingDueToGrouping()) {
            extendFullScreenIntentDecisionLast = DecisionImpl.NO_FSI_SUPPRESSIVE_GROUP_ALERT_BEHAVIOR;
        } else if (Flags.notificationSilentFlag() && sbn.getNotification().isSilent()) {
            extendFullScreenIntentDecisionLast = DecisionImpl.NO_FSI_SUPPRESSIVE_SILENT_NOTIFICATION;
        } else {
            Notification.BubbleMetadata bubbleMetadata = notification.getBubbleMetadata();
            if (bubbleMetadata != null && bubbleMetadata.isNotificationSuppressed()) {
                extendFullScreenIntentDecisionLast = DecisionImpl.NO_FSI_SUPPRESSIVE_BUBBLE_METADATA;
            } else if (notificationEntry.getRanking().isSuspended()) {
                extendFullScreenIntentDecisionLast = DecisionImpl.NO_FSI_PACKAGE_SUSPENDED;
            } else {
                OplusInterrupt oplusInterrupt = (OplusInterrupt) DependencyEx.sDependency.getDependency(OplusInterrupt.class);
                DecisionImpl extendFullScreenIntentDecisionBeforeYes = oplusInterrupt.getExtendFullScreenIntentDecisionBeforeYes(notificationEntry);
                if (extendFullScreenIntentDecisionBeforeYes != null) {
                    extendFullScreenIntentDecisionLast = extendFullScreenIntentDecisionBeforeYes;
                } else if (!this.powerManager.isInteractive()) {
                    extendFullScreenIntentDecisionLast = DecisionImpl.FSI_DEVICE_NOT_INTERACTIVE;
                } else if (this.statusBarStateController.isDreaming()) {
                    extendFullScreenIntentDecisionLast = DecisionImpl.FSI_DEVICE_DREAMING;
                } else if (this.statusBarStateController.getState() == 1) {
                    extendFullScreenIntentDecisionLast = DecisionImpl.FSI_KEYGUARD_SHOWING;
                } else if (z) {
                    extendFullScreenIntentDecisionLast = DecisionImpl.NO_FSI_EXPECTED_TO_HUN;
                } else {
                    KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
                    if (keyguardStateControllerImpl.mShowing) {
                        extendFullScreenIntentDecisionLast = keyguardStateControllerImpl.mOccluded ? DecisionImpl.FSI_KEYGUARD_OCCLUDED : DecisionImpl.FSI_LOCKED_SHADE;
                    } else if (!((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isDeviceProvisioned()) {
                        extendFullScreenIntentDecisionLast = DecisionImpl.FSI_DEVICE_NOT_PROVISIONED;
                    } else if (((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isCurrentUserSetup()) {
                        extendFullScreenIntentDecisionLast = oplusInterrupt.getExtendFullScreenIntentDecisionLast(notificationEntry);
                        if (extendFullScreenIntentDecisionLast == null) {
                            extendFullScreenIntentDecisionLast = DecisionImpl.NO_FSI_NO_HUN_OR_KEYGUARD;
                        }
                    } else {
                        extendFullScreenIntentDecisionLast = DecisionImpl.FSI_USER_SETUP_INCOMPLETE;
                    }
                }
            }
        }
        boolean shouldFsi = extendFullScreenIntentDecisionLast.getShouldFsi();
        boolean zShouldSuppressVisualEffect = notificationEntry.shouldSuppressVisualEffect(4);
        return extendFullScreenIntentDecisionLast.getSupersedesDnd() ? extendFullScreenIntentDecisionLast : (zShouldSuppressVisualEffect && shouldFsi) ? DecisionImpl.NO_FSI_SUPPRESSED_ONLY_BY_DND : zShouldSuppressVisualEffect ? DecisionImpl.NO_FSI_SUPPRESSED_BY_DND : extendFullScreenIntentDecisionLast;
    }
}
