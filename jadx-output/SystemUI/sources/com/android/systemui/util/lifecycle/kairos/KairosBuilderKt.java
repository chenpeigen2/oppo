package com.android.systemui.util.lifecycle.kairos;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.State;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class KairosBuilderKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.lifecycle.kairos.KairosBuilderKt$buildColdConflatedFlow$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ CompletableDeferred $network;
        final /* synthetic */ State $state;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(State state, CompletableDeferred completableDeferred, Continuation continuation) {
            super(2, continuation);
            this.$state = state;
            this.$network = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$state, this.$network, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r4, r7, r6) == r1) goto L16;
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
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L29
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5e
            L16:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1d:
                java.lang.Object r2 = r6.L$2
                com.android.systemui.kairos.State r2 = (com.android.systemui.kairos.State) r2
                java.lang.Object r4 = r6.L$1
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L29:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.kairos.State r2 = r6.$state
                kotlinx.coroutines.CompletableDeferred r7 = r6.$network
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r5
                r6.L$1 = r0
                r6.L$2 = r2
                r6.label = r4
                java.lang.Object r7 = r7.await(r6)
                if (r7 != r1) goto L43
                goto L5d
            L43:
                r4 = r0
            L44:
                com.android.systemui.kairos.KairosNetwork r7 = (com.android.systemui.kairos.KairosNetwork) r7
                r5 = 0
                kotlinx.coroutines.flow.Flow r7 = com.android.systemui.kairos.ToColdFlowKt.toColdConflatedFlow(r2, r7, r5)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                r6.L$1 = r5
                r6.L$2 = r5
                r6.label = r3
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.emitAll(r4, r7, r6)
                if (r6 != r1) goto L5e
            L5d:
                return r1
            L5e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.lifecycle.kairos.KairosBuilderKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.lifecycle.kairos.KairosBuilderKt$buildColdConflatedFlow$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ CompletableDeferred $network;
        final /* synthetic */ Function1 $stateSpec;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Continuation continuation, Function1 function1, CompletableDeferred completableDeferred) {
            super(2, continuation);
            this.$stateSpec = function1;
            this.$network = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation, this.$stateSpec, this.$network);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r4, r7, r6) == r1) goto L16;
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
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L29
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5e
            L16:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1d:
                java.lang.Object r2 = r6.L$2
                kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                java.lang.Object r4 = r6.L$1
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L29:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function1 r2 = r6.$stateSpec
                kotlinx.coroutines.CompletableDeferred r7 = r6.$network
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r5
                r6.L$1 = r0
                r6.L$2 = r2
                r6.label = r4
                java.lang.Object r7 = r7.await(r6)
                if (r7 != r1) goto L43
                goto L5d
            L43:
                r4 = r0
            L44:
                com.android.systemui.kairos.KairosNetwork r7 = (com.android.systemui.kairos.KairosNetwork) r7
                r5 = 0
                kotlinx.coroutines.flow.Flow r7 = com.android.systemui.kairos.ToColdFlowKt.stateSpecToColdConflatedFlow(r2, r7, r5)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                r6.L$1 = r5
                r6.L$2 = r5
                r6.label = r3
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.emitAll(r4, r7, r6)
                if (r6 != r1) goto L5e
            L5d:
                return r1
            L5e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.lifecycle.kairos.KairosBuilderKt.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.lifecycle.kairos.KairosBuilderKt$buildColdConflatedFlow$6, reason: invalid class name */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ Events $events;
        final /* synthetic */ CompletableDeferred $network;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Events events, CompletableDeferred completableDeferred, Continuation continuation) {
            super(2, continuation);
            this.$events = events;
            this.$network = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$events, this.$network, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r4, r7, r6) == r1) goto L16;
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
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L29
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5e
            L16:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1d:
                java.lang.Object r2 = r6.L$2
                com.android.systemui.kairos.Events r2 = (com.android.systemui.kairos.Events) r2
                java.lang.Object r4 = r6.L$1
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L29:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.kairos.Events r2 = r6.$events
                kotlinx.coroutines.CompletableDeferred r7 = r6.$network
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r5
                r6.L$1 = r0
                r6.L$2 = r2
                r6.label = r4
                java.lang.Object r7 = r7.await(r6)
                if (r7 != r1) goto L43
                goto L5d
            L43:
                r4 = r0
            L44:
                com.android.systemui.kairos.KairosNetwork r7 = (com.android.systemui.kairos.KairosNetwork) r7
                r5 = 0
                kotlinx.coroutines.flow.Flow r7 = com.android.systemui.kairos.ToColdFlowKt.toColdConflatedFlow(r2, r7, r5)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                r6.L$1 = r5
                r6.L$2 = r5
                r6.label = r3
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.emitAll(r4, r7, r6)
                if (r6 != r1) goto L5e
            L5d:
                return r1
            L5e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.lifecycle.kairos.KairosBuilderKt.AnonymousClass6.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.lifecycle.kairos.KairosBuilderKt$buildColdConflatedFlow$8, reason: invalid class name */
    final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $eventsSpec;
        final /* synthetic */ CompletableDeferred $network;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(Continuation continuation, Function1 function1, CompletableDeferred completableDeferred) {
            super(2, continuation);
            this.$eventsSpec = function1;
            this.$network = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(continuation, this.$eventsSpec, this.$network);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r4, r7, r6) == r1) goto L16;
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
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L29
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5e
            L16:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1d:
                java.lang.Object r2 = r6.L$2
                kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                java.lang.Object r4 = r6.L$1
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L29:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function1 r2 = r6.$eventsSpec
                kotlinx.coroutines.CompletableDeferred r7 = r6.$network
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r5
                r6.L$1 = r0
                r6.L$2 = r2
                r6.label = r4
                java.lang.Object r7 = r7.await(r6)
                if (r7 != r1) goto L43
                goto L5d
            L43:
                r4 = r0
            L44:
                com.android.systemui.kairos.KairosNetwork r7 = (com.android.systemui.kairos.KairosNetwork) r7
                r5 = 0
                kotlinx.coroutines.flow.Flow r7 = com.android.systemui.kairos.ToColdFlowKt.eventsSpecToColdConflatedFlow(r2, r7, r5)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                r6.L$1 = r5
                r6.L$2 = r5
                r6.label = r3
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.emitAll(r4, r7, r6)
                if (r6 != r1) goto L5e
            L5d:
                return r1
            L5e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.lifecycle.kairos.KairosBuilderKt.AnonymousClass8.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <T> Flow buildColdConflatedFlow(KairosBuilder kairosBuilder, Events events) {
        CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
        KairosBuilderKt$$ExternalSyntheticLambda0 kairosBuilderKt$$ExternalSyntheticLambda0 = new KairosBuilderKt$$ExternalSyntheticLambda0(0);
        kairosBuilderKt$$ExternalSyntheticLambda0.f$0 = CompletableDeferred;
        VarHandle.storeStoreFence();
        kairosBuilder.onActivated(kairosBuilderKt$$ExternalSyntheticLambda0);
        return FlowKt.flow(new AnonymousClass6(events, CompletableDeferred, null));
    }

    public static final <T> Flow buildColdConflatedFlowFromEventsSpec(KairosBuilder kairosBuilder, Function1 function1) {
        CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
        KairosBuilderKt$$ExternalSyntheticLambda0 kairosBuilderKt$$ExternalSyntheticLambda0 = new KairosBuilderKt$$ExternalSyntheticLambda0(2);
        kairosBuilderKt$$ExternalSyntheticLambda0.f$0 = CompletableDeferred;
        VarHandle.storeStoreFence();
        kairosBuilder.onActivated(kairosBuilderKt$$ExternalSyntheticLambda0);
        return FlowKt.flow(new AnonymousClass8(null, function1, CompletableDeferred));
    }

    public static final <T> Flow buildColdConflatedFlowFromStateSpec(KairosBuilder kairosBuilder, Function1 function1) {
        CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
        KairosBuilderKt$$ExternalSyntheticLambda0 kairosBuilderKt$$ExternalSyntheticLambda0 = new KairosBuilderKt$$ExternalSyntheticLambda0(3);
        kairosBuilderKt$$ExternalSyntheticLambda0.f$0 = CompletableDeferred;
        VarHandle.storeStoreFence();
        kairosBuilder.onActivated(kairosBuilderKt$$ExternalSyntheticLambda0);
        return FlowKt.flow(new AnonymousClass4(null, function1, CompletableDeferred));
    }

    public static final <T> StateFlow buildStateFlow(KairosBuilder kairosBuilder, State state, CoroutineScope coroutineScope, SharingStarted sharingStarted, T t) {
        return FlowKt.stateIn(buildColdConflatedFlow(kairosBuilder, state), coroutineScope, sharingStarted, t);
    }

    public static final KairosBuilder kairosBuilder() {
        return new KairosBuilderImpl();
    }

    public static final <T> StateFlow buildStateFlow(KairosBuilder kairosBuilder, Function1 function1, CoroutineScope coroutineScope, SharingStarted sharingStarted, T t) {
        return FlowKt.stateIn(buildColdConflatedFlowFromStateSpec(kairosBuilder, function1), coroutineScope, sharingStarted, t);
    }

    public static final <T> Flow buildColdConflatedFlow(KairosBuilder kairosBuilder, State state) {
        CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
        KairosBuilderKt$$ExternalSyntheticLambda0 kairosBuilderKt$$ExternalSyntheticLambda0 = new KairosBuilderKt$$ExternalSyntheticLambda0(1);
        kairosBuilderKt$$ExternalSyntheticLambda0.f$0 = CompletableDeferred;
        VarHandle.storeStoreFence();
        kairosBuilder.onActivated(kairosBuilderKt$$ExternalSyntheticLambda0);
        return FlowKt.flow(new AnonymousClass2(state, CompletableDeferred, null));
    }
}
