package com.android.wm.shell.transition.tracing;

import android.tracing.perfetto.TraceFunction;
import android.tracing.perfetto.TracingContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PerfettoTransitionTracer$$ExternalSyntheticLambda1 implements TraceFunction {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ PerfettoTransitionTracer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    public final void trace(TracingContext tracingContext) {
        switch (this.$r8$classId) {
            case 0:
                PerfettoTransitionTracer.lambda$doLogMergeRequested$1(this.f$0, this.f$1, tracingContext);
                break;
            default:
                PerfettoTransitionTracer.lambda$doLogMerged$2(this.f$0, this.f$1, tracingContext);
                break;
        }
    }
}
