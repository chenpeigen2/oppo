package com.android.app.tracing;

import android.os.Trace;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlowTracing {
    private static final String DEFAULT_ASYNC_TRACK_NAME = "FlowTracing";
    private static final String TAG = "FlowTracing";
    public static final FlowTracing INSTANCE = new FlowTracing();
    private static final AtomicInteger counter = new AtomicInteger(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.FlowTracing$traceAsCounter$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $counterName;
        final /* synthetic */ Function1 $valueToInt;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$counterName = str;
            this.$valueToInt = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$counterName, this.$valueToInt, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Number) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Number number = (Number) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (Trace.isEnabled()) {
                Trace.traceCounter(4096L, this.$counterName, ((Number) this.$valueToInt.invoke(number)).intValue());
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.FlowTracing$traceEach$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public final class C11402 extends SuspendLambda implements Function2 {
        final /* synthetic */ TraceStateLogger $stateLogger;
        final /* synthetic */ Function1 $valueToString;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11402(TraceStateLogger traceStateLogger, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$stateLogger = traceStateLogger;
            this.$valueToString = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C11402 c11402 = new C11402(this.$stateLogger, this.$valueToString, continuation);
            c11402.L$0 = obj;
            return c11402;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11402) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2 = this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$stateLogger.log((String) this.$valueToString.invoke(obj2));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.FlowTracing$traceEmissionCount$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$IntRef $count;
        final /* synthetic */ Lazy $trackName$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$IntRef ref$IntRef, Lazy lazy, Continuation continuation) {
            super(2, continuation);
            this.$count = ref$IntRef;
            this.$trackName$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$count, this.$trackName$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$count.element++;
            Lazy lazy = this.$trackName$delegate;
            FlowTracing flowTracing = FlowTracing.INSTANCE;
            Trace.traceCounter(4096L, (String) lazy.getValue(), this.$count.element);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.FlowTracing$traceEmissionCount$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    final class C11412 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$IntRef $count;
        final /* synthetic */ Lazy $trackName$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11412(Ref$IntRef ref$IntRef, Lazy lazy, Continuation continuation) {
            super(2, continuation);
            this.$count = ref$IntRef;
            this.$trackName$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C11412(this.$count, this.$trackName$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11412) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$count.element++;
            if (Trace.isEnabled()) {
                Lazy lazy = this.$trackName$delegate;
                FlowTracing flowTracing = FlowTracing.INSTANCE;
                Trace.traceCounter(4096L, (String) lazy.getValue(), this.$count.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.FlowTracing$tracedConflatedCallbackFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C11421 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ String $name;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11421(String str, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C11421 c11421 = new C11421(this.$name, this.$block, continuation);
            c11421.L$0 = obj;
            return c11421;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11421) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                r3 = 1
                r4 = -1
                if (r2 == 0) goto L29
                if (r2 != r3) goto L22
                int r0 = r10.I$2
                long r1 = r10.J$0
                java.lang.Object r3 = r10.L$2
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r10 = r10.L$1
                java.lang.String r10 = (java.lang.String) r10
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L20
                goto L77
            L20:
                r10 = move-exception
                goto L83
            L22:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                r10 = 0
                return r10
            L29:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.String r11 = r10.$name
                kotlin.jvm.functions.Function2 r2 = r10.$block
                boolean r5 = android.os.Trace.isEnabled()
                if (r5 == 0) goto L42
                java.util.concurrent.ThreadLocalRandom r5 = java.util.concurrent.ThreadLocalRandom.current()
                r6 = 2147483647(0x7fffffff, float:NaN)
                int r5 = r5.nextInt(r3, r6)
                goto L43
            L42:
                r5 = r4
            L43:
                java.lang.String r6 = "FlowTracing"
                r7 = 4096(0x1000, double:2.0237E-320)
                if (r5 == r4) goto L52
                java.lang.String r9 = "#CallbackFlowBlock"
                java.lang.String r11 = androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0.m(r11, r9)
                android.os.Trace.asyncTraceForTrackBegin(r7, r6, r11, r5)
            L52:
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L7f
                r10.L$0 = r11     // Catch: java.lang.Throwable -> L7f
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Throwable -> L7f
                r10.L$1 = r11     // Catch: java.lang.Throwable -> L7f
                r10.L$2 = r6     // Catch: java.lang.Throwable -> L7f
                r11 = 0
                r10.I$0 = r11     // Catch: java.lang.Throwable -> L7f
                r10.J$0 = r7     // Catch: java.lang.Throwable -> L7f
                r10.I$1 = r11     // Catch: java.lang.Throwable -> L7f
                r10.I$2 = r5     // Catch: java.lang.Throwable -> L7f
                r10.I$3 = r11     // Catch: java.lang.Throwable -> L7f
                r10.label = r3     // Catch: java.lang.Throwable -> L7f
                java.lang.Object r10 = r2.invoke(r0, r10)     // Catch: java.lang.Throwable -> L7f
                if (r10 != r1) goto L74
                return r1
            L74:
                r0 = r5
                r3 = r6
                r1 = r7
            L77:
                if (r0 == r4) goto L7c
                android.os.Trace.asyncTraceForTrackEnd(r1, r3, r0)
            L7c:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            L7f:
                r10 = move-exception
                r0 = r5
                r3 = r6
                r1 = r7
            L83:
                if (r0 == r4) goto L88
                android.os.Trace.asyncTraceForTrackEnd(r1, r3, r0)
            L88:
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.FlowTracing.C11421.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* renamed from: $r8$lambda$6Cygf9MwiLhXiWNs1t1k-ymhyDU, reason: not valid java name */
    public static String m4833$r8$lambda$6Cygf9MwiLhXiWNs1t1kymhyDU(Function0 function0, boolean z) {
        return function0.invoke() + "#emissionCount" + (z ? ListPopupWindow$$ExternalSyntheticOutline0.m(counter.addAndGet(1), "$") : "");
    }

    public final <T extends Number> Flow traceAsCounter(Flow flow, String str, boolean z, Function1 function1) {
        if (z) {
            flow = traceEmissionCount(flow, str, false);
        }
        return FlowKt.onEach(flow, new AnonymousClass2(str, function1, null));
    }

    public final <T> Flow traceEach(Flow flow, String str, boolean z, boolean z2, Function1 function1) {
        TraceStateLogger traceStateLogger = new TraceStateLogger(str, false, false, z, 6);
        if (z2) {
            flow = traceEmissionCount(flow, str, false);
        }
        return FlowKt.onEach(flow, new C11402(traceStateLogger, function1, null));
    }

    public final <T> Flow traceEmissionCount(Flow flow, String str, boolean z) {
        FlowTracing$$ExternalSyntheticLambda1 flowTracing$$ExternalSyntheticLambda1 = new FlowTracing$$ExternalSyntheticLambda1(0);
        flowTracing$$ExternalSyntheticLambda1.f$0 = str;
        flowTracing$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        return FlowKt.onEach(flow, new AnonymousClass1(new Ref$IntRef(), LazyKt__LazyJVMKt.lazy(flowTracing$$ExternalSyntheticLambda1), null));
    }

    public final Object tracedAwaitClose(ProducerScope producerScope, String str, Function0 function0, Continuation continuation) {
        FlowTracing$$ExternalSyntheticLambda0 flowTracing$$ExternalSyntheticLambda0 = new FlowTracing$$ExternalSyntheticLambda0();
        flowTracing$$ExternalSyntheticLambda0.f$0 = str;
        flowTracing$$ExternalSyntheticLambda0.f$1 = function0;
        VarHandle.storeStoreFence();
        Object objAwaitClose = ProduceKt.awaitClose(producerScope, flowTracing$$ExternalSyntheticLambda0, continuation);
        return objAwaitClose == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitClose : Unit.INSTANCE;
    }

    public final <T> Flow tracedConflatedCallbackFlow(String str, Function2 function2) {
        return traceEmissionCount(FlowKt.conflate(FlowKt.callbackFlow(new C11421(str, function2, null))), str, true);
    }

    public final <T> Flow traceEmissionCount(Flow flow, Function0 function0, boolean z) {
        FlowTracing$$ExternalSyntheticLambda1 flowTracing$$ExternalSyntheticLambda1 = new FlowTracing$$ExternalSyntheticLambda1(1);
        flowTracing$$ExternalSyntheticLambda1.f$0 = function0;
        flowTracing$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        return FlowKt.onEach(flow, new C11412(new Ref$IntRef(), LazyKt__LazyJVMKt.lazy(flowTracing$$ExternalSyntheticLambda1), null));
    }
}
