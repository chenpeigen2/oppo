package com.android.systemui.statusbar.pipeline.shared.data.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class DataActivityModelKt {
    public static final String ACTIVITY_PREFIX = "dataActivity";
    private static final String COL_ACTIVITY_IN = "in";
    private static final String COL_ACTIVITY_OUT = "out";

    public static final DataActivityModel toMobileDataActivityModel(int i) {
        return i != 1 ? i != 2 ? i != 3 ? new DataActivityModel(false, false) : new DataActivityModel(true, true) : new DataActivityModel(false, true) : new DataActivityModel(true, false);
    }

    public static final DataActivityModel toWifiDataActivityModel(int i) {
        return i != 1 ? i != 2 ? i != 3 ? new DataActivityModel(false, false) : new DataActivityModel(true, true) : new DataActivityModel(false, true) : new DataActivityModel(true, false);
    }
}
