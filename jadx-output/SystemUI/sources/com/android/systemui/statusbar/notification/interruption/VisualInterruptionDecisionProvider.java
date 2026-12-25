package com.android.systemui.statusbar.notification.interruption;

import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface VisualInterruptionDecisionProvider extends CoreStartable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Decision {
        String getLogReason();

        boolean getShouldInterrupt();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FullScreenIntentDecision extends Decision {
        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        /* synthetic */ String getLogReason();

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        /* synthetic */ boolean getShouldInterrupt();

        boolean getWouldInterruptWithoutDnd();
    }

    void addCondition(VisualInterruptionCondition visualInterruptionCondition);

    default void addConditionForFluid(VisualInterruptionCondition visualInterruptionCondition) {
    }

    void addFilter(VisualInterruptionFilter visualInterruptionFilter);

    default void addFilterForLiveAlert(VisualInterruptionFilter visualInterruptionFilter) {
    }

    void addLegacySuppressor(NotificationInterruptSuppressor notificationInterruptSuppressor);

    void logFullScreenIntentDecision(FullScreenIntentDecision fullScreenIntentDecision);

    Decision makeAndLogBubbleDecision(NotificationEntry notificationEntry);

    Decision makeAndLogHeadsUpDecision(NotificationEntry notificationEntry);

    Decision makeUnLoggableAndUnFluidConditionDecision(NotificationEntry notificationEntry);

    FullScreenIntentDecision makeUnloggedFullScreenIntentDecision(NotificationEntry notificationEntry);

    Decision makeUnloggedHeadsUpDecision(NotificationEntry notificationEntry);

    @VisibleForTesting
    void removeCondition(VisualInterruptionCondition visualInterruptionCondition);

    default void removeConditionForFluid(VisualInterruptionCondition visualInterruptionCondition) {
    }

    @VisibleForTesting
    void removeFilter(VisualInterruptionFilter visualInterruptionFilter);

    default void removeFilterForLiveAlert(VisualInterruptionFilter visualInterruptionFilter) {
    }

    @VisibleForTesting
    void removeLegacySuppressor(NotificationInterruptSuppressor notificationInterruptSuppressor);
}
