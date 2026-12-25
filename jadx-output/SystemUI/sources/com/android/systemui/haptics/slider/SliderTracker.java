package com.android.systemui.haptics.slider;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SliderTracker {
    private SliderState currentState = SliderState.IDLE;
    private final SliderEventProducer eventProducer;
    private Job job;
    private final CoroutineScope scope;
    private final SliderStateListener sliderListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.slider.SliderTracker$startTracking$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.haptics.slider.SliderTracker$startTracking$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01921 implements FlowCollector {
            public /* synthetic */ SliderTracker this$0;

            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.android.systemui.haptics.slider.SliderEvent r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    com.android.systemui.haptics.slider.SliderTracker r0 = r5.this$0
                    boolean r1 = r7 instanceof com.android.systemui.haptics.slider.SliderTracker$startTracking$1$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r7
                    com.android.systemui.haptics.slider.SliderTracker$startTracking$1$1$emit$1 r1 = (com.android.systemui.haptics.slider.SliderTracker$startTracking$1$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.haptics.slider.SliderTracker$startTracking$1$1$emit$1 r1 = new com.android.systemui.haptics.slider.SliderTracker$startTracking$1$1$emit$1
                    r1.<init>(r5, r7)
                L1a:
                    java.lang.Object r5 = r1.result
                    java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r1.label
                    r3 = 1
                    if (r2 == 0) goto L36
                    if (r2 != r3) goto L2f
                    java.lang.Object r6 = r1.L$0
                    com.android.systemui.haptics.slider.SliderEvent r6 = (com.android.systemui.haptics.slider.SliderEvent) r6
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L48
                L2f:
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                    r5 = 0
                    return r5
                L36:
                    kotlin.ResultKt.throwOnFailure(r5)
                    java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                    r1.L$0 = r5
                    r1.label = r3
                    java.lang.Object r5 = r0.iterateState(r6, r1)
                    if (r5 != r7) goto L48
                    return r7
                L48:
                    com.android.systemui.haptics.slider.SliderState r5 = r0.getCurrentState()
                    r0.executeOnState(r5)
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.slider.SliderTracker.AnonymousClass1.C01921.emit(com.android.systemui.haptics.slider.SliderEvent, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SliderTracker.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowProduceEvents = ((SliderStateProducer) SliderTracker.this.getEventProducer()).produceEvents();
                SliderTracker sliderTracker = SliderTracker.this;
                C01921 c01921 = new C01921();
                c01921.this$0 = sliderTracker;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowProduceEvents.collect(c01921, this) == coroutine_suspended) {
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

    public SliderTracker(CoroutineScope coroutineScope, SliderStateListener sliderStateListener, SliderEventProducer sliderEventProducer) {
        this.scope = coroutineScope;
        this.sliderListener = sliderStateListener;
        this.eventProducer = sliderEventProducer;
    }

    public abstract void executeOnState(SliderState sliderState);

    public final SliderState getCurrentState() {
        return this.currentState;
    }

    public final SliderEventProducer getEventProducer() {
        return this.eventProducer;
    }

    public final Job getJob() {
        return this.job;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final SliderStateListener getSliderListener() {
        return this.sliderListener;
    }

    public final boolean isTracking() {
        Job job = this.job;
        return (job == null || job == null || !job.isActive()) ? false : true;
    }

    public abstract Object iterateState(SliderEvent sliderEvent, Continuation continuation);

    public void resetState() {
        this.currentState = SliderState.IDLE;
    }

    public final void setCurrentState(SliderState sliderState) {
        this.currentState = sliderState;
    }

    public final void setJob(Job job) {
        this.job = job;
    }

    public final void startTracking() {
        this.job = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final void stopTracking() {
        Job job = this.job;
        if (job != null) {
            JobKt.cancel(job, "Stopped tracking slider state", null);
        }
        this.job = null;
        resetState();
    }
}
