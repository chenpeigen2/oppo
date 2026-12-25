package com.android.systemui.communal.shared.log;

import android.util.StatsEvent;
import android.util.StatsLog;
import com.android.systemui.communal.shared.log.CommunalMetricsLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalStatsLogProxyImpl implements CommunalMetricsLogger.StatsLogProxy {
    @Override // com.android.systemui.communal.shared.log.CommunalMetricsLogger.StatsLogProxy
    public StatsEvent buildCommunalHubSnapshotStatsEvent(String[] strArr, int i) {
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(10226);
        if (strArr == null) {
            strArr = new String[0];
        }
        builderNewBuilder.writeStringArray(strArr);
        builderNewBuilder.writeInt(i);
        return builderNewBuilder.build();
    }

    @Override // com.android.systemui.communal.shared.log.CommunalMetricsLogger.StatsLogProxy
    public void writeCommunalHubWidgetEventReported(int i, String str, int i2, int i3) {
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(908);
        builderNewBuilder.writeInt(i);
        builderNewBuilder.writeString(str);
        builderNewBuilder.writeInt(i2);
        builderNewBuilder.writeInt(i3);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }
}
