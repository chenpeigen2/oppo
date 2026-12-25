package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DistinctFlowImpl implements Flow {
    public final Function2 areEquivalent;
    public final Function1 keySelector;
    private final Flow upstream;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.DistinctFlowImpl$collect$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $collector;
        public /* synthetic */ Ref$ObjectRef $previousKey;
        public /* synthetic */ DistinctFlowImpl this$0;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Type inference failed for: r9v3, types: [T, java.lang.Object] */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                kotlin.jvm.internal.Ref$ObjectRef r0 = r7.$previousKey
                kotlinx.coroutines.flow.DistinctFlowImpl r1 = r7.this$0
                boolean r2 = r9 instanceof kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                if (r2 == 0) goto L17
                r2 = r9
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r2 = (kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r2 = new kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                r2.<init>(r7, r9)
            L1c:
                java.lang.Object r9 = r2.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L34
                if (r4 != r5) goto L2d
                kotlin.ResultKt.throwOnFailure(r9)
                goto L6e
            L2d:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L34:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlin.jvm.functions.Function1 r9 = r1.keySelector
                java.lang.Object r9 = r9.invoke(r8)
                T r4 = r0.element
                kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL
                if (r4 == r6) goto L55
                kotlin.jvm.functions.Function2 r1 = r1.areEquivalent
                java.lang.Object r1 = r1.invoke(r4, r9)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L52
                goto L55
            L52:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L55:
                r0.element = r9
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$collector
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r2.L$0 = r0
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r2.L$1 = r9
                r2.label = r5
                java.lang.Object r7 = r7.emit(r8, r2)
                if (r7 != r3) goto L6e
                return r3
            L6e:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.DistinctFlowImpl.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public DistinctFlowImpl(Flow flow, Function1 function1, Function2 function2) {
        this.upstream = flow;
        this.keySelector = function1;
        this.areEquivalent = function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.Symbol] */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = NullSurrogateKt.NULL;
        Flow flow = this.upstream;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$previousKey = ref$ObjectRef;
        anonymousClass2.$collector = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
