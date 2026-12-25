package com.android.systemui.util.kotlin;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class FlowKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$emitOnStart$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$pairwise$3, reason: invalid class name */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(3, WithPrev.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new WithPrev(obj, obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$pairwise$6, reason: invalid class name */
    final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(3, WithPrev.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new WithPrev(obj, obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C17311 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $this_pairwiseBy;
        final /* synthetic */ Function3 $transform;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1, reason: invalid class name and collision with other inner class name */
        public final class C06061 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Ref$ObjectRef $previousValue;
            public /* synthetic */ Function3 $transform;

            /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
            
                if (r8.emit(r10, r1) != r2) goto L25;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                /*
                    r8 = this;
                    kotlin.jvm.internal.Ref$ObjectRef r0 = r8.$previousValue
                    boolean r1 = r10 instanceof com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r10
                    com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1 r1 = (com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1 r1 = new com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1
                    r1.<init>(r8, r10)
                L1a:
                    java.lang.Object r10 = r1.result
                    java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r3 = r1.label
                    r4 = 0
                    r5 = 2
                    r6 = 1
                    if (r3 == 0) goto L42
                    if (r3 == r6) goto L38
                    if (r3 != r5) goto L32
                    java.lang.Object r8 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r10)
                    r9 = r8
                    goto L72
                L32:
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                    return r4
                L38:
                    java.lang.Object r8 = r1.L$1
                    kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                    java.lang.Object r9 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L65
                L42:
                    kotlin.ResultKt.throwOnFailure(r10)
                    T r10 = r0.element
                    com.android.systemui.util.kotlin.NoValue r3 = com.android.systemui.util.kotlin.NoValue.INSTANCE
                    boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r3)
                    if (r10 != 0) goto L72
                    kotlinx.coroutines.flow.FlowCollector r10 = r8.$$this$flow
                    kotlin.jvm.functions.Function3 r8 = r8.$transform
                    T r3 = r0.element
                    r1.L$0 = r9
                    r1.L$1 = r10
                    r1.label = r6
                    java.lang.Object r8 = r8.invoke(r3, r9, r1)
                    if (r8 != r2) goto L62
                    goto L71
                L62:
                    r7 = r10
                    r10 = r8
                    r8 = r7
                L65:
                    r1.L$0 = r9
                    r1.L$1 = r4
                    r1.label = r5
                    java.lang.Object r8 = r8.emit(r10, r1)
                    if (r8 != r2) goto L72
                L71:
                    return r2
                L72:
                    r0.element = r9
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C17311.C06061.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17311(Flow flow, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_pairwiseBy = flow;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17311 c17311 = new C17311(this.$this_pairwiseBy, this.$transform, continuation);
            c17311.L$0 = obj;
            return c17311;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17311) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, com.android.systemui.util.kotlin.NoValue] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                ref$ObjectRefM.element = NoValue.INSTANCE;
                Flow flow = this.$this_pairwiseBy;
                Function3 function3 = this.$transform;
                C06061 c06061 = new C06061();
                c06061.$previousValue = ref$ObjectRefM;
                c06061.$$this$flow = flowCollector;
                c06061.$transform = function3;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                this.label = 1;
                if (flow.collect(c06061, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ Object $initialValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, Continuation continuation) {
            super(1, continuation);
            this.$initialValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass2(this.$initialValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return this.$initialValue;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3, reason: invalid class name and case insensitive filesystem */
    final class C17323 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $getInitialValue;
        final /* synthetic */ Flow $this_pairwiseBy;
        final /* synthetic */ Function3 $transform;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1, reason: invalid class name */
        /* loaded from: classes4.dex */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Ref$ObjectRef $previousValue;
            public /* synthetic */ Function3 $transform;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                /*
                    r8 = this;
                    kotlin.jvm.internal.Ref$ObjectRef r0 = r8.$previousValue
                    boolean r1 = r10 instanceof com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r10
                    com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1 r1 = (com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1 r1 = new com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1
                    r1.<init>(r8, r10)
                L1a:
                    java.lang.Object r10 = r1.result
                    java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r3 = r1.label
                    r4 = 0
                    r5 = 2
                    r6 = 1
                    if (r3 == 0) goto L41
                    if (r3 == r6) goto L37
                    if (r3 != r5) goto L31
                    java.lang.Object r8 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L68
                L31:
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                    return r4
                L37:
                    java.lang.Object r8 = r1.L$1
                    kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                    java.lang.Object r9 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L5a
                L41:
                    kotlin.ResultKt.throwOnFailure(r10)
                    kotlinx.coroutines.flow.FlowCollector r10 = r8.$$this$flow
                    kotlin.jvm.functions.Function3 r8 = r8.$transform
                    T r3 = r0.element
                    r1.L$0 = r9
                    r1.L$1 = r10
                    r1.label = r6
                    java.lang.Object r8 = r8.invoke(r3, r9, r1)
                    if (r8 != r2) goto L57
                    goto L66
                L57:
                    r7 = r10
                    r10 = r8
                    r8 = r7
                L5a:
                    r1.L$0 = r9
                    r1.L$1 = r4
                    r1.label = r5
                    java.lang.Object r8 = r8.emit(r10, r1)
                    if (r8 != r2) goto L67
                L66:
                    return r2
                L67:
                    r8 = r9
                L68:
                    r0.element = r8
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C17323.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17323(Function1 function1, Flow flow, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$getInitialValue = function1;
            this.$this_pairwiseBy = flow;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17323 c17323 = new C17323(this.$getInitialValue, this.$this_pairwiseBy, this.$transform, continuation);
            c17323.L$0 = obj;
            return c17323;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17323) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x006b, code lost:
        
            if (r8.collect(r2, r7) == r1) goto L16;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L2d
                if (r2 == r5) goto L21
                if (r2 != r4) goto L1b
                java.lang.Object r7 = r7.L$1
                kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L6e
            L1b:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r3
            L21:
                java.lang.Object r2 = r7.L$2
                kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
                java.lang.Object r5 = r7.L$1
                kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
                kotlin.ResultKt.throwOnFailure(r8)
                goto L43
            L2d:
                kotlin.jvm.internal.Ref$ObjectRef r2 = androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(r8)
                kotlin.jvm.functions.Function1 r8 = r7.$getInitialValue
                r7.L$0 = r0
                r7.L$1 = r2
                r7.L$2 = r2
                r7.label = r5
                java.lang.Object r8 = r8.invoke(r7)
                if (r8 != r1) goto L42
                goto L6d
            L42:
                r5 = r2
            L43:
                r2.element = r8
                kotlinx.coroutines.flow.Flow r8 = r7.$this_pairwiseBy
                com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1 r2 = new com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1
                kotlin.jvm.functions.Function3 r6 = r7.$transform
                r2.<init>()
                r2.$$this$flow = r0
                r2.$transform = r6
                r2.$previousValue = r5
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r7.L$1 = r0
                r7.L$2 = r3
                r7.label = r4
                java.lang.Object r7 = r8.collect(r2, r7)
                if (r7 != r1) goto L6e
            L6d:
                return r1
            L6e:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C17323.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$sample$1, reason: invalid class name and case insensitive filesystem */
    final class C17331 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $other;
        final /* synthetic */ Flow $this_sample;
        final /* synthetic */ Function3 $transform;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.FlowKt$sample$1$1, reason: invalid class name and collision with other inner class name */
        final class C06071 extends SuspendLambda implements Function2 {
            final /* synthetic */ FlowCollector $$this$flow;
            final /* synthetic */ Flow $other;
            final /* synthetic */ Flow $this_sample;
            final /* synthetic */ Function3 $transform;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.util.kotlin.FlowKt$sample$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            public final class C06081 implements FlowCollector {
                public /* synthetic */ FlowCollector $$this$flow;
                public /* synthetic */ Ref$ObjectRef $sampledRef;
                public /* synthetic */ Function3 $transform;

                /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
                
                    if (r8.emit(r2, r0) == r1) goto L24;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1 r0 = (com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1 r0 = new com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1
                        r0.<init>(r8, r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 0
                        r4 = 2
                        r5 = 1
                        if (r2 == 0) goto L43
                        if (r2 == r5) goto L33
                        if (r2 != r4) goto L2d
                        kotlin.ResultKt.throwOnFailure(r10)
                        goto L83
                    L2d:
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                        return r3
                    L33:
                        java.lang.Object r8 = r0.L$2
                        kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                        java.lang.Object r9 = r0.L$1
                        java.lang.Object r2 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r10)
                        r7 = r10
                        r10 = r9
                        r9 = r2
                        r2 = r7
                        goto L6c
                    L43:
                        kotlin.ResultKt.throwOnFailure(r10)
                        kotlin.jvm.internal.Ref$ObjectRef r10 = r8.$sampledRef
                        T r10 = r10.element
                        com.android.systemui.util.kotlin.NoValue r2 = com.android.systemui.util.kotlin.NoValue.INSTANCE
                        if (r10 == r2) goto L86
                        kotlinx.coroutines.flow.FlowCollector r2 = r8.$$this$flow
                        kotlin.jvm.functions.Function3 r8 = r8.$transform
                        java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                        r0.L$0 = r6
                        java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                        r0.L$1 = r6
                        r0.L$2 = r2
                        r0.label = r5
                        java.lang.Object r8 = r8.invoke(r9, r10, r0)
                        if (r8 != r1) goto L69
                        goto L82
                    L69:
                        r7 = r2
                        r2 = r8
                        r8 = r7
                    L6c:
                        java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                        r0.L$0 = r9
                        java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                        r0.L$1 = r9
                        r0.L$2 = r3
                        r0.label = r4
                        java.lang.Object r8 = r8.emit(r2, r0)
                        if (r8 != r1) goto L83
                    L82:
                        return r1
                    L83:
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    L86:
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C17331.C06071.C06081.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06071(Flow flow, Flow flow2, FlowCollector flowCollector, Function3 function3, Continuation continuation) {
                super(2, continuation);
                this.$this_sample = flow;
                this.$other = flow2;
                this.$$this$flow = flowCollector;
                this.$transform = function3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C06071 c06071 = new C06071(this.$this_sample, this.$other, this.$$this$flow, this.$transform, continuation);
                c06071.L$0 = obj;
                return c06071;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, com.android.systemui.util.kotlin.NoValue] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Job job;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                    ref$ObjectRefM.element = NoValue.INSTANCE;
                    Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, Dispatchers.getUnconfined(), CoroutineStart.UNDISPATCHED, new FlowKt$sample$1$1$job$1(this.$other, ref$ObjectRefM, null), 1);
                    Flow flow = this.$this_sample;
                    FlowCollector flowCollector = this.$$this$flow;
                    Function3 function3 = this.$transform;
                    C06081 c06081 = new C06081();
                    c06081.$sampledRef = ref$ObjectRefM;
                    c06081.$$this$flow = flowCollector;
                    c06081.$transform = function3;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                    this.L$2 = jobLaunchTraced$default;
                    this.label = 1;
                    if (flow.collect(c06081, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = jobLaunchTraced$default;
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    job = (Job) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                Job.Key key = Job.Key;
                job.cancel(null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17331(Flow flow, Flow flow2, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_sample = flow;
            this.$other = flow2;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17331 c17331 = new C17331(this.$this_sample, this.$other, this.$transform, continuation);
            c17331.L$0 = obj;
            return c17331;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17331) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C06071 c06071 = new C06071(this.$this_sample, this.$other, flowCollector, this.$transform, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(c06071, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$sample$2, reason: invalid class name and case insensitive filesystem */
    final class C17342 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C17342 c17342 = new C17342(3, (Continuation) obj3);
            c17342.L$0 = obj2;
            return c17342.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2 = this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$setChanges$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17353 extends AdaptedFunctionReference implements Function3 {
        public static final C17353 INSTANCE = new C17353();

        public C17353() {
            super(3, SetChanges.class, "<init>", "<init>(Ljava/util/Set;Ljava/util/Set;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new SetChanges((Set) obj, (Set) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$setChangesBy$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17361 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17361 c17361 = new C17361(2, continuation);
            c17361.L$0 = obj;
            return c17361;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17361) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Set setEmptySet = SetsKt__SetsKt.emptySet();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(setEmptySet, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$setChangesBy$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17372 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function3 $transform;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17372(Function3 function3, Continuation continuation) {
            super(3, continuation);
            this.$transform = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C17372 c17372 = new C17372(this.$transform, (Continuation) obj3);
            c17372.L$0 = (Set) obj;
            c17372.L$1 = (Set) obj2;
            return c17372.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set set = (Set) this.L$0;
            Set set2 = (Set) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Set setMinus = SetsKt___SetsKt.minus(set, (Iterable) set2);
            Set setMinus2 = SetsKt___SetsKt.minus(set2, (Iterable) set);
            Function3 function3 = this.$transform;
            this.L$0 = SpillingKt.nullOutSpilledVariable(set);
            this.L$1 = SpillingKt.nullOutSpilledVariable(set2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(setMinus);
            this.L$3 = SpillingKt.nullOutSpilledVariable(setMinus2);
            this.label = 1;
            Object objInvoke = function3.invoke(setMinus, setMinus2, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1, reason: invalid class name and case insensitive filesystem */
    final class C17381 extends SuspendLambda implements Function2 {
        final /* synthetic */ SystemClock $clock;
        final /* synthetic */ long $periodMs;
        final /* synthetic */ Flow $this_throttle;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1$1, reason: invalid class name and collision with other inner class name */
        final class C06101 extends SuspendLambda implements Function2 {
            final /* synthetic */ ProducerScope $$this$channelFlow;
            final /* synthetic */ SystemClock $clock;
            final /* synthetic */ long $periodMs;
            final /* synthetic */ Flow $this_throttle;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            public final class C06111 implements FlowCollector {
                public /* synthetic */ ProducerScope $$this$channelFlow;
                public /* synthetic */ CoroutineScope $$this$coroutineScope;
                public /* synthetic */ SystemClock $clock;
                public /* synthetic */ Ref$ObjectRef $delayJob;
                public /* synthetic */ CoroutineScope $outerScope;
                public /* synthetic */ long $periodMs;
                public /* synthetic */ Ref$LongRef $previousEmitTimeMs;
                public /* synthetic */ Ref$ObjectRef $sendJob;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                final class C06121 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ProducerScope $$this$channelFlow;
                    final /* synthetic */ SystemClock $clock;
                    final /* synthetic */ Object $it;
                    final /* synthetic */ CoroutineScope $outerScope;
                    final /* synthetic */ Ref$LongRef $previousEmitTimeMs;
                    final /* synthetic */ Ref$ObjectRef<Job> $sendJob;
                    final /* synthetic */ long $timeUntilNextEmit;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    final class C06131 extends SuspendLambda implements Function2 {
                        final /* synthetic */ ProducerScope $$this$channelFlow;
                        final /* synthetic */ SystemClock $clock;
                        final /* synthetic */ Object $it;
                        final /* synthetic */ Ref$LongRef $previousEmitTimeMs;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C06131(ProducerScope producerScope, Object obj, Ref$LongRef ref$LongRef, SystemClock systemClock, Continuation continuation) {
                            super(2, continuation);
                            this.$$this$channelFlow = producerScope;
                            this.$it = obj;
                            this.$previousEmitTimeMs = ref$LongRef;
                            this.$clock = systemClock;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C06131(this.$$this$channelFlow, this.$it, this.$previousEmitTimeMs, this.$clock, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C06131) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                ProducerScope producerScope = this.$$this$channelFlow;
                                Object obj2 = this.$it;
                                this.label = 1;
                                if (producerScope.send(obj2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            Ref$LongRef ref$LongRef = this.$previousEmitTimeMs;
                            ((SystemClockImpl) this.$clock).getClass();
                            ref$LongRef.element = android.os.SystemClock.elapsedRealtime();
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C06121(long j, Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, ProducerScope producerScope, Object obj, Ref$LongRef ref$LongRef, SystemClock systemClock, Continuation continuation) {
                        super(2, continuation);
                        this.$timeUntilNextEmit = j;
                        this.$sendJob = ref$ObjectRef;
                        this.$outerScope = coroutineScope;
                        this.$$this$channelFlow = producerScope;
                        this.$it = obj;
                        this.$previousEmitTimeMs = ref$LongRef;
                        this.$clock = systemClock;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C06121(this.$timeUntilNextEmit, this.$sendJob, this.$outerScope, this.$$this$channelFlow, this.$it, this.$previousEmitTimeMs, this.$clock, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C06121) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Type inference failed for: r10v1, types: [T, kotlinx.coroutines.Job] */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            long j = this.$timeUntilNextEmit;
                            this.label = 1;
                            if (DelayKt.delay(j, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this.$sendJob.element = CoroutineTracingKt.launchTraced$default(this.$outerScope, null, null, CoroutineStart.UNDISPATCHED, new C06131(this.$$this$channelFlow, this.$it, this.$previousEmitTimeMs, this.$clock, null), 3);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
                /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlinx.coroutines.Job] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r22, kotlin.coroutines.Continuation r23) {
                    /*
                        r21 = this;
                        r0 = r21
                        r1 = r23
                        kotlin.jvm.internal.Ref$ObjectRef r3 = r0.$sendJob
                        kotlin.jvm.internal.Ref$LongRef r7 = r0.$previousEmitTimeMs
                        kotlin.jvm.internal.Ref$ObjectRef r10 = r0.$delayJob
                        boolean r2 = r1 instanceof com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$emit$1
                        if (r2 == 0) goto L1d
                        r2 = r1
                        com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$emit$1 r2 = (com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$emit$1) r2
                        int r4 = r2.label
                        r5 = -2147483648(0xffffffff80000000, float:-0.0)
                        r6 = r4 & r5
                        if (r6 == 0) goto L1d
                        int r4 = r4 - r5
                        r2.label = r4
                        goto L22
                    L1d:
                        com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$emit$1 r2 = new com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$emit$1
                        r2.<init>(r0, r1)
                    L22:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r5 = r2.label
                        r6 = 0
                        r8 = 2
                        r9 = 1
                        if (r5 == 0) goto L46
                        if (r5 == r9) goto L40
                        if (r5 != r8) goto L3a
                        long r2 = r2.J$0
                        kotlin.ResultKt.throwOnFailure(r1)
                        goto Lc3
                    L3a:
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
                        return r6
                    L40:
                        java.lang.Object r5 = r2.L$0
                        kotlin.ResultKt.throwOnFailure(r1)
                        goto L67
                    L46:
                        kotlin.ResultKt.throwOnFailure(r1)
                        T r1 = r10.element
                        kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                        if (r1 == 0) goto L54
                        kotlinx.coroutines.Job$Key r5 = kotlinx.coroutines.Job.Key
                        r1.cancel(r6)
                    L54:
                        T r1 = r3.element
                        kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                        r5 = r22
                        if (r1 == 0) goto L67
                        r2.L$0 = r5
                        r2.label = r9
                        java.lang.Object r1 = r1.join(r2)
                        if (r1 != r4) goto L67
                        goto Lc1
                    L67:
                        r6 = r5
                        com.android.systemui.util.time.SystemClock r1 = r0.$clock
                        com.android.systemui.util.time.SystemClockImpl r1 = (com.android.systemui.util.time.SystemClockImpl) r1
                        r1.getClass()
                        long r11 = android.os.SystemClock.elapsedRealtime()
                        long r13 = r7.element
                        long r13 = r11 - r13
                        long r8 = r0.$periodMs
                        long r8 = r8 - r13
                        r22 = r6
                        r5 = 0
                        long r8 = java.lang.Math.max(r5, r8)
                        int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                        if (r1 <= 0) goto La8
                        kotlinx.coroutines.CoroutineScope r15 = r0.$$this$coroutineScope
                        com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$1 r19 = new com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$1
                        kotlinx.coroutines.CoroutineScope r4 = r0.$outerScope
                        kotlinx.coroutines.channels.ProducerScope r5 = r0.$$this$channelFlow
                        r1 = r8
                        com.android.systemui.util.time.SystemClock r8 = r0.$clock
                        r9 = 0
                        r6 = r22
                        r0 = r19
                        r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9)
                        r20 = 7
                        r16 = 0
                        r17 = 0
                        r18 = 0
                        kotlinx.coroutines.Job r0 = com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r15, r16, r17, r18, r19, r20)
                        r10.element = r0
                        goto Lc5
                    La8:
                        r6 = r22
                        kotlinx.coroutines.channels.ProducerScope r0 = r0.$$this$channelFlow
                        java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                        r2.L$0 = r1
                        r2.J$0 = r11
                        r2.J$1 = r13
                        r2.J$2 = r8
                        r1 = 2
                        r2.label = r1
                        java.lang.Object r0 = r0.send(r6, r2)
                        if (r0 != r4) goto Lc2
                    Lc1:
                        return r4
                    Lc2:
                        r2 = r11
                    Lc3:
                        r7.element = r2
                    Lc5:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C17381.C06101.C06111.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06101(Flow flow, SystemClock systemClock, long j, ProducerScope producerScope, Continuation continuation) {
                super(2, continuation);
                this.$this_throttle = flow;
                this.$clock = systemClock;
                this.$periodMs = j;
                this.$$this$channelFlow = producerScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C06101 c06101 = new C06101(this.$this_throttle, this.$clock, this.$periodMs, this.$$this$channelFlow, continuation);
                c06101.L$0 = obj;
                return c06101;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06101) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref$LongRef ref$LongRef = new Ref$LongRef();
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    Flow flow = this.$this_throttle;
                    SystemClock systemClock = this.$clock;
                    long j = this.$periodMs;
                    ProducerScope producerScope = this.$$this$channelFlow;
                    C06111 c06111 = new C06111();
                    c06111.$delayJob = ref$ObjectRef;
                    c06111.$sendJob = ref$ObjectRef2;
                    c06111.$clock = systemClock;
                    c06111.$previousEmitTimeMs = ref$LongRef;
                    c06111.$periodMs = j;
                    c06111.$$this$coroutineScope = coroutineScope;
                    c06111.$$this$channelFlow = producerScope;
                    c06111.$outerScope = coroutineScope;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(ref$LongRef);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(ref$ObjectRef);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(ref$ObjectRef2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (flow.collect(c06111, this) == coroutine_suspended) {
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
        public C17381(long j, SystemClock systemClock, Continuation continuation, Flow flow) {
            super(2, continuation);
            this.$this_throttle = flow;
            this.$clock = systemClock;
            this.$periodMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            Flow flow = this.$this_throttle;
            C17381 c17381 = new C17381(this.$periodMs, this.$clock, continuation, flow);
            c17381.L$0 = obj;
            return c17381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17381) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C06101 c06101 = new C06101(this.$this_throttle, this.$clock, this.$periodMs, producerScope, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(c06101, this) == coroutine_suspended) {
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

    public static final <T1, T2, T3, T4, T5, T6, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Flow flow6, Function7 function7) {
        Flow[] flowArr = {flow, flow2, flow3, flow4, flow5, flow6};
        FlowKt$mapDirect$$inlined$map$1 flowKt$mapDirect$$inlined$map$1 = new FlowKt$mapDirect$$inlined$map$1(1);
        flowKt$mapDirect$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        flowKt$mapDirect$$inlined$map$1.$callee$inlined = function7;
        VarHandle.storeStoreFence();
        return flowKt$mapDirect$$inlined$map$1;
    }

    public static final Flow emitOnStart(Flow flow) {
        return kotlinx.coroutines.flow.FlowKt.onStart(flow, new AnonymousClass1(2, null));
    }

    public static final <T, R> Flow mapDirect(Flow flow, Function1 function1) {
        Flow flowConflate = kotlinx.coroutines.flow.FlowKt.conflate(flow);
        FlowKt$mapDirect$$inlined$map$1 flowKt$mapDirect$$inlined$map$1 = new FlowKt$mapDirect$$inlined$map$1(0);
        flowKt$mapDirect$$inlined$map$1.$this_unsafeTransform$inlined = flowConflate;
        flowKt$mapDirect$$inlined$map$1.$callee$inlined = function1;
        VarHandle.storeStoreFence();
        return flowKt$mapDirect$$inlined$map$1;
    }

    public static final <T> Flow onSubscriberAdded(MutableSharedFlow mutableSharedFlow) {
        Flow flowPairwise = pairwise(mutableSharedFlow.getSubscriptionCount(), 0);
        FlowKt$onSubscriberAdded$$inlined$map$1 flowKt$onSubscriberAdded$$inlined$map$1 = new FlowKt$onSubscriberAdded$$inlined$map$1(1);
        flowKt$onSubscriberAdded$$inlined$map$1.$this_unsafeTransform$inlined = flowPairwise;
        VarHandle.storeStoreFence();
        FlowKt$onSubscriberAdded$$inlined$map$1 flowKt$onSubscriberAdded$$inlined$map$12 = new FlowKt$onSubscriberAdded$$inlined$map$1(0);
        flowKt$onSubscriberAdded$$inlined$map$12.$this_unsafeTransform$inlined = flowKt$onSubscriberAdded$$inlined$map$1;
        VarHandle.storeStoreFence();
        return flowKt$onSubscriberAdded$$inlined$map$12;
    }

    public static final <T> Flow pairwise(Flow flow) {
        return pairwiseBy(flow, AnonymousClass3.INSTANCE);
    }

    public static final <T, R> Flow pairwiseBy(Flow flow, Function3 function3) {
        return kotlinx.coroutines.flow.FlowKt.flow(new C17311(flow, function3, null));
    }

    public static final <A> Flow sample(Flow flow, Flow flow2) {
        return sample(flow, flow2, new C17342(3, null));
    }

    public static final <T> Flow setChanges(Flow flow, boolean z) {
        return setChangesBy(flow, C17353.INSTANCE, z);
    }

    public static final <T, R> Flow setChangesBy(Flow flow, Function3 function3, boolean z) {
        if (z) {
            flow = kotlinx.coroutines.flow.FlowKt.onStart(flow, new C17361(2, null));
        }
        return pairwiseBy(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(flow), new C17372(function3, null));
    }

    /* renamed from: slidingWindow-8Mi8wO0, reason: not valid java name */
    public static final <T> Flow m6896slidingWindow8Mi8wO0(Flow flow, long j, SystemClock systemClock) {
        return kotlinx.coroutines.flow.FlowKt.channelFlow(new FlowKt$slidingWindow$1(j, systemClock, null, flow));
    }

    public static final <T> Flow throttle(Flow flow, long j, SystemClock systemClock) {
        return kotlinx.coroutines.flow.FlowKt.channelFlow(new C17381(j, systemClock, null, flow));
    }

    public static final <S, T extends S> Flow pairwise(Flow flow, S s) {
        return pairwiseBy(flow, s, AnonymousClass6.INSTANCE);
    }

    public static final <S, T extends S, R> Flow pairwiseBy(Flow flow, S s, Function3 function3) {
        return pairwiseBy(flow, (Function1) new AnonymousClass2(s, null), function3);
    }

    public static final <S, T extends S, R> Flow pairwiseBy(Flow flow, Function1 function1, Function3 function3) {
        return kotlinx.coroutines.flow.FlowKt.flow(new C17323(function1, flow, function3, null));
    }

    public static final <A, B, C> Flow sample(Flow flow, Flow flow2, Function3 function3) {
        return kotlinx.coroutines.flow.FlowKt.flow(new C17331(flow, flow2, function3, null));
    }

    public static final <T1, T2, T3, T4, T5, T6, T7, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Flow flow6, Flow flow7, Function8 function8) {
        Flow[] flowArr = {flow, flow2, flow3, flow4, flow5, flow6, flow7};
        FlowKt$mapDirect$$inlined$map$1 flowKt$mapDirect$$inlined$map$1 = new FlowKt$mapDirect$$inlined$map$1(2);
        flowKt$mapDirect$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        flowKt$mapDirect$$inlined$map$1.$callee$inlined = function8;
        VarHandle.storeStoreFence();
        return flowKt$mapDirect$$inlined$map$1;
    }

    public static final <T1, T2, T3, T4, T5, T6, T7, T8, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Flow flow6, Flow flow7, Flow flow8, Function9 function9) {
        Flow[] flowArr = {flow, flow2, flow3, flow4, flow5, flow6, flow7, flow8};
        FlowKt$mapDirect$$inlined$map$1 flowKt$mapDirect$$inlined$map$1 = new FlowKt$mapDirect$$inlined$map$1(3);
        flowKt$mapDirect$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        flowKt$mapDirect$$inlined$map$1.$callee$inlined = function9;
        VarHandle.storeStoreFence();
        return flowKt$mapDirect$$inlined$map$1;
    }

    public static final <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Flow flow6, Flow flow7, Flow flow8, Flow flow9, Function10 function10) {
        Flow[] flowArr = {flow, flow2, flow3, flow4, flow5, flow6, flow7, flow8, flow9};
        FlowKt$mapDirect$$inlined$map$1 flowKt$mapDirect$$inlined$map$1 = new FlowKt$mapDirect$$inlined$map$1(4);
        flowKt$mapDirect$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        flowKt$mapDirect$$inlined$map$1.$callee$inlined = function10;
        VarHandle.storeStoreFence();
        return flowKt$mapDirect$$inlined$map$1;
    }

    public static final <T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Flow flow6, Flow flow7, Flow flow8, Flow flow9, Flow flow10, Function11 function11) {
        Flow[] flowArr = {flow, flow2, flow3, flow4, flow5, flow6, flow7, flow8, flow9, flow10};
        FlowKt$mapDirect$$inlined$map$1 flowKt$mapDirect$$inlined$map$1 = new FlowKt$mapDirect$$inlined$map$1(5);
        flowKt$mapDirect$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        flowKt$mapDirect$$inlined$map$1.$callee$inlined = function11;
        VarHandle.storeStoreFence();
        return flowKt$mapDirect$$inlined$map$1;
    }
}
