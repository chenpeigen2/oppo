package com.android.systemui.statusbar.notification.interruption;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class VisualInterruptionFilter implements VisualInterruptionSuppressor {
    private final VisualInterruptionSuppressor.EventLogData eventLogData;
    public final boolean isSpammy;
    private final String reason;
    private final Set<VisualInterruptionType> types;
    private final UiEventLogger.UiEventEnum uiEventId;

    public /* synthetic */ VisualInterruptionFilter(Set set, String str, NotificationInterruptStateProviderImpl$NotificationInterruptEvent notificationInterruptStateProviderImpl$NotificationInterruptEvent, int i) {
        this(set, str, (i & 4) != 0 ? null : notificationInterruptStateProviderImpl$NotificationInterruptEvent, null, (i & 16) == 0);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public VisualInterruptionSuppressor.EventLogData getEventLogData() {
        return this.eventLogData;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public String getReason() {
        return this.reason;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public Set<VisualInterruptionType> getTypes() {
        return this.types;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public UiEventLogger.UiEventEnum getUiEventId() {
        return this.uiEventId;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public final boolean isSpammy() {
        return this.isSpammy;
    }

    public abstract boolean shouldSuppress(NotificationEntry notificationEntry);

    /* JADX WARN: Multi-variable type inference failed */
    public VisualInterruptionFilter(Set<? extends VisualInterruptionType> set, String str, UiEventLogger.UiEventEnum uiEventEnum, VisualInterruptionSuppressor.EventLogData eventLogData, boolean z) {
        this.types = set;
        this.reason = str;
        this.uiEventId = uiEventEnum;
        this.eventLogData = eventLogData;
        this.isSpammy = z;
    }

    public VisualInterruptionFilter(Set<? extends VisualInterruptionType> set, String str) {
        this(set, str, null, 24);
    }
}
