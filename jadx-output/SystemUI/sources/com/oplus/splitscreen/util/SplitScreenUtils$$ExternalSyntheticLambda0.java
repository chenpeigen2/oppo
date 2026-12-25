package com.oplus.splitscreen.util;

import com.oplus.splitscreen.util.SplitScreenUtils;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitScreenUtils$$ExternalSyntheticLambda0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SplitScreenUtils.Record record = (SplitScreenUtils.Record) obj;
        SplitScreenUtils.Record record2 = (SplitScreenUtils.Record) obj2;
        long j = record.count;
        long j2 = record2.count;
        return j != j2 ? Long.compare(j2, j) : Long.compare(record2.accessTime, record.accessTime);
    }
}
