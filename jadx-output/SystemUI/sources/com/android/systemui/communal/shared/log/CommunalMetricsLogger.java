package com.android.systemui.communal.shared.log;

import android.util.StatsEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalMetricsLogger {
    private final List<String> loggablePrefixes;
    private final StatsLogProxy statsLogProxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface StatsLogProxy {
        StatsEvent buildCommunalHubSnapshotStatsEvent(String[] strArr, int i);

        void writeCommunalHubWidgetEventReported(int i, String str, int i2, int i3);
    }

    public CommunalMetricsLogger(List<String> list, StatsLogProxy statsLogProxy) {
        this.loggablePrefixes = list;
        this.statsLogProxy = statsLogProxy;
    }

    public final boolean isLoggable(String str) {
        List<String> list = this.loggablePrefixes;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void logAddWidget(String str, Integer num) {
        if (isLoggable(str)) {
            this.statsLogProxy.writeCommunalHubWidgetEventReported(1, str, num != null ? num.intValue() : -1, 0);
        }
    }

    public final void logRemoveWidget(String str, int i) {
        if (isLoggable(str)) {
            this.statsLogProxy.writeCommunalHubWidgetEventReported(2, str, i, 0);
        }
    }

    public final void logResizeWidget(String str, int i, int i2) {
        if (isLoggable(str)) {
            this.statsLogProxy.writeCommunalHubWidgetEventReported(4, str, i, i2);
        }
    }

    public final void logTapWidget(String str, int i) {
        if (isLoggable(str)) {
            this.statsLogProxy.writeCommunalHubWidgetEventReported(3, str, i, 0);
        }
    }

    public final void logWidgetsSnapshot(List<StatsEvent> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (isLoggable((String) obj)) {
                arrayList.add(obj);
            }
        }
        list.add(this.statsLogProxy.buildCommunalHubSnapshotStatsEvent((String[]) arrayList.toArray(new String[0]), list2.size()));
    }
}
