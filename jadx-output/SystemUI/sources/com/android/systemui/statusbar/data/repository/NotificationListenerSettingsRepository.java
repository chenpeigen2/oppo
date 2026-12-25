package com.android.systemui.statusbar.data.repository;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationListenerSettingsRepository implements Dumpable {
    private final MutableStateFlow showSilentStatusIcons = StateFlowKt.MutableStateFlow(Boolean.TRUE);

    public NotificationListenerSettingsRepository(DumpManager dumpManager) {
        dumpManager.registerCriticalDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        DumpUtilsKt.println(DumpUtilsKt.asIndenting(printWriter), "showSilentStatusIcons", this.showSilentStatusIcons.getValue());
    }

    public final MutableStateFlow getShowSilentStatusIcons() {
        return this.showSilentStatusIcons;
    }
}
