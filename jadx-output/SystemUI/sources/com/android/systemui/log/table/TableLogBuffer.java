package com.android.systemui.log.table;

import com.android.systemui.Dumpable;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface TableLogBuffer extends Dumpable {
    void logChange(String str, String str2, float f, boolean z);

    void logChange(String str, String str2, Integer num, boolean z);

    default void logChange(String str, String str2, String str3) {
        logChange(str, str2, str3, false);
    }

    void logChange(String str, String str2, String str3, boolean z);

    void logChange(String str, String str2, boolean z, boolean z2);

    void logChange(String str, boolean z, Function1 function1);

    <T extends Diffable> void logDiffs(String str, T t, T t2);

    default void logChange(String str, String str2, boolean z) {
        logChange(str, str2, z, false);
    }

    default void logChange(String str, String str2, Integer num) {
        logChange(str, str2, num, false);
    }

    default void logChange(String str, String str2, float f) {
        logChange(str, str2, f, false);
    }
}
