package kotlinx.coroutines.flow;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlowMerge;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import kotlinx.coroutines.internal.SystemPropsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class FlowKt__MergeKt {
    public static final int DEFAULT_CONCURRENCY = SystemPropsKt.systemProp(FlowKt.DEFAULT_CONCURRENCY_PROPERTY_NAME, 16, 1, Integer.MAX_VALUE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2 $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function2 function2, Continuation continuation) {
            super(3, continuation);
            this.$transform = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, (Continuation) obj3);
            anonymousClass1.L$0 = (FlowCollector) obj;
            anonymousClass1.L$1 = obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r3, (kotlinx.coroutines.flow.Flow) r7, r6) == r2) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = r6.L$1
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r6.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L27
                if (r3 == r5) goto L1f
                if (r3 != r4) goto L18
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5e
            L18:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1f:
                java.lang.Object r3 = r6.L$2
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function2 r7 = r6.$transform
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r3
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r6.L$1 = r3
                r6.L$2 = r0
                r6.label = r5
                java.lang.Object r7 = r7.invoke(r1, r6)
                if (r7 != r2) goto L43
                goto L5d
            L43:
                r3 = r0
            L44:
                kotlinx.coroutines.flow.Flow r7 = (kotlinx.coroutines.flow.Flow) r7
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r6.L$1 = r0
                r0 = 0
                r6.L$2 = r0
                r6.label = r4
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.emitAll(r3, r7, r6)
                if (r6 != r2) goto L5e
            L5d:
                return r2
            L5e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__MergeKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1, reason: invalid class name and case insensitive filesystem */
    final class C23591 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2 $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23591(Function2 function2, Continuation continuation) {
            super(3, continuation);
            this.$transform = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C23591 c23591 = new C23591(this.$transform, (Continuation) obj3);
            c23591.L$0 = (FlowCollector) obj;
            c23591.L$1 = obj2;
            return c23591.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
        
            if (r3.emit(r7, r6) == r2) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = r6.L$1
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r6.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L27
                if (r3 == r5) goto L1f
                if (r3 != r4) goto L18
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5c
            L18:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1f:
                java.lang.Object r3 = r6.L$2
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function2 r7 = r6.$transform
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r3
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r6.L$1 = r3
                r6.L$2 = r0
                r6.label = r5
                java.lang.Object r7 = r7.invoke(r1, r6)
                if (r7 != r2) goto L43
                goto L5b
            L43:
                r3 = r0
            L44:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r6.L$1 = r0
                r0 = 0
                r6.L$2 = r0
                r6.label = r4
                java.lang.Object r6 = r3.emit(r7, r6)
                if (r6 != r2) goto L5c
            L5b:
                return r2
            L5c:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__MergeKt.C23591.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <T, R> Flow flatMapConcat(Flow flow, Function2 function2) {
        FlowKt__MergeKt$flatMapMerge$$inlined$map$1 flowKt__MergeKt$flatMapMerge$$inlined$map$1 = new FlowKt__MergeKt$flatMapMerge$$inlined$map$1(1);
        flowKt__MergeKt$flatMapMerge$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        flowKt__MergeKt$flatMapMerge$$inlined$map$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return FlowKt.flattenConcat(flowKt__MergeKt$flatMapMerge$$inlined$map$1);
    }

    public static final <T, R> Flow flatMapLatest(Flow flow, Function2 function2) {
        return FlowKt.transformLatest(flow, new AnonymousClass1(function2, null));
    }

    public static final <T, R> Flow flatMapMerge(Flow flow, int i, Function2 function2) {
        FlowKt__MergeKt$flatMapMerge$$inlined$map$1 flowKt__MergeKt$flatMapMerge$$inlined$map$1 = new FlowKt__MergeKt$flatMapMerge$$inlined$map$1(0);
        flowKt__MergeKt$flatMapMerge$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        flowKt__MergeKt$flatMapMerge$$inlined$map$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return FlowKt.flattenMerge(flowKt__MergeKt$flatMapMerge$$inlined$map$1, i);
    }

    public static final <T> Flow flattenConcat(Flow flow) {
        FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 = new FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1();
        flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1.$this_flattenConcat$inlined = flow;
        VarHandle.storeStoreFence();
        return flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;
    }

    public static final <T> Flow flattenMerge(Flow flow, int i) {
        if (i > 0) {
            return i == 1 ? FlowKt.flattenConcat(flow) : new ChannelFlowMerge(flow, i, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Expected positive concurrency level, but had "));
        return null;
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return DEFAULT_CONCURRENCY;
    }

    public static /* synthetic */ void getDEFAULT_CONCURRENCY$annotations() {
    }

    public static /* synthetic */ void getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations() {
    }

    public static final <T, R> Flow mapLatest(Flow flow, Function2 function2) {
        return FlowKt.transformLatest(flow, new C23591(function2, null));
    }

    public static final <T> Flow merge(Iterable<? extends Flow> iterable) {
        return new ChannelLimitedFlowMerge(iterable, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final <T, R> Flow transformLatest(Flow flow, Function3 function3) {
        return new ChannelFlowTransformLatest(function3, flow, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final <T> Flow merge(Flow... flowArr) {
        return FlowKt.merge((Iterable<? extends Flow>) ArraysKt___ArraysKt.asIterable(flowArr));
    }
}
