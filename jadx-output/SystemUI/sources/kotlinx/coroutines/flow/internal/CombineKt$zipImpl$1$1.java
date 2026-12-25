package kotlinx.coroutines.flow.internal;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ThreadContextKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $flow;
    final /* synthetic */ Flow $flow2;
    final /* synthetic */ FlowCollector $this_unsafeFlow;
    final /* synthetic */ Function3 $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ CompletableJob $collectJob;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Job job = this.$collectJob;
            if (((JobSupport) job).isActive()) {
                job.cancel(new AbortFlowException(job));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $cnt;
        final /* synthetic */ CompletableJob $collectJob;
        final /* synthetic */ Flow $flow;
        final /* synthetic */ CoroutineContext $scopeContext;
        final /* synthetic */ ReceiveChannel $second;
        final /* synthetic */ FlowCollector $this_unsafeFlow;
        final /* synthetic */ Function3 $transform;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ Object $cnt;
            public /* synthetic */ CompletableJob $collectJob;
            public /* synthetic */ CoroutineContext $scopeContext;
            public /* synthetic */ ReceiveChannel $second;
            public /* synthetic */ FlowCollector $this_unsafeFlow;
            public /* synthetic */ Function3 $transform;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C10151 extends SuspendLambda implements Function2 {
                final /* synthetic */ CompletableJob $collectJob;
                final /* synthetic */ ReceiveChannel $second;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ Function3 $transform;
                final /* synthetic */ Object $value;
                Object L$0;
                Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10151(ReceiveChannel receiveChannel, FlowCollector flowCollector, Function3 function3, Object obj, CompletableJob completableJob, Continuation continuation) {
                    super(2, continuation);
                    this.$second = receiveChannel;
                    this.$this_unsafeFlow = flowCollector;
                    this.$transform = function3;
                    this.$value = obj;
                    this.$collectJob = completableJob;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C10151(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, this.$collectJob, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C10151) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
                
                    if (r1.emit(r11, r10) != r0) goto L32;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
                    /*
                        r10 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r10.label
                        r2 = 0
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        if (r1 == 0) goto L31
                        if (r1 == r5) goto L27
                        if (r1 == r4) goto L1d
                        if (r1 != r3) goto L17
                        kotlin.ResultKt.throwOnFailure(r11)
                        goto L83
                    L17:
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                        return r2
                    L1d:
                        java.lang.Object r1 = r10.L$1
                        kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                        java.lang.Object r4 = r10.L$0
                        kotlin.ResultKt.throwOnFailure(r11)
                        goto L72
                    L27:
                        kotlin.ResultKt.throwOnFailure(r11)
                        kotlinx.coroutines.channels.ChannelResult r11 = (kotlinx.coroutines.channels.ChannelResult) r11
                        java.lang.Object r11 = r11.m11143unboximpl()
                        goto L3f
                    L31:
                        kotlin.ResultKt.throwOnFailure(r11)
                        kotlinx.coroutines.channels.ReceiveChannel r11 = r10.$second
                        r10.label = r5
                        java.lang.Object r11 = r11.mo11130receiveCatchingJP2dKIU(r10)
                        if (r11 != r0) goto L3f
                        goto L82
                    L3f:
                        kotlinx.coroutines.CompletableJob r1 = r10.$collectJob
                        boolean r5 = r11 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
                        if (r5 == 0) goto L51
                        java.lang.Throwable r10 = kotlinx.coroutines.channels.ChannelResult.m11140exceptionOrNullimpl(r11)
                        if (r10 != 0) goto L50
                        kotlinx.coroutines.flow.internal.AbortFlowException r10 = new kotlinx.coroutines.flow.internal.AbortFlowException
                        r10.<init>(r1)
                    L50:
                        throw r10
                    L51:
                        kotlinx.coroutines.flow.FlowCollector r1 = r10.$this_unsafeFlow
                        kotlin.jvm.functions.Function3 r5 = r10.$transform
                        java.lang.Object r6 = r10.$value
                        kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL
                        if (r11 != r7) goto L5d
                        r7 = r2
                        goto L5e
                    L5d:
                        r7 = r11
                    L5e:
                        java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                        r10.L$0 = r8
                        r10.L$1 = r1
                        r10.label = r4
                        java.lang.Object r4 = r5.invoke(r6, r7, r10)
                        if (r4 != r0) goto L6f
                        goto L82
                    L6f:
                        r9 = r4
                        r4 = r11
                        r11 = r9
                    L72:
                        java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                        r10.L$0 = r4
                        r10.L$1 = r2
                        r10.label = r3
                        java.lang.Object r10 = r1.emit(r11, r10)
                        if (r10 != r0) goto L83
                    L82:
                        return r0
                    L83:
                        kotlin.Unit r10 = kotlin.Unit.INSTANCE
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.AnonymousClass2.AnonymousClass1.C10151.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r14
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1 r0 = (kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1 r0 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1
                    r0.<init>(r12, r14)
                L18:
                    java.lang.Object r14 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L30
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.throwOnFailure(r14)
                    goto L57
                L29:
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                    r12 = 0
                    return r12
                L30:
                    kotlin.ResultKt.throwOnFailure(r14)
                    kotlin.coroutines.CoroutineContext r14 = r12.$scopeContext
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r4 = r12.$cnt
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1 r5 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1
                    kotlinx.coroutines.channels.ReceiveChannel r6 = r12.$second
                    kotlinx.coroutines.flow.FlowCollector r7 = r12.$this_unsafeFlow
                    kotlin.jvm.functions.Function3 r8 = r12.$transform
                    kotlinx.coroutines.CompletableJob r10 = r12.$collectJob
                    r11 = 0
                    r9 = r13
                    r5.<init>(r6, r7, r8, r9, r10, r11)
                    java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                    r0.L$0 = r12
                    r0.label = r3
                    java.lang.Object r12 = kotlinx.coroutines.flow.internal.ChannelFlowKt.withContextUndispatched(r14, r2, r4, r5, r0)
                    if (r12 != r1) goto L57
                    return r1
                L57:
                    kotlin.Unit r12 = kotlin.Unit.INSTANCE
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.AnonymousClass2.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Flow flow, CoroutineContext coroutineContext, Object obj, ReceiveChannel receiveChannel, FlowCollector flowCollector, Function3 function3, CompletableJob completableJob, Continuation continuation) {
            super(2, continuation);
            this.$flow = flow;
            this.$scopeContext = coroutineContext;
            this.$cnt = obj;
            this.$second = receiveChannel;
            this.$this_unsafeFlow = flowCollector;
            this.$transform = function3;
            this.$collectJob = completableJob;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, this.$collectJob, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$flow;
                CoroutineContext coroutineContext = this.$scopeContext;
                Object obj2 = this.$cnt;
                ReceiveChannel receiveChannel = this.$second;
                FlowCollector flowCollector = this.$this_unsafeFlow;
                Function3 function3 = this.$transform;
                CompletableJob completableJob = this.$collectJob;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$scopeContext = coroutineContext;
                anonymousClass1.$cnt = obj2;
                anonymousClass1.$second = receiveChannel;
                anonymousClass1.$this_unsafeFlow = flowCollector;
                anonymousClass1.$transform = function3;
                anonymousClass1.$collectJob = completableJob;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1(Flow flow, Flow flow2, FlowCollector flowCollector, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$flow2 = flow;
        this.$flow = flow2;
        this.$this_unsafeFlow = flowCollector;
        this.$transform = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.$flow2, this.$flow, this.$this_unsafeFlow, this.$transform, continuation);
        combineKt$zipImpl$1$1.L$0 = obj;
        return combineKt$zipImpl$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CombineKt$zipImpl$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ReceiveChannel receiveChannel;
        CompletableJob completableJob;
        CoroutineContext coroutineContextPlus;
        Unit unit;
        AnonymousClass2 anonymousClass2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        ?? coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                completableJob = (CompletableJob) this.L$2;
                receiveChannel = (ReceiveChannel) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    coroutine_suspended = receiveChannel;
                } catch (AbortFlowException e) {
                    e = e;
                }
                coroutine_suspended.cancel(null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            ReceiveChannel receiveChannelProduce$default = ProduceKt.produce$default(coroutineScope, 0, new CombineKt$zipImpl$1$1$second$1(this.$flow2, null), 3);
            CompletableJob completableJobJob = JobKt.Job(null);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$collectJob = completableJobJob;
            VarHandle.storeStoreFence();
            ((SendChannel) receiveChannelProduce$default).invokeOnClose(anonymousClass1);
            try {
                CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
                Object objThreadContextElements = ThreadContextKt.threadContextElements(coroutineContext);
                coroutineContextPlus = coroutineScope.getCoroutineContext().plus(completableJobJob);
                unit = Unit.INSTANCE;
                anonymousClass2 = new AnonymousClass2(this.$flow, coroutineContext, objThreadContextElements, receiveChannelProduce$default, this.$this_unsafeFlow, this.$transform, completableJobJob, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = receiveChannelProduce$default;
                this.L$2 = completableJobJob;
                this.L$3 = SpillingKt.nullOutSpilledVariable(coroutineContext);
                this.L$4 = SpillingKt.nullOutSpilledVariable(objThreadContextElements);
                this.label = 1;
            } catch (AbortFlowException e2) {
                e = e2;
                receiveChannel = receiveChannelProduce$default;
                completableJob = completableJobJob;
            } catch (Throwable th) {
                th = th;
                coroutine_suspended = receiveChannelProduce$default;
                coroutine_suspended.cancel(null);
                throw th;
            }
            if (ChannelFlowKt.withContextUndispatched(coroutineContextPlus, unit, ThreadContextKt.threadContextElements(coroutineContextPlus), anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutine_suspended = receiveChannelProduce$default;
            coroutine_suspended.cancel(null);
            return Unit.INSTANCE;
            FlowExceptions_commonKt.checkOwnership(e, completableJob);
            coroutine_suspended = receiveChannel;
            coroutine_suspended.cancel(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
