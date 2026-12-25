package com.android.wm.shell.transition.tracing;

import android.os.SystemClock;
import android.os.Trace;
import android.tracing.TracingUtils;
import android.tracing.perfetto.DataSourceParams;
import android.tracing.perfetto.InitArguments;
import android.tracing.perfetto.Producer;
import android.tracing.perfetto.TracingContext;
import android.tracing.transition.TransitionDataSource;
import android.util.proto.ProtoOutputStream;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PerfettoTransitionTracer implements TransitionTracer {
    private final AtomicInteger mActiveTraces;
    private final TransitionDataSource mDataSource;
    private final Map<String, Integer> mHandlerMapping;

    public PerfettoTransitionTracer() {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.mActiveTraces = atomicInteger;
        Objects.requireNonNull(atomicInteger);
        PerfettoTransitionTracer$$ExternalSyntheticLambda2 perfettoTransitionTracer$$ExternalSyntheticLambda2 = new PerfettoTransitionTracer$$ExternalSyntheticLambda2(0);
        perfettoTransitionTracer$$ExternalSyntheticLambda2.f$0 = atomicInteger;
        VarHandle.storeStoreFence();
        PerfettoTransitionTracer$$ExternalSyntheticLambda2 perfettoTransitionTracer$$ExternalSyntheticLambda22 = new PerfettoTransitionTracer$$ExternalSyntheticLambda2(2);
        perfettoTransitionTracer$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        Objects.requireNonNull(atomicInteger);
        PerfettoTransitionTracer$$ExternalSyntheticLambda2 perfettoTransitionTracer$$ExternalSyntheticLambda23 = new PerfettoTransitionTracer$$ExternalSyntheticLambda2(1);
        perfettoTransitionTracer$$ExternalSyntheticLambda23.f$0 = atomicInteger;
        VarHandle.storeStoreFence();
        TransitionDataSource transitionDataSource = new TransitionDataSource(perfettoTransitionTracer$$ExternalSyntheticLambda2, perfettoTransitionTracer$$ExternalSyntheticLambda22, perfettoTransitionTracer$$ExternalSyntheticLambda23);
        this.mDataSource = transitionDataSource;
        this.mHandlerMapping = new HashMap();
        Producer.init(InitArguments.DEFAULTS);
        transitionDataSource.register(new DataSourceParams.Builder().setBufferExhaustedPolicy(2).build());
    }

    private void doLogAborted(int i) {
        TransitionDataSource transitionDataSource = this.mDataSource;
        PerfettoTransitionTracer$$ExternalSyntheticLambda0 perfettoTransitionTracer$$ExternalSyntheticLambda0 = new PerfettoTransitionTracer$$ExternalSyntheticLambda0();
        perfettoTransitionTracer$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda0);
    }

    private void doLogDispatched(int i, Transitions.TransitionHandler transitionHandler) {
        TransitionDataSource transitionDataSource = this.mDataSource;
        PerfettoTransitionTracer$$ExternalSyntheticLambda5 perfettoTransitionTracer$$ExternalSyntheticLambda5 = new PerfettoTransitionTracer$$ExternalSyntheticLambda5();
        perfettoTransitionTracer$$ExternalSyntheticLambda5.f$0 = this;
        perfettoTransitionTracer$$ExternalSyntheticLambda5.f$1 = transitionHandler;
        perfettoTransitionTracer$$ExternalSyntheticLambda5.f$2 = i;
        VarHandle.storeStoreFence();
        transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda5);
    }

    private void doLogMergeRequested(int i, int i2) {
        TransitionDataSource transitionDataSource = this.mDataSource;
        PerfettoTransitionTracer$$ExternalSyntheticLambda1 perfettoTransitionTracer$$ExternalSyntheticLambda1 = new PerfettoTransitionTracer$$ExternalSyntheticLambda1(0);
        perfettoTransitionTracer$$ExternalSyntheticLambda1.f$0 = i;
        perfettoTransitionTracer$$ExternalSyntheticLambda1.f$1 = i2;
        VarHandle.storeStoreFence();
        transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda1);
    }

    private void doLogMerged(int i, int i2) {
        TransitionDataSource transitionDataSource = this.mDataSource;
        PerfettoTransitionTracer$$ExternalSyntheticLambda1 perfettoTransitionTracer$$ExternalSyntheticLambda1 = new PerfettoTransitionTracer$$ExternalSyntheticLambda1(1);
        perfettoTransitionTracer$$ExternalSyntheticLambda1.f$0 = i;
        perfettoTransitionTracer$$ExternalSyntheticLambda1.f$1 = i2;
        VarHandle.storeStoreFence();
        transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda1);
    }

    private int getHandlerId(Transitions.TransitionHandler transitionHandler) {
        int iIntValue;
        synchronized (this.mHandlerMapping) {
            try {
                boolean zContainsKey = this.mHandlerMapping.containsKey(transitionHandler.getClass().getName());
                Map<String, Integer> map = this.mHandlerMapping;
                if (zContainsKey) {
                    iIntValue = map.get(transitionHandler.getClass().getName()).intValue();
                } else {
                    int size = map.size() + 1;
                    this.mHandlerMapping.put(transitionHandler.getClass().getName(), Integer.valueOf(size));
                    iIntValue = size;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    private boolean isTracing() {
        return this.mActiveTraces.get() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doLogAborted$3(int i, TracingContext tracingContext) {
        ProtoOutputStream protoOutputStreamNewTracePacket = tracingContext.newTracePacket();
        long jStart = protoOutputStreamNewTracePacket.start(1146756268128L);
        protoOutputStreamNewTracePacket.write(1120986464257L, i);
        protoOutputStreamNewTracePacket.write(1112396529671L, SystemClock.elapsedRealtimeNanos());
        protoOutputStreamNewTracePacket.end(jStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doLogDispatched$0(Transitions.TransitionHandler transitionHandler, int i, TracingContext tracingContext) {
        int handlerId = getHandlerId(transitionHandler);
        ProtoOutputStream protoOutputStreamNewTracePacket = tracingContext.newTracePacket();
        long jStart = protoOutputStreamNewTracePacket.start(1146756268128L);
        protoOutputStreamNewTracePacket.write(1120986464257L, i);
        protoOutputStreamNewTracePacket.write(1112396529668L, SystemClock.elapsedRealtimeNanos());
        protoOutputStreamNewTracePacket.write(1120986464268L, handlerId);
        protoOutputStreamNewTracePacket.end(jStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doLogMergeRequested$1(int i, int i2, TracingContext tracingContext) {
        ProtoOutputStream protoOutputStreamNewTracePacket = tracingContext.newTracePacket();
        long jStart = protoOutputStreamNewTracePacket.start(1146756268128L);
        protoOutputStreamNewTracePacket.write(1120986464257L, i);
        protoOutputStreamNewTracePacket.write(1112396529670L, SystemClock.elapsedRealtimeNanos());
        protoOutputStreamNewTracePacket.write(1120986464271L, i2);
        protoOutputStreamNewTracePacket.end(jStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doLogMerged$2(int i, int i2, TracingContext tracingContext) {
        ProtoOutputStream protoOutputStreamNewTracePacket = tracingContext.newTracePacket();
        long jStart = protoOutputStreamNewTracePacket.start(1146756268128L);
        protoOutputStreamNewTracePacket.write(1120986464257L, i);
        protoOutputStreamNewTracePacket.write(1112396529669L, SystemClock.elapsedRealtimeNanos());
        protoOutputStreamNewTracePacket.write(1120986464271L, i2);
        protoOutputStreamNewTracePacket.end(jStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFlush$4(TracingContext tracingContext) {
        ProtoOutputStream protoOutputStreamNewTracePacket = tracingContext.newTracePacket();
        long jStart = protoOutputStreamNewTracePacket.start(1146756268129L);
        for (Map.Entry<String, Integer> entry : this.mHandlerMapping.entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            long jStart2 = protoOutputStreamNewTracePacket.start(2246267895809L);
            protoOutputStreamNewTracePacket.write(1120986464257L, iIntValue);
            protoOutputStreamNewTracePacket.write(1138166333442L, key);
            protoOutputStreamNewTracePacket.end(jStart2);
        }
        protoOutputStreamNewTracePacket.end(jStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFlush() {
        TransitionDataSource transitionDataSource = this.mDataSource;
        PerfettoTransitionTracer$$ExternalSyntheticLambda7 perfettoTransitionTracer$$ExternalSyntheticLambda7 = new PerfettoTransitionTracer$$ExternalSyntheticLambda7();
        perfettoTransitionTracer$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda7);
    }

    @Override // com.android.wm.shell.transition.tracing.TransitionTracer
    public void logAborted(int i) {
        if (isTracing()) {
            Trace.traceBegin(32L, TracingUtils.uiTracingSliceName("Transition::logAborted-shellSide"));
            try {
                doLogAborted(i);
            } finally {
                Trace.traceEnd(32L);
            }
        }
    }

    @Override // com.android.wm.shell.transition.tracing.TransitionTracer
    public void logDispatched(int i, Transitions.TransitionHandler transitionHandler) {
        if (isTracing()) {
            Trace.traceBegin(32L, TracingUtils.uiTracingSliceName("Transition::logDispatched"));
            try {
                doLogDispatched(i, transitionHandler);
            } finally {
                Trace.traceEnd(32L);
            }
        }
    }

    @Override // com.android.wm.shell.transition.tracing.TransitionTracer
    public void logMergeRequested(int i, int i2) {
        if (isTracing()) {
            Trace.traceBegin(32L, TracingUtils.uiTracingSliceName("Transition::logMergeRequested"));
            try {
                doLogMergeRequested(i, i2);
            } finally {
                Trace.traceEnd(32L);
            }
        }
    }

    @Override // com.android.wm.shell.transition.tracing.TransitionTracer
    public void logMerged(int i, int i2) {
        if (isTracing()) {
            Trace.traceBegin(32L, TracingUtils.uiTracingSliceName("Transition::logMerged"));
            try {
                doLogMerged(i, i2);
            } finally {
                Trace.traceEnd(32L);
            }
        }
    }
}
