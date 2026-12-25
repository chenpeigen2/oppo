package com.oplus.systemui.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusInterrupt {
    public FullScreenIntentDecisionProvider.DecisionImpl getExtendFullScreenIntentDecisionBeforeYes(NotificationEntry notificationEntry) {
        return null;
    }

    public FullScreenIntentDecisionProvider.DecisionImpl getExtendFullScreenIntentDecisionLast(NotificationEntry notificationEntry) {
        return null;
    }

    public void logDecision(VisualInterruptionType visualInterruptionType, NotificationEntry notificationEntry, VisualInterruptionDecisionProvider.Decision decision) {
    }
}
