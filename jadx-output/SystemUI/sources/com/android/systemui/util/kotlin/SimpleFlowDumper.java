package com.android.systemui.util.kotlin;

import android.util.IndentingPrintWriter;
import com.android.systemui.recordissue.IssueRecordingState;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SimpleFlowDumper implements FlowDumper {
    private final ConcurrentHashMap<String, StateFlow> stateFlowMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, SharedFlow> sharedFlowMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Pair<String, String>, Object> flowCollectionMap = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.SimpleFlowDumper$dumpWhileCollecting$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $dumpName;
        final /* synthetic */ Flow $this_dumpWhileCollecting;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SimpleFlowDumper this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.SimpleFlowDumper$dumpWhileCollecting$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        public final class C06161 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Pair $mapKey;
            public /* synthetic */ SimpleFlowDumper this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                SimpleFlowDumper simpleFlowDumper = this.this$0;
                simpleFlowDumper.flowCollectionMap.put(this.$mapKey, obj == null ? "null" : obj);
                simpleFlowDumper.onMapKeysChanged(true);
                Object objEmit = this.$$this$flow.emit(obj, continuation);
                return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, SimpleFlowDumper simpleFlowDumper, Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$dumpName = str;
            this.this$0 = simpleFlowDumper;
            this.$this_dumpWhileCollecting = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$dumpName, this.this$0, this.$this_dumpWhileCollecting, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair;
            Throwable th;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pair = (Pair) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.flowCollectionMap.remove(pair);
                    this.this$0.onMapKeysChanged(false);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    this.this$0.flowCollectionMap.remove(pair);
                    this.this$0.onMapKeysChanged(false);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            Pair pair2 = TuplesKt.to(this.$dumpName, this.this$0.getIdString(flowCollector));
            try {
                Flow flow = this.$this_dumpWhileCollecting;
                SimpleFlowDumper simpleFlowDumper = this.this$0;
                C06161 c06161 = new C06161();
                c06161.this$0 = simpleFlowDumper;
                c06161.$mapKey = pair2;
                c06161.$$this$flow = flowCollector;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = pair2;
                this.label = 1;
                if (flow.collect(c06161, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair = pair2;
                this.this$0.flowCollectionMap.remove(pair);
                this.this$0.onMapKeysChanged(false);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                pair = pair2;
                th = th3;
                this.this$0.flowCollectionMap.remove(pair);
                this.this$0.onMapKeysChanged(false);
                throw th;
            }
        }
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        Set<Map.Entry> setEntrySet = MapsKt__MapsJVMKt.toSortedMap(this.stateFlowMap).entrySet();
        indentingPrintWriter.append("StateFlow (value)").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(setEntrySet.size());
        indentingPrintWriter.increaseIndent();
        try {
            for (Map.Entry entry : setEntrySet) {
                indentingPrintWriter.append((String) entry.getKey()).append('=').println(((StateFlow) entry.getValue()).getValue());
            }
            indentingPrintWriter.decreaseIndent();
            Set<Map.Entry> setEntrySet2 = MapsKt__MapsJVMKt.toSortedMap(this.sharedFlowMap).entrySet();
            indentingPrintWriter.append("SharedFlow (replayCache)").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(setEntrySet2.size());
            indentingPrintWriter.increaseIndent();
            try {
                for (Map.Entry entry2 : setEntrySet2) {
                    indentingPrintWriter.append((String) entry2.getKey()).append('=').println(((SharedFlow) entry2.getValue()).getReplayCache());
                }
                indentingPrintWriter.decreaseIndent();
                SimpleFlowDumper$dumpFlows$$inlined$compareBy$1 simpleFlowDumper$dumpFlows$$inlined$compareBy$1 = new SimpleFlowDumper$dumpFlows$$inlined$compareBy$1();
                SimpleFlowDumper$dumpFlows$$inlined$thenBy$1 simpleFlowDumper$dumpFlows$$inlined$thenBy$1 = new SimpleFlowDumper$dumpFlows$$inlined$thenBy$1();
                simpleFlowDumper$dumpFlows$$inlined$thenBy$1.$this_thenBy = simpleFlowDumper$dumpFlows$$inlined$compareBy$1;
                VarHandle.storeStoreFence();
                Set<Map.Entry> setEntrySet3 = MapsKt__MapsJVMKt.toSortedMap(this.flowCollectionMap, simpleFlowDumper$dumpFlows$$inlined$thenBy$1).entrySet();
                indentingPrintWriter.append("Flow (latest)").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(setEntrySet3.size());
                indentingPrintWriter.increaseIndent();
                try {
                    for (Map.Entry entry3 : setEntrySet3) {
                        Pair pair = (Pair) entry3.getKey();
                        indentingPrintWriter.append((CharSequence) pair.getFirst()).append('=').println(entry3.getValue());
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends SharedFlow> F dumpReplayCache(F f, String str) {
        this.sharedFlowMap.put(str, f);
        onMapKeysChanged(true);
        return f;
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends StateFlow> F dumpValue(F f, String str) {
        this.stateFlowMap.put(str, f);
        onMapKeysChanged(true);
        return f;
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T> Flow dumpWhileCollecting(Flow flow, String str) {
        return kotlinx.coroutines.flow.FlowKt.flow(new AnonymousClass1(str, this, flow, null));
    }

    public final String getIdString(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public final boolean isNotEmpty() {
        return (this.stateFlowMap.isEmpty() && this.sharedFlowMap.isEmpty() && this.flowCollectionMap.isEmpty()) ? false : true;
    }

    public void onMapKeysChanged(boolean z) {
    }
}
