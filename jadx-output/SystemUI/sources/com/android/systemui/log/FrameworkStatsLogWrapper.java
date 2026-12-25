package com.android.systemui.log;

import com.android.internal.util.FrameworkStatsLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class FrameworkStatsLogWrapper {
    public final void write(int i, int i2, String str) {
        FrameworkStatsLog.write(i, i2, str);
    }
}
