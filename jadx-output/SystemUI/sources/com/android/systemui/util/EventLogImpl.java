package com.android.systemui.util;

import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EventLogImpl implements EventLog {
    @Override // com.android.systemui.util.EventLog
    public int writeEvent(int i, Object... objArr) {
        return android.util.EventLog.writeEvent(i, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.android.systemui.util.EventLog
    public int writeEvent(int i, String str) {
        return android.util.EventLog.writeEvent(i, str);
    }
}
