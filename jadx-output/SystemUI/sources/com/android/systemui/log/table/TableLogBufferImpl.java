package com.android.systemui.log.table;

import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.log.LogProxy;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TableLogBufferImpl implements TableLogBuffer {
    private final RingBuffer buffer;
    private final Map<String, TableChange> lastEvictedValues;
    private final LogProxy localLogcat;
    private final LogcatEchoTracker logcatEchoTracker;
    private final String name;
    private final SystemClock systemClock;
    private final TableRowLoggerImpl tempRow;

    public TableLogBufferImpl(int i, String str, SystemClock systemClock, LogcatEchoTracker logcatEchoTracker, LogProxy logProxy) {
        this.name = str;
        this.systemClock = systemClock;
        this.logcatEchoTracker = logcatEchoTracker;
        this.localLogcat = logProxy;
        if (i <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("maxSize must be > 0");
            throw null;
        }
        this.buffer = new RingBuffer(i, new TableLogBufferImpl$$ExternalSyntheticLambda0());
        this.lastEvictedValues = new LinkedHashMap();
        this.tempRow = new TableRowLoggerImpl(0L, "", false, this);
    }

    @Override // com.android.systemui.Dumpable
    public synchronized void dump(PrintWriter printWriter, String[] strArr) {
        try {
            printWriter.append("SystemUI StateChangeTableSection START: ").println(this.name);
            printWriter.append("version ").println("1");
            Iterator it = CollectionsKt___CollectionsKt.sortedWith(this.lastEvictedValues.values(), new TableLogBufferImpl$dump$$inlined$sortedBy$1()).iterator();
            while (it.hasNext()) {
                dump((TableChange) it.next(), printWriter);
            }
            int size = this.buffer.getSize();
            for (int i = 0; i < size; i++) {
                dump((TableChange) this.buffer.get(i), printWriter);
            }
            printWriter.append("SystemUI StateChangeTableSection END: ").println(this.name);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void echoToDesiredEndpoints(TableChange tableChange) {
        LogcatEchoTracker logcatEchoTracker = this.logcatEchoTracker;
        String str = this.name;
        LogLevel logLevel = LogLevel.DEBUG;
        if ((logcatEchoTracker.isBufferLoggable(str, logLevel) || this.logcatEchoTracker.isTagLoggable(tableChange.getColumnName(), logLevel)) && tableChange.hasData()) {
            this.localLogcat.d(this.name, TableLogBufferImplKt.getTABLE_LOG_DATE_FORMAT().format(Long.valueOf(tableChange.getTimestamp())) + "|" + tableChange.getName() + "|" + tableChange.getVal());
        }
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public void logChange(String str, String str2, String str3, boolean z) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("TableLogBuffer#logChange(string)");
        TableChange tableChangeObtain = obtain(jCurrentTimeMillis, str, str2, z);
        tableChangeObtain.set(str3);
        echoToDesiredEndpoints(tableChangeObtain);
        Trace.endSection();
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public synchronized <T extends Diffable> void logDiffs(String str, T t, T t2) {
        TableRowLoggerImpl tableRowLoggerImpl = this.tempRow;
        ((SystemClockImpl) this.systemClock).getClass();
        tableRowLoggerImpl.setTimestamp(System.currentTimeMillis());
        tableRowLoggerImpl.setColumnPrefix(str);
        tableRowLoggerImpl.setInitial(false);
        t2.logDiffs(t, tableRowLoggerImpl);
    }

    public final synchronized TableChange obtain(long j, String str, String str2, boolean z) {
        TableChange tableChange;
        if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "|", false)) {
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("columnPrefix cannot contain | but was ", str));
        } else if (StringsKt__StringsKt.contains((CharSequence) str2, (CharSequence) "|", false)) {
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("columnName cannot contain | but was ", str2));
        }
        tableChange = (TableChange) this.buffer.advance();
        if (tableChange.hasData()) {
            Trace.beginSection("TableLogBuffer#saveEvictedValue");
            String name = tableChange.getName();
            TableChange tableChange2 = this.lastEvictedValues.get(name);
            if (tableChange2 == null) {
                tableChange2 = new TableChange();
                this.lastEvictedValues.put(name, tableChange2);
            }
            tableChange2.updateTo(tableChange);
            Trace.endSection();
        }
        tableChange.reset(j, str, str2, z);
        return tableChange;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TableRowLoggerImpl implements TableRowLogger {
        private String columnPrefix;
        public boolean isInitial;
        private final TableLogBufferImpl tableLogBuffer;
        public long timestamp;

        public TableRowLoggerImpl(long j, String str, boolean z, TableLogBufferImpl tableLogBufferImpl) {
            this.timestamp = j;
            this.columnPrefix = str;
            this.isInitial = z;
            this.tableLogBuffer = tableLogBufferImpl;
        }

        public final String getColumnPrefix() {
            return this.columnPrefix;
        }

        public final TableLogBufferImpl getTableLogBuffer() {
            return this.tableLogBuffer;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public void logChange(String str, int i) {
            TableLogBufferImpl tableLogBufferImpl = this.tableLogBuffer;
            long j = this.timestamp;
            String str2 = this.columnPrefix;
            Integer numValueOf = Integer.valueOf(i);
            boolean z = this.isInitial;
            tableLogBufferImpl.getClass();
            Trace.beginSection("TableLogBuffer#logChange(int)");
            TableChange tableChangeObtain = tableLogBufferImpl.obtain(j, str2, str, z);
            tableChangeObtain.set(numValueOf);
            tableLogBufferImpl.echoToDesiredEndpoints(tableChangeObtain);
            Trace.endSection();
        }

        public final void setColumnPrefix(String str) {
            this.columnPrefix = str;
        }

        public final void setInitial(boolean z) {
            this.isInitial = z;
        }

        public final void setTimestamp(long j) {
            this.timestamp = j;
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public void logChange(String str, boolean z) {
            TableLogBufferImpl tableLogBufferImpl = this.tableLogBuffer;
            long j = this.timestamp;
            String str2 = this.columnPrefix;
            boolean z2 = this.isInitial;
            tableLogBufferImpl.getClass();
            Trace.beginSection("TableLogBuffer#logChange(boolean)");
            TableChange tableChangeObtain = tableLogBufferImpl.obtain(j, str2, str, z2);
            tableChangeObtain.set(z);
            tableLogBufferImpl.echoToDesiredEndpoints(tableChangeObtain);
            Trace.endSection();
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public void logChange(String str, String str2) {
            TableLogBufferImpl tableLogBufferImpl = this.tableLogBuffer;
            long j = this.timestamp;
            String str3 = this.columnPrefix;
            boolean z = this.isInitial;
            tableLogBufferImpl.getClass();
            Trace.beginSection("TableLogBuffer#logChange(string)");
            TableChange tableChangeObtain = tableLogBufferImpl.obtain(j, str3, str, z);
            tableChangeObtain.set(str2);
            tableLogBufferImpl.echoToDesiredEndpoints(tableChangeObtain);
            Trace.endSection();
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public void logChange(String str, float f) {
            TableLogBufferImpl tableLogBufferImpl = this.tableLogBuffer;
            long j = this.timestamp;
            String str2 = this.columnPrefix;
            boolean z = this.isInitial;
            tableLogBufferImpl.getClass();
            Trace.beginSection("TableLogBuffer#logChange(float)");
            TableChange tableChangeObtain = tableLogBufferImpl.obtain(j, str2, str, z);
            tableChangeObtain.set(f);
            tableLogBufferImpl.echoToDesiredEndpoints(tableChangeObtain);
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public /* bridge */ /* synthetic */ void logChange(String str, String str2, Integer num) {
        super.logChange(str, str2, num);
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public /* bridge */ /* synthetic */ void logChange(String str, String str2, String str3) {
        super.logChange(str, str2, str3);
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public /* bridge */ /* synthetic */ void logChange(String str, String str2, boolean z) {
        super.logChange(str, str2, z);
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public synchronized void logChange(String str, boolean z, Function1 function1) {
        TableRowLoggerImpl tableRowLoggerImpl = this.tempRow;
        ((SystemClockImpl) this.systemClock).getClass();
        tableRowLoggerImpl.setTimestamp(System.currentTimeMillis());
        tableRowLoggerImpl.setColumnPrefix(str);
        tableRowLoggerImpl.setInitial(z);
        function1.invoke(tableRowLoggerImpl);
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public /* bridge */ /* synthetic */ void logChange(String str, String str2, float f) {
        super.logChange(str, str2, f);
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public void logChange(String str, String str2, boolean z, boolean z2) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("TableLogBuffer#logChange(boolean)");
        TableChange tableChangeObtain = obtain(jCurrentTimeMillis, str, str2, z2);
        tableChangeObtain.set(z);
        echoToDesiredEndpoints(tableChangeObtain);
        Trace.endSection();
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public void logChange(String str, String str2, Integer num, boolean z) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("TableLogBuffer#logChange(int)");
        TableChange tableChangeObtain = obtain(jCurrentTimeMillis, str, str2, z);
        tableChangeObtain.set(num);
        echoToDesiredEndpoints(tableChangeObtain);
        Trace.endSection();
    }

    @Override // com.android.systemui.log.table.TableLogBuffer
    public void logChange(String str, String str2, float f, boolean z) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("TableLogBuffer#logChange(float)");
        TableChange tableChangeObtain = obtain(jCurrentTimeMillis, str, str2, z);
        tableChangeObtain.set(f);
        echoToDesiredEndpoints(tableChangeObtain);
        Trace.endSection();
    }

    public static void dump(TableChange tableChange, PrintWriter printWriter) {
        if (tableChange.hasData()) {
            printWriter.print(TableLogBufferImplKt.getTABLE_LOG_DATE_FORMAT().format(Long.valueOf(tableChange.getTimestamp())));
            printWriter.print("|");
            printWriter.print(tableChange.getName());
            printWriter.print("|");
            printWriter.print(tableChange.getVal());
            printWriter.println();
        }
    }
}
