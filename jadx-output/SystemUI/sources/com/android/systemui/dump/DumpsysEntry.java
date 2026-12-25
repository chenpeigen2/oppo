package com.android.systemui.dump;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.TableLogBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DumpsysEntry {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DumpableEntry implements DumpsysEntry {
        private final Dumpable dumpable;
        private final String name;
        private final DumpPriority priority;

        public DumpableEntry(Dumpable dumpable, String str, DumpPriority dumpPriority) {
            this.dumpable = dumpable;
            this.name = str;
            this.priority = dumpPriority;
        }

        public final Dumpable component1() {
            return this.dumpable;
        }

        public final String component2() {
            return this.name;
        }

        public final DumpPriority component3() {
            return this.priority;
        }

        public final DumpableEntry copy(Dumpable dumpable, String str, DumpPriority dumpPriority) {
            return new DumpableEntry(dumpable, str, dumpPriority);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DumpableEntry)) {
                return false;
            }
            DumpableEntry dumpableEntry = (DumpableEntry) obj;
            return Intrinsics.areEqual(this.dumpable, dumpableEntry.dumpable) && Intrinsics.areEqual(this.name, dumpableEntry.name) && this.priority == dumpableEntry.priority;
        }

        public final Dumpable getDumpable() {
            return this.dumpable;
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public String getName() {
            return this.name;
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public DumpPriority getPriority() {
            return this.priority;
        }

        public final int hashCode() {
            return this.priority.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.dumpable.hashCode() * 31, 31, this.name);
        }

        public String toString() {
            return "DumpableEntry(dumpable=" + this.dumpable + ", name=" + this.name + ", priority=" + this.priority + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LogBufferEntry implements DumpsysEntry {
        private final LogBuffer buffer;
        private final String name;
        private final DumpPriority priority = DumpPriority.NORMAL;

        public LogBufferEntry(LogBuffer logBuffer, String str) {
            this.buffer = logBuffer;
            this.name = str;
        }

        public final LogBuffer component1() {
            return this.buffer;
        }

        public final String component2() {
            return this.name;
        }

        public final LogBufferEntry copy(LogBuffer logBuffer, String str) {
            return new LogBufferEntry(logBuffer, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LogBufferEntry)) {
                return false;
            }
            LogBufferEntry logBufferEntry = (LogBufferEntry) obj;
            return Intrinsics.areEqual(this.buffer, logBufferEntry.buffer) && Intrinsics.areEqual(this.name, logBufferEntry.name);
        }

        public final LogBuffer getBuffer() {
            return this.buffer;
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public String getName() {
            return this.name;
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public DumpPriority getPriority() {
            return this.priority;
        }

        public final int hashCode() {
            return this.name.hashCode() + (this.buffer.hashCode() * 31);
        }

        public String toString() {
            return "LogBufferEntry(buffer=" + this.buffer + ", name=" + this.name + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TableLogBufferEntry implements DumpsysEntry {
        private final String name;
        private final DumpPriority priority = DumpPriority.NORMAL;
        private final TableLogBuffer table;

        public TableLogBufferEntry(TableLogBuffer tableLogBuffer, String str) {
            this.table = tableLogBuffer;
            this.name = str;
        }

        public final TableLogBuffer component1() {
            return this.table;
        }

        public final String component2() {
            return this.name;
        }

        public final TableLogBufferEntry copy(TableLogBuffer tableLogBuffer, String str) {
            return new TableLogBufferEntry(tableLogBuffer, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TableLogBufferEntry)) {
                return false;
            }
            TableLogBufferEntry tableLogBufferEntry = (TableLogBufferEntry) obj;
            return Intrinsics.areEqual(this.table, tableLogBufferEntry.table) && Intrinsics.areEqual(this.name, tableLogBufferEntry.name);
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public String getName() {
            return this.name;
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public DumpPriority getPriority() {
            return this.priority;
        }

        public final TableLogBuffer getTable() {
            return this.table;
        }

        public final int hashCode() {
            return this.name.hashCode() + (this.table.hashCode() * 31);
        }

        public String toString() {
            return "TableLogBufferEntry(table=" + this.table + ", name=" + this.name + ")";
        }
    }

    String getName();

    DumpPriority getPriority();
}
