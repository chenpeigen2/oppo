package com.android.systemui.statusbar.notification.interruption;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class VisualInterruptionCondition implements VisualInterruptionSuppressor {
    private final VisualInterruptionSuppressor.EventLogData eventLogData;
    private final String reason;
    private final Set<VisualInterruptionType> types;
    private final UiEventLogger.UiEventEnum uiEventId;

    /* JADX WARN: Multi-variable type inference failed */
    public VisualInterruptionCondition(Set<? extends VisualInterruptionType> set, String str, UiEventLogger.UiEventEnum uiEventEnum, VisualInterruptionSuppressor.EventLogData eventLogData) {
        this.types = set;
        this.reason = str;
        this.uiEventId = uiEventEnum;
        this.eventLogData = eventLogData;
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

    public abstract boolean shouldSuppress();

    public VisualInterruptionCondition(Set<? extends VisualInterruptionType> set, String str) {
        this(set, str, null, null);
    }
}
