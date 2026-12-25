package com.android.systemui.dump;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.TableLogBuffer;
import java.util.Collection;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DumpManager {
    Collection<DumpsysEntry.DumpableEntry> getDumpables();

    Collection<DumpsysEntry.LogBufferEntry> getLogBuffers();

    Collection<DumpsysEntry.TableLogBufferEntry> getTableLogBuffers();

    void registerBuffer(String str, LogBuffer logBuffer);

    void registerCriticalDumpable(Dumpable dumpable);

    void registerCriticalDumpable(String str, Dumpable dumpable);

    void registerDumpable(Dumpable dumpable);

    @Deprecated
    default void registerDumpable(String str, Dumpable dumpable) {
        registerDumpable(str, dumpable, DumpPriority.CRITICAL);
    }

    @Deprecated
    void registerDumpable(String str, Dumpable dumpable, DumpPriority dumpPriority);

    void registerNormalDumpable(Dumpable dumpable);

    void registerNormalDumpable(String str, Dumpable dumpable);

    void registerTableLogBuffer(String str, TableLogBuffer tableLogBuffer);

    void unregisterDumpable(String str);
}
