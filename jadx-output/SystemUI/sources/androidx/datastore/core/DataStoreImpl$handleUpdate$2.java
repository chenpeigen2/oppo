package androidx.datastore.core;

import androidx.datastore.core.Message;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DataStoreImpl$handleUpdate$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ Message.Update $update;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$handleUpdate$2(DataStoreImpl dataStoreImpl, Message.Update update, Continuation continuation) {
        super(1, continuation);
        this.this$0 = dataStoreImpl;
        this.$update = update;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DataStoreImpl$handleUpdate$2(this.this$0, this.$update, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DataStoreImpl$handleUpdate$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(1:(1:(6:6|31|7|22|27|28)(2:11|12))(1:13))(3:14|(0)|20)|17|29|18|(4:21|22|27|28)|20|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        r0 = r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L27
            if (r1 != r3) goto L21
            java.lang.Object r0 = r8.L$2
            kotlinx.coroutines.CompletableDeferred r0 = (kotlinx.coroutines.CompletableDeferred) r0
            java.lang.Object r1 = r8.L$1
            androidx.datastore.core.DataStoreImpl r1 = (androidx.datastore.core.DataStoreImpl) r1
            java.lang.Object r8 = r8.L$0
            androidx.tracing.PropagationToken r8 = (androidx.tracing.PropagationToken) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1f
            goto L74
        L1f:
            r8 = move-exception
            goto L7b
        L21:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r2
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3c
        L2b:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.datastore.core.DataStoreImpl r9 = r8.this$0
            r9.getClass()
            r8.label = r4
            java.lang.Object r9 = androidx.datastore.core.DataStoreTracer_androidKt.captureTraceToken(r2, r8)
            if (r9 != r0) goto L3c
            goto L72
        L3c:
            androidx.tracing.PropagationToken r9 = (androidx.tracing.PropagationToken) r9
            androidx.datastore.core.Message$Update r1 = r8.$update
            kotlinx.coroutines.CompletableDeferred r1 = r1.getAck()
            androidx.datastore.core.DataStoreImpl r4 = r8.this$0
            androidx.datastore.core.Message$Update r5 = r8.$update
            kotlin.coroutines.CoroutineContext r6 = r5.getCallerContext()     // Catch: java.lang.Throwable -> L79
            kotlin.coroutines.CoroutineContext r7 = r8.getContext()     // Catch: java.lang.Throwable -> L79
            kotlin.coroutines.CoroutineContext r6 = r6.plus(r7)     // Catch: java.lang.Throwable -> L79
            androidx.datastore.core.DataStoreImpl$handleUpdate$2$1$1 r7 = new androidx.datastore.core.DataStoreImpl$handleUpdate$2$1$1     // Catch: java.lang.Throwable -> L79
            r7.<init>(r4, r5, r9, r2)     // Catch: java.lang.Throwable -> L79
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Throwable -> L79
            r8.L$0 = r9     // Catch: java.lang.Throwable -> L79
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)     // Catch: java.lang.Throwable -> L79
            r8.L$1 = r9     // Catch: java.lang.Throwable -> L79
            r8.L$2 = r1     // Catch: java.lang.Throwable -> L79
            r9 = 0
            r8.I$0 = r9     // Catch: java.lang.Throwable -> L79
            r8.label = r3     // Catch: java.lang.Throwable -> L79
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r8)     // Catch: java.lang.Throwable -> L79
            if (r9 != r0) goto L73
        L72:
            return r0
        L73:
            r0 = r1
        L74:
            java.lang.Object r8 = kotlin.Result.m10817constructorimpl(r9)     // Catch: java.lang.Throwable -> L1f
            goto L83
        L79:
            r8 = move-exception
            r0 = r1
        L7b:
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m10817constructorimpl(r8)
        L83:
            boolean r8 = kotlinx.coroutines.CompletableDeferredKt.completeWith(r0, r8)
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$handleUpdate$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
