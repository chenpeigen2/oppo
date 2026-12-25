package com.android.systemui.dump;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.TableLogBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DumpManagerImpl implements DumpManager {
    private final Map<String, DumpsysEntry.DumpableEntry> dumpables = new TreeMap();
    private final Map<String, DumpsysEntry.LogBufferEntry> buffers = new TreeMap();
    private final Map<String, DumpsysEntry.TableLogBufferEntry> tableLogBuffers = new TreeMap();

    public final boolean canAssignToNameLocked(Object obj, String str) {
        Object table;
        DumpsysEntry.DumpableEntry dumpableEntry = this.dumpables.get(str);
        if (dumpableEntry == null || (table = dumpableEntry.getDumpable()) == null) {
            DumpsysEntry.LogBufferEntry logBufferEntry = this.buffers.get(str);
            if (logBufferEntry != null) {
                table = logBufferEntry.getBuffer();
            } else {
                DumpsysEntry.TableLogBufferEntry tableLogBufferEntry = this.tableLogBuffers.get(str);
                table = tableLogBufferEntry != null ? tableLogBufferEntry.getTable() : null;
            }
        }
        return table == null || Intrinsics.areEqual(obj, table);
    }

    public final synchronized void clearBuffers() {
        Iterator<DumpsysEntry.LogBufferEntry> it = this.buffers.values().iterator();
        while (it.hasNext()) {
            it.next().getBuffer().clear();
        }
    }

    public final synchronized void freezeBuffers() {
        Iterator<DumpsysEntry.LogBufferEntry> it = this.buffers.values().iterator();
        while (it.hasNext()) {
            it.next().getBuffer().freeze();
        }
    }

    @Override // com.android.systemui.dump.DumpManager
    public synchronized Collection<DumpsysEntry.DumpableEntry> getDumpables() {
        return CollectionsKt___CollectionsKt.toList(this.dumpables.values());
    }

    @Override // com.android.systemui.dump.DumpManager
    public synchronized Collection<DumpsysEntry.LogBufferEntry> getLogBuffers() {
        return CollectionsKt___CollectionsKt.toList(this.buffers.values());
    }

    @Override // com.android.systemui.dump.DumpManager
    public synchronized Collection<DumpsysEntry.TableLogBufferEntry> getTableLogBuffers() {
        return CollectionsKt___CollectionsKt.toList(this.tableLogBuffers.values());
    }

    @Override // com.android.systemui.dump.DumpManager
    public synchronized void registerBuffer(String str, LogBuffer logBuffer) {
        if (!canAssignToNameLocked(logBuffer, str)) {
            throw new IllegalArgumentException("'" + str + "' is already registered");
        }
        this.buffers.put(str, new DumpsysEntry.LogBufferEntry(logBuffer, str));
    }

    @Override // com.android.systemui.dump.DumpManager
    public void registerCriticalDumpable(Dumpable dumpable) {
        registerCriticalDumpable(dumpable.getClass().getName(), dumpable);
    }

    @Override // com.android.systemui.dump.DumpManager
    @Deprecated
    public synchronized void registerDumpable(String str, Dumpable dumpable, DumpPriority dumpPriority) {
        if (canAssignToNameLocked(dumpable, str)) {
            this.dumpables.put(str, new DumpsysEntry.DumpableEntry(dumpable, str, dumpPriority));
        }
    }

    @Override // com.android.systemui.dump.DumpManager
    public void registerNormalDumpable(Dumpable dumpable) {
        registerNormalDumpable(dumpable.getClass().getName(), dumpable);
    }

    @Override // com.android.systemui.dump.DumpManager
    public synchronized void registerTableLogBuffer(String str, TableLogBuffer tableLogBuffer) {
        if (!canAssignToNameLocked(tableLogBuffer, str)) {
            throw new IllegalArgumentException("'" + str + "' is already registered");
        }
        this.tableLogBuffers.put(str, new DumpsysEntry.TableLogBufferEntry(tableLogBuffer, str));
    }

    public final synchronized void unfreezeBuffers() {
        Iterator<DumpsysEntry.LogBufferEntry> it = this.buffers.values().iterator();
        while (it.hasNext()) {
            it.next().getBuffer().unfreeze();
        }
    }

    @Override // com.android.systemui.dump.DumpManager
    public synchronized void unregisterDumpable(String str) {
        this.dumpables.remove(str);
    }

    @Override // com.android.systemui.dump.DumpManager
    public void registerCriticalDumpable(String str, Dumpable dumpable) {
        registerDumpable(str, dumpable, DumpPriority.CRITICAL);
    }

    @Override // com.android.systemui.dump.DumpManager
    public void registerNormalDumpable(String str, Dumpable dumpable) {
        registerDumpable(str, dumpable, DumpPriority.NORMAL);
    }

    @Override // com.android.systemui.dump.DumpManager
    @Deprecated
    public void registerDumpable(String str, Dumpable dumpable) {
        super.registerDumpable(str, dumpable);
    }

    @Override // com.android.systemui.dump.DumpManager
    public synchronized void registerDumpable(Dumpable dumpable) {
        registerDumpable(dumpable.getClass().getName(), dumpable);
    }
}
