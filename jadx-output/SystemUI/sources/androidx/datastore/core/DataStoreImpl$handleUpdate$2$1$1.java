package androidx.datastore.core;

import androidx.datastore.core.Message;
import androidx.tracing.PropagationToken;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DataStoreImpl$handleUpdate$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PropagationToken $handleUpdateToken;
    final /* synthetic */ DataStoreImpl $this_runCatching;
    final /* synthetic */ Message.Update $update;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$handleUpdate$2$1$1(DataStoreImpl dataStoreImpl, Message.Update update, PropagationToken propagationToken, Continuation continuation) {
        super(2, continuation);
        this.$this_runCatching = dataStoreImpl;
        this.$update = update;
        this.$handleUpdateToken = propagationToken;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DataStoreImpl$handleUpdate$2$1$1(this.$this_runCatching, this.$update, this.$handleUpdateToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$handleUpdate$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        State currentState;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    currentState = (State) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i != 3) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        currentState = this.$this_runCatching.inMemoryCache.getCurrentState();
        if (currentState instanceof Data) {
            DataStoreImpl dataStoreImpl = this.$this_runCatching;
            Function2 transform = this.$update.getTransform();
            CoroutineContext callerContext = this.$update.getCallerContext();
            PropagationToken propagationToken = this.$handleUpdateToken;
            this.L$0 = SpillingKt.nullOutSpilledVariable(currentState);
            this.label = 1;
            Object objLock = dataStoreImpl.getCoordinator().lock(new DataStoreImpl$transformAndWrite$2(dataStoreImpl, propagationToken, null, callerContext, transform), this);
            if (objLock != coroutine_suspended) {
                return objLock;
            }
        } else {
            if (!(currentState instanceof ReadException) && !(currentState instanceof UnInitialized)) {
                if (currentState instanceof Final) {
                    throw ((Final) currentState).getFinalException();
                }
                if (currentState instanceof NoValueDataState) {
                    Path$$ExternalSyntheticBUOutline0.m$1(DataStoreImpl.BUG_MESSAGE);
                    return null;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (currentState != this.$update.getLastState()) {
                throw ((ReadException) currentState).getReadException();
            }
            DataStoreImpl dataStoreImpl2 = this.$this_runCatching;
            PropagationToken propagationToken2 = this.$handleUpdateToken;
            this.L$0 = SpillingKt.nullOutSpilledVariable(currentState);
            this.label = 2;
            dataStoreImpl2.getClass();
            Object objTrace = DataStoreTracer_androidKt.trace(null, "DataStore.readAndInitOrPropagateAndThrowFailure", propagationToken2, new DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2(dataStoreImpl2, null), this);
            if (objTrace != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objTrace = Unit.INSTANCE;
            }
            if (objTrace != coroutine_suspended) {
            }
        }
        DataStoreImpl dataStoreImpl3 = this.$this_runCatching;
        Function2 transform2 = this.$update.getTransform();
        CoroutineContext callerContext2 = this.$update.getCallerContext();
        PropagationToken propagationToken3 = this.$handleUpdateToken;
        this.L$0 = SpillingKt.nullOutSpilledVariable(currentState);
        this.label = 3;
        Object objLock2 = dataStoreImpl3.getCoordinator().lock(new DataStoreImpl$transformAndWrite$2(dataStoreImpl3, propagationToken3, null, callerContext2, transform2), this);
        return objLock2 == coroutine_suspended ? coroutine_suspended : objLock2;
    }
}
