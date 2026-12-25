package kotlinx.coroutines.flow;

import kotlin.Deprecated;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract /* synthetic */ class FlowKt__MigrationKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__MigrationKt$delayEach$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $timeMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation continuation) {
            super(2, continuation);
            this.$timeMillis = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$timeMillis, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$timeMillis;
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
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__MigrationKt$delayFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C23601 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $timeMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23601(long j, Continuation continuation) {
            super(2, continuation);
            this.$timeMillis = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23601(this.$timeMillis, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23601) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$timeMillis;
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
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ Object $fallback;
        final /* synthetic */ Function1 $predicate;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Object obj, Continuation continuation) {
            super(3, continuation);
            this.$predicate = function1;
            this.$fallback = obj;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$predicate, this.$fallback, (Continuation) obj3);
            anonymousClass2.L$0 = (FlowCollector) obj;
            anonymousClass2.L$1 = (Throwable) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Throwable th = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) this.$predicate.invoke(th)).booleanValue()) {
                    throw th;
                }
                Object obj2 = this.$fallback;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                this.label = 1;
                if (flowCollector.emit(obj2, this) == coroutine_suspended) {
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

    @Deprecated
    public static final <T> Flow cache(Flow flow) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T1, T2, R> Flow combineLatest(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt.combine(flow, flow2, function3);
    }

    @Deprecated
    public static final <T, R> Flow compose(Flow flow, Function1 function1) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T, R> Flow concatMap(Flow flow, Function1 function1) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow concatWith(Flow flow, T t) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow delayEach(Flow flow, long j) {
        return FlowKt.onEach(flow, new AnonymousClass1(j, null));
    }

    @Deprecated
    public static final <T> Flow delayFlow(Flow flow, long j) {
        return FlowKt.onStart(flow, new C23601(j, null));
    }

    @Deprecated
    public static final <T, R> Flow flatMap(Flow flow, Function2 function2) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow flatten(Flow flow) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> void forEach(Flow flow, Function2 function2) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow merge(Flow flow) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    public static final Void noImpl() {
        throw new UnsupportedOperationException("Not implemented, should not be called");
    }

    @Deprecated
    public static final <T> Flow observeOn(Flow flow, CoroutineContext coroutineContext) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow onErrorResume(Flow flow, Flow flow2) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow onErrorResumeNext(Flow flow, Flow flow2) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow onErrorReturn(Flow flow, T t, Function1 function1) {
        return FlowKt.m11148catch(flow, new AnonymousClass2(function1, t, null));
    }

    @Deprecated
    public static final <T> Flow publish(Flow flow) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow publishOn(Flow flow, CoroutineContext coroutineContext) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow replay(Flow flow) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T, R> Flow scanFold(Flow flow, R r, Function3 function3) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow scanReduce(Flow flow, Function3 function3) {
        return FlowKt.runningReduce(flow, function3);
    }

    @Deprecated
    public static final <T> Flow skip(Flow flow, int i) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow startWith(Flow flow, T t) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> void subscribe(Flow flow) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow subscribeOn(Flow flow, CoroutineContext coroutineContext) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T, R> Flow switchMap(Flow flow, Function2 function2) {
        return FlowKt.transformLatest(flow, new FlowKt__MigrationKt$switchMap$$inlined$flatMapLatest$1(function2, null));
    }

    @Deprecated
    public static final <T1, T2, T3, R> Flow combineLatest(Flow flow, Flow flow2, Flow flow3, Function4 function4) {
        return FlowKt.combine(flow, flow2, flow3, function4);
    }

    @Deprecated
    public static final <T> Flow concatWith(Flow flow, Flow flow2) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow publish(Flow flow, int i) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow replay(Flow flow, int i) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow startWith(Flow flow, Flow flow2) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> void subscribe(Flow flow, Function2 function2) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T1, T2, T3, T4, R> Flow combineLatest(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function5 function5) {
        return FlowKt.combine(flow, flow2, flow3, flow4, function5);
    }

    @Deprecated
    public static final <T1, T2, T3, T4, T5, R> Flow combineLatest(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function6 function6) {
        return FlowKt.combine(flow, flow2, flow3, flow4, flow5, function6);
    }

    @Deprecated
    public static final <T> void subscribe(Flow flow, Function2 function2, Function2 function22) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }

    @Deprecated
    public static final <T> Flow onErrorReturn(Flow flow, T t) {
        throw FlowKt__MigrationKt$$ExternalSyntheticOutline0.m();
    }
}
