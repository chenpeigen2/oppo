package com.android.systemui.kairos.internal;

import android.os.Trace;
import androidx.collection.MutableScatterMap;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.kairos.CoalescingPolicy;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Network implements NetworkScope {
    private final CoalescingPolicy coalescingPolicy;
    private final SchedulerImpl compactor;
    private final CoroutineScope coroutineScope;
    public volatile long epoch;
    private final SchedulerImpl scheduler;
    private final Object networkId = Long.valueOf(NetworkKt.nextNetworkId.getAndIncrement());
    private final TransactionStore transactionStore = new TransactionStore();
    private final DeferScopeImpl deferScopeImpl = new DeferScopeImpl();
    private final ArrayDeque fastOutputs = new ArrayDeque();
    private final MutableScatterMap outputsByDispatcher = new MutableScatterMap();
    private final ArrayDeque muxMovers = new ArrayDeque();
    private final ArrayDeque deactivations = new ArrayDeque();
    private final ArrayDeque outputDeactivations = new ArrayDeque();
    private final Channel inputScheduleChan = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.Network$runInputScheduler$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.this.runInputScheduler(this);
        }
    }

    public Network(CoroutineScope coroutineScope, CoalescingPolicy coalescingPolicy) {
        this.coroutineScope = coroutineScope;
        this.coalescingPolicy = coalescingPolicy;
        final int i = 0;
        this.compactor = new SchedulerImpl(new Function1() { // from class: com.android.systemui.kairos.internal.Network$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z = false;
                MuxNode muxNode = (MuxNode) obj;
                switch (i) {
                    case 0:
                        if (!muxNode.getMarkedForCompaction()) {
                            muxNode.setMarkedForCompaction(true);
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (!muxNode.getMarkedForEvaluation()) {
                            muxNode.setMarkedForEvaluation(true);
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i2 = 1;
        this.scheduler = new SchedulerImpl(new Function1() { // from class: com.android.systemui.kairos.internal.Network$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z = false;
                MuxNode muxNode = (MuxNode) obj;
                switch (i2) {
                    case 0:
                        if (!muxNode.getMarkedForCompaction()) {
                            muxNode.setMarkedForCompaction(true);
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (!muxNode.getMarkedForEvaluation()) {
                            muxNode.setMarkedForEvaluation(true);
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
    }

    /* renamed from: access$doTransaction-_9WTOEA, reason: not valid java name */
    public static final void m5830access$doTransaction_9WTOEA(Network network, EvalScope evalScope, CoroutineScope coroutineScope) {
        boolean z;
        boolean z2;
        long j;
        long j2;
        int i;
        network.getClass();
        long j3 = 4096;
        String str = Trace.isTagEnabled(4096L) ? "traverse network" : null;
        boolean z3 = str != null;
        if (z3) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        while (true) {
            try {
                String str2 = Trace.isTagEnabled(j3) ? "drain scheduler" : null;
                z = str2 != null;
                if (z) {
                    TraceUtilsKt.beginSlice(j3, str2);
                }
                try {
                    network.getScheduler().drainEval$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(0, network, evalScope);
                    if (z) {
                        Trace.traceEnd(j3);
                    }
                    String str3 = Trace.isTagEnabled(j3) ? "drain sync outputs" : null;
                    boolean z4 = str3 != null;
                    if (z4) {
                        TraceUtilsKt.beginSlice(j3, str3);
                    }
                    try {
                        if (network.fastOutputs.isEmpty()) {
                            z2 = false;
                        } else {
                            while (true) {
                                Output output = (Output) network.fastOutputs.removeFirstOrNull();
                                if (output == null) {
                                    break;
                                } else {
                                    output.visit(evalScope);
                                }
                            }
                            z2 = true;
                        }
                        network.deferScopeImpl.drainDeferrals();
                        if (z4) {
                            Trace.traceEnd(j3);
                        }
                        if (!z2) {
                            break;
                        } else {
                            j3 = 4096;
                        }
                    } catch (Throwable th) {
                        if (z4) {
                            Trace.traceEnd(4096L);
                        }
                        throw th;
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            } finally {
                if (z3) {
                    Trace.traceEnd(4096L);
                }
            }
        }
        if (z3) {
            Trace.traceEnd(j3);
        }
        if (network.outputsByDispatcher.isEmpty()) {
            j = j3;
        } else {
            MutableScatterMap mutableScatterMap = network.outputsByDispatcher;
            Object[] objArr = mutableScatterMap.keys;
            Object[] objArr2 = mutableScatterMap.values;
            long[] jArr = mutableScatterMap.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j4 = jArr[i2];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j4 & 255) < 128) {
                                int i6 = (i2 << 3) + i5;
                                Object obj = objArr[i6];
                                j2 = j3;
                                ArrayDeque arrayDeque = (ArrayDeque) objArr2[i6];
                                ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) obj;
                                if (arrayDeque.isEmpty()) {
                                    i = i3;
                                } else {
                                    i = i3;
                                    BuildersKt.launch$default(coroutineScope, continuationInterceptor, null, new Network$evalLaunchedOutputs$1$1(arrayDeque, null), 2);
                                }
                            } else {
                                j2 = j3;
                                i = i3;
                            }
                            j4 >>= i;
                            i5++;
                            i3 = i;
                            j3 = j2;
                        }
                        j = j3;
                        if (i4 != i3) {
                            break;
                        }
                    } else {
                        j = j3;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                    j3 = j;
                }
            } else {
                j = j3;
            }
            network.outputsByDispatcher.clear();
        }
        network.getTransactionStore().clear();
        network.epoch = network.getEpoch() + 1;
        String str4 = Trace.isTagEnabled(j) ? "deferred moves" : null;
        boolean z5 = str4 != null;
        if (z5) {
            TraceUtilsKt.beginSlice(j, str4);
        }
        while (!network.muxMovers.isEmpty()) {
            try {
                ((MuxDeferredNode) network.muxMovers.removeFirst()).performMove(evalScope);
            } finally {
            }
        }
        network.deferScopeImpl.drainDeferrals();
        if (z5) {
            Trace.traceEnd(4096L);
        }
        String str5 = Trace.isTagEnabled(4096L) ? "compact depths" : null;
        z = str5 != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str5);
        }
        try {
            network.getScheduler().drainCompact$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(0);
            network.getCompactor().drainCompact$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(0);
            if (z) {
                Trace.traceEnd(4096L);
            }
            String str6 = Trace.isTagEnabled(4096L) ? "deactivations" : null;
            boolean z6 = str6 != null;
            if (z6) {
                TraceUtilsKt.beginSlice(4096L, str6);
            }
            try {
                access$evalDeactivations(network, evalScope);
            } finally {
                if (z6) {
                    Trace.traceEnd(4096L);
                }
            }
        } finally {
        }
    }

    public static final void access$evalDeactivations(Network network, EvalScope evalScope) {
        while (!network.deactivations.isEmpty()) {
            ((PushNode) network.deactivations.removeLast()).deactivateIfNeeded(evalScope);
        }
        while (!network.outputDeactivations.isEmpty()) {
            Output output = (Output) network.outputDeactivations.removeFirst();
            NodeConnection upstream = output.getUpstream();
            if (upstream != null) {
                EventsImplKt.removeDownstreamAndDeactivateIfNeeded(upstream, output.getSchedulable(), evalScope);
            }
        }
        if (!network.deactivations.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1("unexpected lingering deactivations");
        } else {
            if (network.outputDeactivations.isEmpty()) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("unexpected lingering output deactivations");
        }
    }

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public long getEpoch() {
        return this.epoch;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public Network getNetwork() {
        return this;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope, com.android.systemui.kairos.internal.InitScope
    public Object getNetworkId() {
        return this.networkId;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public TransactionStore getTransactionStore() {
        return this.transactionStore;
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x021e, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r5, r2) != r3) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0220, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0136, code lost:
    
        if (r1 == r3) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x016c, code lost:
    
        if (kotlinx.coroutines.YieldKt.yield(r2) != r3) goto L91;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bc A[Catch: all -> 0x00f3, Exception -> 0x00f6, TRY_LEAVE, TryCatch #10 {Exception -> 0x00f6, blocks: (B:102:0x01a8, B:110:0x01bc, B:118:0x01e1, B:122:0x01ea, B:151:0x0268, B:152:0x026b, B:69:0x00eb), top: B:183:0x00eb, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01cb A[Catch: all -> 0x01d7, LOOP:3: B:112:0x01c9->B:113:0x01cb, LOOP_END, TryCatch #7 {all -> 0x01d7, blocks: (B:111:0x01bf, B:113:0x01cb, B:116:0x01da), top: B:193:0x01bf }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x029a A[Catch: all -> 0x02a4, LOOP:2: B:185:0x0291->B:168:0x029a, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x02a4, blocks: (B:166:0x0291, B:168:0x029a), top: B:185:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x024f -> B:143:0x0254). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x0251 -> B:143:0x0254). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0182 -> B:88:0x015c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runInputScheduler(kotlin.coroutines.Continuation r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.Network.runInputScheduler(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final <R> R runThenDrainDeferrals(Function0 function0) {
        R r = (R) function0.invoke();
        this.deferScopeImpl.drainDeferrals();
        return r;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDeactivation(PushNode pushNode) {
        this.deactivations.addLast(pushNode);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDispatchedOutput(ContinuationInterceptor continuationInterceptor, Function0 function0) {
        Object arrayDeque;
        MutableScatterMap mutableScatterMap = this.outputsByDispatcher;
        if (continuationInterceptor == null) {
            continuationInterceptor = Dispatchers.getUnconfined();
        }
        int iFindInsertIndex = mutableScatterMap.findInsertIndex(continuationInterceptor);
        if (iFindInsertIndex < 0) {
            arrayDeque = new ArrayDeque();
            int i = ~iFindInsertIndex;
            mutableScatterMap.keys[i] = continuationInterceptor;
            mutableScatterMap.values[i] = arrayDeque;
        } else {
            arrayDeque = mutableScatterMap.values[iFindInsertIndex];
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                mutableScatterMap.keys[iFindInsertIndex] = continuationInterceptor;
                mutableScatterMap.values[iFindInsertIndex] = arrayDeque;
            }
        }
        ((ArrayDeque) arrayDeque).addLast(function0);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public void scheduleMuxMover(MuxDeferredNode muxDeferredNode) {
        this.muxMovers.addLast(muxDeferredNode);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public void scheduleOutput(Output output) {
        this.fastOutputs.addLast(output);
    }

    public final <R> Deferred transaction(String str, Function1 function1) {
        CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred(JobKt.getJob(this.coroutineScope.getCoroutineContext()));
        if (CoroutineScopeKt.isActive(this.coroutineScope)) {
            this.inputScheduleChan.mo11133trySendJP2dKIU(new ScheduledAction(str, CompletableDeferred, function1));
            return CompletableDeferred;
        }
        Job.Key key = Job.Key;
        CompletableDeferred.cancel(null);
        return CompletableDeferred;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public SchedulerImpl getCompactor() {
        return this.compactor;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public SchedulerImpl getScheduler() {
        return this.scheduler;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDeactivation(Output output) {
        this.outputDeactivations.addLast(output);
    }
}
