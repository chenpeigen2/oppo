package com.android.systemui.util.kotlin;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class JavaAdapter {
    private final CoroutineScope applicationScope;
    private final CoroutineScope backgroundScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapter$alwaysCollectFlow$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer<Object> $consumer;
        final /* synthetic */ Flow $flow;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.JavaAdapter$alwaysCollectFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C06141 implements FlowCollector {
            public /* synthetic */ Consumer $consumer;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.$consumer.accept(obj);
                return Unit.INSTANCE;
            }
        }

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
                C06141 c06141 = new C06141();
                c06141.$consumer = consumer;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c06141, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapter$callSuspend$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C17391 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $arg;
        final /* synthetic */ Function1 $onCancel;
        final /* synthetic */ Function1 $onFailure;
        final /* synthetic */ Function1 $onSuccess;
        final /* synthetic */ Function2 $suspendFunction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17391(Function2 function2, Object obj, Function1 function1, Function1 function12, Function1 function13, Continuation continuation) {
            super(2, continuation);
            this.$suspendFunction = function2;
            this.$arg = obj;
            this.$onCancel = function1;
            this.$onFailure = function12;
            this.$onSuccess = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C17391(this.$suspendFunction, this.$arg, this.$onCancel, this.$onFailure, this.$onSuccess, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$suspendFunction;
                    Object obj2 = this.$arg;
                    this.label = 1;
                    obj = function2.invoke(obj2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$onSuccess.invoke(obj);
                this = Unit.INSTANCE;
                return this;
            } catch (CancellationException e) {
                this.$onCancel.invoke(e);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                this.$onFailure.invoke(th);
                return Unit.INSTANCE;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.JavaAdapter$runSuspend$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C17401 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $suspendFunction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17401(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$suspendFunction = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C17401(this.$suspendFunction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17401) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Function1 function1 = this.$suspendFunction;
            this.label = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    public JavaAdapter(CoroutineScope coroutineScope, CoroutineScope coroutineScope2) {
        this.applicationScope = coroutineScope;
        this.backgroundScope = coroutineScope2;
    }

    public final <T> Job alwaysCollectFlow(Flow flow, Consumer<T> consumer) {
        return CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(flow, consumer, null), 7);
    }

    public final <T> Job alwaysCollectFlowInBackground(Flow flow, Consumer<T> consumer) {
        return CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(flow, consumer, null), 7);
    }

    public final <T, R> Job callSuspend(Function2 function2, T t, Function1 function1, Function1 function12, Function1 function13) {
        return CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C17391(function2, t, function12, function13, function1, null), 7);
    }

    public final <R> Job runSuspend(Function1 function1, Function1 function12, Function1 function13, Function1 function14) {
        return callSuspend(new C17401(function1, null), Unit.INSTANCE, function12, function13, function14);
    }

    public final <T> StateFlow stateInApp(Flow flow, T t) {
        return stateInApp(flow, t, SharingStarted.Companion.getEagerly());
    }

    public final <T> StateFlow stateInApp(Flow flow, T t, SharingStarted sharingStarted) {
        return kotlinx.coroutines.flow.FlowKt.stateIn(flow, this.applicationScope, sharingStarted, t);
    }
}
