package com.android.systemui.util.kotlin;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class JavaAdapterKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$collectFlow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Consumer<Object> $consumer;
        final /* synthetic */ Flow $flow;
        final /* synthetic */ Lifecycle.State $state;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$collectFlow$1$1, reason: invalid class name and collision with other inner class name */
        final class C06151 extends SuspendLambda implements Function2 {
            final /* synthetic */ Consumer<Object> $consumer;
            final /* synthetic */ Flow $flow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06151(Flow flow, Consumer consumer, Continuation continuation) {
                super(2, continuation);
                this.$flow = flow;
                this.$consumer = consumer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C06151(this.$flow, this.$consumer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06151) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$flow;
                    Consumer<Object> consumer = this.$consumer;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(i2);
                    anonymousClass1.$consumer = consumer;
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
        public AnonymousClass1(Lifecycle.State state, Flow flow, Consumer consumer, Continuation continuation) {
            super(3, continuation);
            this.$state = state;
            this.$flow = flow;
            this.$consumer = consumer;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$state, this.$flow, this.$consumer, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = this.$state;
                C06151 c06151 = new C06151(this.$flow, this.$consumer, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c06151, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$collectFlow$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer<Object> $consumer;
        final /* synthetic */ Flow $flow;
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Lifecycle.State $state;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$collectFlow$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Consumer<Object> $consumer;
            final /* synthetic */ Flow $flow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Flow flow, Consumer consumer, Continuation continuation) {
                super(2, continuation);
                this.$flow = flow;
                this.$consumer = consumer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$flow, this.$consumer, continuation);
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
                    Flow flow = this.$flow;
                    Consumer<Object> consumer = this.$consumer;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(2);
                    anonymousClass1.$consumer = consumer;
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
        public AnonymousClass2(Lifecycle lifecycle, Lifecycle.State state, Flow flow, Consumer consumer, Continuation continuation) {
            super(2, continuation);
            this.$lifecycle = lifecycle;
            this.$state = state;
            this.$flow = flow;
            this.$consumer = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$lifecycle, this.$state, this.$flow, this.$consumer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$state;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$flow, this.$consumer, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$collectFlow$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer<Object> $consumer;
        final /* synthetic */ Flow $flow;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$collectFlow$3$1, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ Consumer $consumer;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$consumer.accept(obj);
                        break;
                    case 1:
                        this.$consumer.accept(obj);
                        break;
                    default:
                        this.$consumer.accept(obj);
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Flow flow, Consumer consumer, Continuation continuation) {
            super(2, continuation);
            this.$flow = flow;
            this.$consumer = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$flow, this.$consumer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$flow;
                Consumer<Object> consumer = this.$consumer;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.$consumer = consumer;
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$combineFlows$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17411 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ((Function2) this.receiver).invoke(obj, obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$combineFlows$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    final /* synthetic */ class C17422 extends FunctionReferenceImpl implements Function4 {
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return ((Function3) this.receiver).invoke(obj, obj2, obj3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$combineFlows$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17433 extends FunctionReferenceImpl implements Function5 {
        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return ((Function4) this.receiver).invoke(obj, obj2, obj3, obj4);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapterKt$combineFlows$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function6 {
        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return ((Function5) this.receiver).invoke(obj, obj2, obj3, obj4, obj5);
        }
    }

    public static final <T> Job collectFlow(Lifecycle lifecycle, Flow flow, Consumer<T> consumer, Lifecycle.State state) {
        return CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(lifecycle), null, null, null, new AnonymousClass2(lifecycle, state, flow, consumer, null), 7);
    }

    public static /* synthetic */ DisposableHandle collectFlow$default(View view, Flow flow, Consumer consumer, CoroutineContext coroutineContext, int i) {
        if ((i & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return collectFlow(view, flow, consumer, coroutineContext, Lifecycle.State.CREATED);
    }

    public static final <T1, T2, T3, T4, T5, R> Flow combineFlows(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function5 function5) {
        return kotlinx.coroutines.flow.FlowKt.combine(flow, flow2, flow3, flow4, flow5, new AnonymousClass4(6, function5, Intrinsics.Kotlin.class, "suspendConversion0", "combineFlows$suspendConversion0$2(Lkotlin/jvm/functions/Function5;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0));
    }

    public static final <A, B, C, R> Flow combineFlows(Flow flow, Flow flow2, Flow flow3, Function3 function3) {
        return kotlinx.coroutines.flow.FlowKt.combine(flow, flow2, flow3, new C17422(4, function3, Intrinsics.Kotlin.class, "suspendConversion0", "combineFlows$suspendConversion0$0(Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0));
    }

    public static final <T> DisposableHandle collectFlow(View view, Flow flow, Consumer<T> consumer, CoroutineContext coroutineContext) {
        return collectFlow$default(view, flow, consumer, coroutineContext, 16);
    }

    public static final <T1, T2, T3, T4, R> Flow combineFlows(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function4 function4) {
        return kotlinx.coroutines.flow.FlowKt.combine(flow, flow2, flow3, flow4, new C17433(5, function4, Intrinsics.Kotlin.class, "suspendConversion0", "combineFlows$suspendConversion0$1(Lkotlin/jvm/functions/Function4;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0));
    }

    public static final <T> DisposableHandle collectFlow(View view, Flow flow, Consumer<T> consumer, CoroutineContext coroutineContext, Lifecycle.State state) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(view, coroutineContext, new AnonymousClass1(state, flow, consumer, null), 2);
    }

    public static final <T> Job collectFlow(Lifecycle lifecycle, Flow flow, Consumer<T> consumer) {
        return collectFlow(lifecycle, flow, consumer, Lifecycle.State.CREATED);
    }

    public static final <T> DisposableHandle collectFlow(View view, Flow flow, Consumer<T> consumer) {
        return collectFlow$default(view, flow, consumer, null, 24);
    }

    public static final <A, B, R> Flow combineFlows(Flow flow, Flow flow2, Function2 function2) {
        return kotlinx.coroutines.flow.FlowKt.combine(flow, flow2, new C17411(3, function2, Intrinsics.Kotlin.class, "suspendConversion0", "combineFlows$suspendConversion0(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0));
    }

    public static final <T> Job collectFlow(CoroutineScope coroutineScope, Flow flow, Consumer<T> consumer) {
        return collectFlow(coroutineScope, coroutineScope.getCoroutineContext(), flow, consumer);
    }

    public static final <T> Job collectFlow(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Flow flow, Consumer<T> consumer) {
        return CoroutineTracingKt.launchTraced$default(CoroutineScopeKt.plus(coroutineScope, coroutineContext), null, null, null, new AnonymousClass3(flow, consumer, null), 7);
    }

    public static final <T1, T2, T3, T4, T5, T6, R> Flow combineFlows(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Flow flow6, Function6 function6) {
        Flow[] flowArr = {flow, flow2, flow3, flow4, flow5, flow6};
        JavaAdapterKt$combineFlows$$inlined$combine$1 javaAdapterKt$combineFlows$$inlined$combine$1 = new JavaAdapterKt$combineFlows$$inlined$combine$1();
        javaAdapterKt$combineFlows$$inlined$combine$1.$flows$inlined = flowArr;
        javaAdapterKt$combineFlows$$inlined$combine$1.$callee$inlined = function6;
        VarHandle.storeStoreFence();
        return javaAdapterKt$combineFlows$$inlined$combine$1;
    }
}
