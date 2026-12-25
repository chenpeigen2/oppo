package androidx.room;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ThreadContextElementKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1 implements Runnable {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
    public /* synthetic */ Function2 $transactionBlock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CancellableContinuation $continuation;
        final /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
        final /* synthetic */ Function2 $transactionBlock;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RoomDatabase roomDatabase, CancellableContinuation cancellableContinuation, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_startTransactionCoroutine = roomDatabase;
            this.$continuation = cancellableContinuation;
            this.$transactionBlock = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Continuation continuation;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext.Element element = ((CoroutineScope) this.L$0).getCoroutineContext().get(ContinuationInterceptor.Key);
                element.getClass();
                ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) element;
                RoomDatabase roomDatabase = this.$this_startTransactionCoroutine;
                CoroutineContext coroutineContextPlus = continuationInterceptor.plus(new TransactionElement(continuationInterceptor));
                CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(ThreadContextElementKt.asContextElement(roomDatabase.getSuspendingTransactionContext(), coroutineContextPlus));
                CancellableContinuation cancellableContinuation = this.$continuation;
                Function2 function2 = this.$transactionBlock;
                this.L$0 = cancellableContinuation;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineContextPlus2, function2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                continuation = cancellableContinuation;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                continuation = (Continuation) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            continuation.resumeWith(Result.m10817constructorimpl(obj));
            return Unit.INSTANCE;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            BuildersKt.runBlocking(this.$continuation.getContext().minusKey(ContinuationInterceptor.Key), new AnonymousClass1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, null));
        } catch (Throwable th) {
            this.$continuation.cancel(th);
        }
    }
}
