package com.android.systemui.util.kotlin;

import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FlowDumper extends Dumpable {
    @Override // com.android.systemui.Dumpable
    default void dump(PrintWriter printWriter, String[] strArr) {
        dumpFlows(DumpUtilsKt.asIndenting(printWriter));
    }

    void dumpFlows(IndentingPrintWriter indentingPrintWriter);

    <T, F extends SharedFlow> F dumpReplayCache(F f, String str);

    <T, F extends StateFlow> F dumpValue(F f, String str);

    <T> Flow dumpWhileCollecting(Flow flow, String str);
}
