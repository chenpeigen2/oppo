package com.android.systemui.compose;

import com.android.internal.dev.perfetto.sdk.PerfettoTrace;
import com.android.internal.dev.perfetto.sdk.PerfettoTrackEventBuilder;
import com.android.systemui.compose.RecompositionStateTracingObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PerfettoSdkTracer implements RecompositionStateTracingObserver.Tracer {
    public static final PerfettoSdkTracer INSTANCE = new PerfettoSdkTracer();

    public static void with(PerfettoTrackEventBuilder perfettoTrackEventBuilder, long[] jArr, long[] jArr2, String str) {
        for (long j : jArr) {
            perfettoTrackEventBuilder.addFlow(j);
        }
        for (long j2 : jArr2) {
            perfettoTrackEventBuilder.addTerminatingFlow(j2);
        }
        perfettoTrackEventBuilder.addArg("debugInfo", str);
    }

    @Override // com.android.systemui.compose.RecompositionStateTracingObserver.Tracer
    public void beginSection(String str, String str2, long[] jArr, long[] jArr2) {
        PerfettoTrackEventBuilder perfettoTrackEventBuilderBegin = PerfettoTrace.begin(PerfettoSdkTracerKt.RECOMPOSITION_CATEGORY, str);
        with(perfettoTrackEventBuilderBegin, jArr, jArr2, str2);
        perfettoTrackEventBuilderBegin.emit();
    }

    @Override // com.android.systemui.compose.RecompositionStateTracingObserver.Tracer
    public void instantEvent(String str, String str2, long[] jArr, long[] jArr2) {
        PerfettoTrackEventBuilder perfettoTrackEventBuilderInstant = PerfettoTrace.instant(PerfettoSdkTracerKt.RECOMPOSITION_CATEGORY, str);
        with(perfettoTrackEventBuilderInstant, jArr, jArr2, str2);
        perfettoTrackEventBuilderInstant.emit();
    }
}
