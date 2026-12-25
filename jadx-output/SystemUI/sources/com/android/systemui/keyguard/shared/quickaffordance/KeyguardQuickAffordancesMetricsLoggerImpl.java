package com.android.systemui.keyguard.shared.quickaffordance;

import android.util.StatsEvent;
import android.util.StatsLog;
import com.oplus.flexibletask.utils.FlexibleUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardQuickAffordancesMetricsLoggerImpl implements KeyguardQuickAffordancesMetricsLogger {
    @Override // com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLogger
    public void logOnShortcutSelected(String str, String str2) {
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(FlexibleUtils.ZOOM_TO_CANVAS_STATE_CANVAS_TWO_LINE_HORIZONTAL);
        builderNewBuilder.writeString(str);
        builderNewBuilder.writeString(str2);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }

    @Override // com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLogger
    public void logOnShortcutTriggered(String str, String str2) {
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(612);
        builderNewBuilder.writeString(str);
        builderNewBuilder.writeString(str2);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }
}
