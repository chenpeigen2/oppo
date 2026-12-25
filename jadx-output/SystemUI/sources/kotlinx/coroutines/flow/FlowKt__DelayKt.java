package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.selects.SelectImplementation;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class FlowKt__DelayKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $delayMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation continuation) {
            super(2, continuation);
            this.$delayMillis = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delayMillis, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0050 -> B:15:0x0035). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L25
                if (r2 == r5) goto L21
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                goto L21
            L16:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L1d:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L46
            L21:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L35
            L25:
                kotlin.ResultKt.throwOnFailure(r9)
                long r6 = r8.$delayMillis
                r8.L$0 = r0
                r8.label = r5
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
                if (r9 != r1) goto L35
                goto L52
            L35:
                kotlinx.coroutines.channels.SendChannel r9 = r0.getChannel()
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                r8.L$0 = r0
                r8.label = r4
                java.lang.Object r9 = r9.send(r2, r8)
                if (r9 != r1) goto L46
                goto L52
            L46:
                long r5 = r8.$delayMillis
                r8.L$0 = r0
                r8.label = r3
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r5, r8)
                if (r9 != r1) goto L35
            L52:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ long $periodMillis;
        final /* synthetic */ Flow $this_sample;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, Flow flow, Continuation continuation) {
            super(3, continuation);
            this.$periodMillis = j;
            this.$this_sample = flow;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$periodMillis, this.$this_sample, (Continuation) obj3);
            anonymousClass2.L$0 = (CoroutineScope) obj;
            anonymousClass2.L$1 = (FlowCollector) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref$ObjectRef ref$ObjectRef;
            ReceiveChannel receiveChannelFixedPeriodTicker;
            ReceiveChannel receiveChannel;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            FlowCollector flowCollector = (FlowCollector) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReceiveChannel receiveChannelProduce$default = ProduceKt.produce$default(coroutineScope, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1);
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                ref$ObjectRef = ref$ObjectRef2;
                receiveChannelFixedPeriodTicker = FlowKt.fixedPeriodTicker(coroutineScope, this.$periodMillis);
                receiveChannel = receiveChannelProduce$default;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                receiveChannelFixedPeriodTicker = (ReceiveChannel) this.L$4;
                ref$ObjectRef = (Ref$ObjectRef) this.L$3;
                receiveChannel = (ReceiveChannel) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            while (ref$ObjectRef.element != NullSurrogateKt.DONE) {
                SelectImplementation selectImplementation = new SelectImplementation(getContext());
                selectImplementation.invoke(receiveChannel.getOnReceiveCatching(), new FlowKt__DelayKt$sample$2$1$1(ref$ObjectRef, receiveChannelFixedPeriodTicker, null));
                selectImplementation.invoke(receiveChannelFixedPeriodTicker.getOnReceive(), new FlowKt__DelayKt$sample$2$1$2(null, ref$ObjectRef, flowCollector));
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = flowCollector;
                this.L$2 = receiveChannel;
                this.L$3 = ref$ObjectRef;
                this.L$4 = receiveChannelFixedPeriodTicker;
                this.L$5 = SpillingKt.nullOutSpilledVariable(selectImplementation);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                if (selectImplementation.doSelect(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final <T> Flow debounce(Flow flow, long j) {
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m("Debounce timeout should not be negative");
            return null;
        }
        if (j == 0) {
            return flow;
        }
        FlowKt__DelayKt$$ExternalSyntheticLambda1 flowKt__DelayKt$$ExternalSyntheticLambda1 = new FlowKt__DelayKt$$ExternalSyntheticLambda1();
        flowKt__DelayKt$$ExternalSyntheticLambda1.f$0 = j;
        VarHandle.storeStoreFence();
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt$debounceInternal$1(flowKt__DelayKt$$ExternalSyntheticLambda1, flow, null));
    }

    /* renamed from: debounce-HG0u8IE, reason: not valid java name */
    public static final <T> Flow m11152debounceHG0u8IE(Flow flow, long j) {
        return FlowKt.debounce(flow, DelayKt.m11126toDelayMillisLRDsOJo(j));
    }

    public static final <T> Flow debounceDuration(Flow flow, Function1 function1) {
        FlowKt__DelayKt$$ExternalSyntheticLambda0 flowKt__DelayKt$$ExternalSyntheticLambda0 = new FlowKt__DelayKt$$ExternalSyntheticLambda0();
        flowKt__DelayKt$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt$debounceInternal$1(flowKt__DelayKt$$ExternalSyntheticLambda0, flow, null));
    }

    public static final ReceiveChannel fixedPeriodTicker(CoroutineScope coroutineScope, long j) {
        return ProduceKt.produce$default(coroutineScope, 0, new AnonymousClass1(j, null), 1);
    }

    public static final <T> Flow sample(Flow flow, long j) {
        if (j > 0) {
            return FlowCoroutineKt.scopedFlow(new AnonymousClass2(j, flow, null));
        }
        Path$$ExternalSyntheticBUOutline0.m("Sample period should be positive");
        return null;
    }

    /* renamed from: sample-HG0u8IE, reason: not valid java name */
    public static final <T> Flow m11153sampleHG0u8IE(Flow flow, long j) {
        return FlowKt.sample(flow, DelayKt.m11126toDelayMillisLRDsOJo(j));
    }

    /* renamed from: timeout-HG0u8IE, reason: not valid java name */
    public static final <T> Flow m11154timeoutHG0u8IE(Flow flow, long j) {
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt$timeoutInternal$1(j, flow, null));
    }

    public static final <T> Flow debounce(Flow flow, Function1 function1) {
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt$debounceInternal$1(function1, flow, null));
    }
}
