package com.android.systemui.log.table;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface Diffable {
    void logDiffs(Object obj, TableRowLogger tableRowLogger);

    default void logFull(TableRowLogger tableRowLogger) {
    }
}
