package com.android.wm.shell.transition.tracing;

import android.tracing.perfetto.TraceFunction;
import android.tracing.perfetto.TracingContext;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PerfettoTransitionTracer$$ExternalSyntheticLambda5 implements TraceFunction {
    public /* synthetic */ PerfettoTransitionTracer f$0;
    public /* synthetic */ Transitions.TransitionHandler f$1;
    public /* synthetic */ int f$2;

    public final void trace(TracingContext tracingContext) {
        this.f$0.lambda$doLogDispatched$0(this.f$1, this.f$2, tracingContext);
    }
}
