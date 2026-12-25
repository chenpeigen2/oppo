package com.oplus.drs.statistics.comm;

import android.content.Context;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AppCxt {
    public static volatile Context context;

    public static Context get() {
        Context context2 = context;
        if (context2 != null) {
            return context2;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("TrackApi not initialized. Call static init first.");
        return null;
    }

    public static Context getOrNull() {
        return context;
    }
}
