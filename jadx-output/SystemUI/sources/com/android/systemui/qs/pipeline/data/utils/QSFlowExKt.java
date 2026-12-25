package com.android.systemui.qs.pipeline.data.utils;

import androidx.core.util.Consumer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class QSFlowExKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.utils.QSFlowExKt$collectFlow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer $callback;
        final /* synthetic */ Flow $flow;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_collectFlow;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.pipeline.data.utils.QSFlowExKt$collectFlow$1$1, reason: invalid class name and collision with other inner class name */
        final class C03511 extends SuspendLambda implements Function2 {
            final /* synthetic */ Consumer $callback;
            final /* synthetic */ Flow $flow;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.pipeline.data.utils.QSFlowExKt$collectFlow$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            public final class C03521 implements FlowCollector {
                public /* synthetic */ Consumer $callback;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Consumer consumer = this.$callback;
                    if (consumer != null) {
                        consumer.accept(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03511(Flow flow, Consumer consumer, Continuation continuation) {
                super(2, continuation);
                this.$flow = flow;
                this.$callback = consumer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03511(this.$flow, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03511) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$flow;
                    Consumer consumer = this.$callback;
                    C03521 c03521 = new C03521();
                    c03521.$callback = consumer;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c03521, this) == coroutine_suspended) {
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
        public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, Flow flow, Consumer consumer, Continuation continuation) {
            super(2, continuation);
            this.$this_collectFlow = lifecycle;
            this.$state = state;
            this.$flow = flow;
            this.$callback = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_collectFlow, this.$state, this.$flow, this.$callback, continuation);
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
                Lifecycle lifecycle = this.$this_collectFlow;
                Lifecycle.State state = this.$state;
                C03511 c03511 = new C03511(this.$flow, this.$callback, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c03511, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.pipeline.data.utils.QSFlowExKt$collectLatestWithLock$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $action;
        final /* synthetic */ Mutex $mutex;
        int I$0;
        int I$1;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Mutex mutex, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$mutex = mutex;
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$mutex, this.$action, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            Function2 function2;
            int i;
            Throwable th;
            Mutex mutex2;
            Object obj2 = this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = this.$mutex;
                    Function2 function22 = this.$action;
                    this.L$0 = obj2;
                    this.L$1 = mutex;
                    this.L$2 = function22;
                    this.I$0 = 0;
                    this.label = 1;
                    if (mutex.lock(null, this) != coroutine_suspended) {
                        function2 = function22;
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex2 = (Mutex) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                i = this.I$0;
                function2 = (Function2) this.L$2;
                Mutex mutex3 = (Mutex) this.L$1;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                this.L$1 = mutex;
                this.L$2 = null;
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 2;
                if (function2.invoke(obj2, this) != coroutine_suspended) {
                    mutex2 = mutex;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                Mutex mutex4 = mutex;
                th = th3;
                mutex2 = mutex4;
                mutex2.unlock(null);
                throw th;
            }
        }
    }

    public static final <T> void alwaysCollectFlow(Lifecycle lifecycle, Flow flow, CoroutineContext coroutineContext, Consumer consumer) {
        collectFlow$default(lifecycle, flow, coroutineContext, null, consumer, 4);
    }

    public static final <T> void collectFlow(Lifecycle lifecycle, Flow flow, CoroutineContext coroutineContext, Lifecycle.State state, Consumer consumer) {
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), coroutineContext, null, new AnonymousClass1(lifecycle, state, flow, consumer, null), 2);
    }

    public static /* synthetic */ void collectFlow$default(Lifecycle lifecycle, Flow flow, CoroutineContext coroutineContext, Lifecycle.State state, Consumer consumer, int i) {
        if ((i & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 4) != 0) {
            state = Lifecycle.State.CREATED;
        }
        if ((i & 8) != 0) {
            consumer = null;
        }
        collectFlow(lifecycle, flow, coroutineContext, state, consumer);
    }

    public static final <T> Object collectLatestWithLock(Flow flow, Mutex mutex, Function2 function2, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(flow, new AnonymousClass2(mutex, function2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final <T> void alwaysCollectFlow(Lifecycle lifecycle, Flow flow) {
        alwaysCollectFlow(lifecycle, flow, EmptyCoroutineContext.INSTANCE, null);
    }

    public static final <T> void alwaysCollectFlow(Lifecycle lifecycle, Flow flow, CoroutineContext coroutineContext) {
        alwaysCollectFlow(lifecycle, flow, coroutineContext, null);
    }

    public static final <T> void collectFlow(Lifecycle lifecycle, Flow flow, CoroutineContext coroutineContext) {
        collectFlow$default(lifecycle, flow, coroutineContext, null, null, 12);
    }

    public static final <T> void collectFlow(Lifecycle lifecycle, Flow flow, CoroutineContext coroutineContext, Lifecycle.State state) {
        collectFlow$default(lifecycle, flow, coroutineContext, state, null, 8);
    }

    public static final <T> void collectFlow(Lifecycle lifecycle, Flow flow) {
        collectFlow$default(lifecycle, flow, null, null, null, 14);
    }
}
