package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2 extends SuspendLambda implements Function1 {
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2(DataStoreImpl dataStoreImpl, Continuation continuation) {
        super(1, continuation);
        this.this$0 = dataStoreImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r9 == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        if (r9 != r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        if (r1.runIfNeeded(r8) != r0) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L36
            if (r1 == r5) goto L32
            if (r1 == r4) goto L2e
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1f
            int r0 = r8.I$0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1c
            goto La2
        L1c:
            r9 = move-exception
            goto La9
        L1f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L26:
            java.lang.Object r1 = r8.L$0
            androidx.tracing.PropagationToken r1 = (androidx.tracing.PropagationToken) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L89
        L2e:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L67
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L54
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.datastore.core.DataStoreImpl r9 = r8.this$0
            kotlin.Lazy r9 = androidx.datastore.core.DataStoreImpl.access$getCoordinatorDelegate$p(r9)
            boolean r9 = r9.isInitialized()
            androidx.datastore.core.DataStoreImpl r1 = r8.this$0
            if (r9 == 0) goto L5b
            androidx.datastore.core.InterProcessCoordinator r9 = androidx.datastore.core.DataStoreImpl.access$getCoordinator(r1)
            r8.label = r5
            java.lang.Object r9 = r9.getVersion(r8)
            if (r9 != r0) goto L54
            goto La1
        L54:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            goto L8f
        L5b:
            r1.getClass()
            r8.label = r4
            java.lang.Object r9 = androidx.datastore.core.DataStoreTracer_androidKt.captureTraceToken(r6, r8)
            if (r9 != r0) goto L67
            goto La1
        L67:
            androidx.tracing.PropagationToken r9 = (androidx.tracing.PropagationToken) r9
            androidx.datastore.core.DataStoreImpl r1 = r8.this$0
            kotlinx.coroutines.CoroutineScope r1 = androidx.datastore.core.DataStoreImpl.access$getScope$p(r1)
            kotlin.coroutines.CoroutineContext r1 = r1.getCoroutineContext()
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2$preReadVersion$1 r4 = new androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2$preReadVersion$1
            androidx.datastore.core.DataStoreImpl r5 = r8.this$0
            r4.<init>(r5, r9, r6)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r8.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r8)
            if (r9 != r0) goto L89
            goto La1
        L89:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
        L8f:
            androidx.datastore.core.DataStoreImpl r1 = r8.this$0     // Catch: java.lang.Throwable -> La5
            androidx.datastore.core.DataStoreImpl$InitDataStore r1 = androidx.datastore.core.DataStoreImpl.access$getReadAndInit$p(r1)     // Catch: java.lang.Throwable -> La5
            r8.L$0 = r6     // Catch: java.lang.Throwable -> La5
            r8.I$0 = r9     // Catch: java.lang.Throwable -> La5
            r8.label = r2     // Catch: java.lang.Throwable -> La5
            java.lang.Object r8 = r1.runIfNeeded(r8)     // Catch: java.lang.Throwable -> La5
            if (r8 != r0) goto La2
        La1:
            return r0
        La2:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        La5:
            r0 = move-exception
            r7 = r0
            r0 = r9
            r9 = r7
        La9:
            androidx.datastore.core.DataStoreImpl r8 = r8.this$0
            androidx.datastore.core.DataStoreInMemoryCache r8 = androidx.datastore.core.DataStoreImpl.access$getInMemoryCache$p(r8)
            androidx.datastore.core.ReadException r1 = new androidx.datastore.core.ReadException
            r1.<init>(r9, r0)
            r8.tryUpdate(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
