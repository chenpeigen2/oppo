package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.LogIndent;
import java.lang.invoke.VarHandle;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SchedulerImpl implements Scheduler {
    private final Function1 enqueue;
    private final PriorityQueue<Pair<Integer, MuxNode>> scheduledQ = new PriorityQueue<>(new SchedulerImpl$special$$inlined$compareBy$1());

    public SchedulerImpl(Function1 function1) {
        this.enqueue = function1;
    }

    public final void drainCompact$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(int i) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        while (!this.scheduledQ.isEmpty()) {
            Pair<Integer, MuxNode> pairPeek = this.scheduledQ.peek();
            if (pairPeek == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Unexpected empty scheduler");
                return;
            }
            SchedulerImpl$drain$1 schedulerImpl$drain$1 = new SchedulerImpl$drain$1(pairPeek.getFirst().intValue(), this, ref$IntRef);
            LogIndent logIndentM5864boximpl = LogIndent.m5864boximpl(i);
            SchedulerImpl$drainCompact$1$1 schedulerImpl$drainCompact$1$1 = new SchedulerImpl$drainCompact$1$1();
            schedulerImpl$drainCompact$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            schedulerImpl$drain$1.invoke(logIndentM5864boximpl, schedulerImpl$drainCompact$1$1);
        }
    }

    public final int drainEval$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(int i, Network network, EvalScope evalScope) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        while (!this.scheduledQ.isEmpty()) {
            Pair<Integer, MuxNode> pairPeek = this.scheduledQ.peek();
            if (pairPeek == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Unexpected empty scheduler");
                return 0;
            }
            SchedulerImpl$drain$1 schedulerImpl$drain$1 = new SchedulerImpl$drain$1(pairPeek.getFirst().intValue(), this, ref$IntRef);
            LogIndent logIndentM5864boximpl = LogIndent.m5864boximpl(i);
            SchedulerImpl$drainEval$1$1 schedulerImpl$drainEval$1$1 = new SchedulerImpl$drainEval$1$1();
            schedulerImpl$drainEval$1$1.$network = network;
            schedulerImpl$drainEval$1$1.$evalScope = evalScope;
            VarHandle.storeStoreFence();
            schedulerImpl$drain$1.invoke(logIndentM5864boximpl, schedulerImpl$drainEval$1$1);
            network.getCompactor().drainCompact$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(i);
        }
        return ref$IntRef.element;
    }

    @Override // com.android.systemui.kairos.internal.Scheduler
    public void schedule(int i, MuxNode muxNode) {
        if (((Boolean) this.enqueue.invoke(muxNode)).booleanValue()) {
            this.scheduledQ.add(new Pair<>(Integer.valueOf(i), muxNode));
        }
    }

    @Override // com.android.systemui.kairos.internal.Scheduler
    public void scheduleIndirect(int i, MuxNode muxNode) {
        schedule(i - Integer.MIN_VALUE, muxNode);
    }
}
