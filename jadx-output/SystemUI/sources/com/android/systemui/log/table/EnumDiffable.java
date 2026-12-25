package com.android.systemui.log.table;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface EnumDiffable extends Diffable {
    String getColumnName();

    Function0 getValueFetcher();

    @Override // com.android.systemui.log.table.Diffable
    default void logDiffs(Object obj, TableRowLogger tableRowLogger) {
        if (Intrinsics.areEqual(obj, this)) {
            return;
        }
        logFull(tableRowLogger);
    }

    @Override // com.android.systemui.log.table.Diffable
    default void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange(getColumnName(), (String) getValueFetcher().invoke());
    }
}
