package com.android.systemui.dump;

import android.os.Trace;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DumpsysTableLogger {
    private final List<String> columns;
    private final List<List<String>> rows;
    private final String sectionName;

    /* JADX WARN: Multi-variable type inference failed */
    public DumpsysTableLogger(String str, List<String> list, List<? extends List<String>> list2) {
        this.sectionName = str;
        this.columns = list;
        this.rows = list2;
    }

    public final void printTableData(PrintWriter printWriter) {
        Trace.beginSection("DumpsysTableLogger#printTableData");
        printWriter.append("SystemUI TableSection START: ").println(this.sectionName);
        printWriter.append("version ").println("1");
        ((PrintWriter) CollectionsKt___CollectionsKt.joinTo$default(this.columns, printWriter, "|", null, 124)).println();
        int size = this.columns.size();
        Iterator<T> it = this.rows.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            if (list.size() == size) {
                ((PrintWriter) CollectionsKt___CollectionsKt.joinTo$default(list, printWriter, "|", null, 124)).println();
            }
        }
        printWriter.append("SystemUI TableSection END: ").println(this.sectionName);
        Trace.endSection();
    }
}
