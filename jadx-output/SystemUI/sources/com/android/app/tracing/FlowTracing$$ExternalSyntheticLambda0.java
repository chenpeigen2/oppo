package com.android.app.tracing;

import android.os.Trace;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class FlowTracing$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = this.f$0;
        Function0 function0 = this.f$1;
        FlowTracing$$ExternalSyntheticLambda3 flowTracing$$ExternalSyntheticLambda3 = new FlowTracing$$ExternalSyntheticLambda3();
        flowTracing$$ExternalSyntheticLambda3.f$0 = str;
        VarHandle.storeStoreFence();
        boolean z = true;
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(4096L, "FlowTracing", (String) flowTracing$$ExternalSyntheticLambda3.invoke(), iNextInt);
        }
        try {
            String str2 = Trace.isTagEnabled(4096L) ? (String) flowTracing$$ExternalSyntheticLambda3.invoke() : null;
            if (str2 == null) {
                z = false;
            }
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str2);
            }
            try {
                function0.invoke();
                if (iNextInt != -1) {
                    Trace.asyncTraceForTrackEnd(4096L, "FlowTracing", iNextInt);
                }
                return Unit.INSTANCE;
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        } catch (Throwable th) {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(4096L, "FlowTracing", iNextInt);
            }
            throw th;
        }
    }
}
