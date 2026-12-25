package com.oplus.systemui.dump;

import java.io.File;
import java.io.FilenameFilter;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAutoDumpController$cleanupOldLogBufferDumpFiles$dumpFiles$1 implements FilenameFilter {
    public static final OplusAutoDumpController$cleanupOldLogBufferDumpFiles$dumpFiles$1 INSTANCE = new OplusAutoDumpController$cleanupOldLogBufferDumpFiles$dumpFiles$1();

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        str.getClass();
        return StringsKt__StringsJVMKt.startsWith(str, "log_buffer_dump_", false) && StringsKt__StringsJVMKt.endsWith(str, ".txt", false);
    }
}
