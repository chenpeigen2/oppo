package androidx.datastore.core;

import androidx.tracing.PropagationToken;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DataStoreImpl$transformAndWrite$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ CoroutineContext $callerContext;
    final /* synthetic */ PropagationToken $token;
    final /* synthetic */ Function2 $transform;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$transformAndWrite$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ CoroutineContext $callerContext;
        final /* synthetic */ Function2 $transform;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ DataStoreImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DataStoreImpl dataStoreImpl, CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
            super(1, continuation);
            this.this$0 = dataStoreImpl;
            this.$callerContext = coroutineContext;
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$callerContext, this.$transform, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L42
                if (r1 == r6) goto L3e
                if (r1 == r5) goto L35
                if (r1 == r4) goto L29
                if (r1 != r3) goto L23
                java.lang.Object r0 = r13.L$2
                java.lang.Object r1 = r13.L$1
                androidx.tracing.PropagationToken r1 = (androidx.tracing.PropagationToken) r1
                java.lang.Object r13 = r13.L$0
                androidx.datastore.core.Data r13 = (androidx.datastore.core.Data) r13
                kotlin.ResultKt.throwOnFailure(r14)
                return r0
            L23:
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
                return r2
            L29:
                java.lang.Object r1 = r13.L$1
                androidx.tracing.PropagationToken r1 = (androidx.tracing.PropagationToken) r1
                java.lang.Object r4 = r13.L$0
                androidx.datastore.core.Data r4 = (androidx.datastore.core.Data) r4
                kotlin.ResultKt.throwOnFailure(r14)
                goto L8a
            L35:
                java.lang.Object r1 = r13.L$0
                androidx.datastore.core.Data r1 = (androidx.datastore.core.Data) r1
                kotlin.ResultKt.throwOnFailure(r14)
            L3c:
                r11 = r1
                goto L68
            L3e:
                kotlin.ResultKt.throwOnFailure(r14)
                goto L55
            L42:
                kotlin.ResultKt.throwOnFailure(r14)
                androidx.datastore.core.DataStoreImpl r14 = r13.this$0
                androidx.datastore.core.DataStoreImpl$transformAndWrite$2$1$curData$1 r1 = new androidx.datastore.core.DataStoreImpl$transformAndWrite$2$1$curData$1
                r1.<init>(r14, r2)
                r13.label = r6
                java.lang.Object r14 = androidx.datastore.core.DataStoreImpl.access$readDataOrHandleCorruption(r14, r6, r1, r13)
                if (r14 != r0) goto L55
                goto Lba
            L55:
                r1 = r14
                androidx.datastore.core.Data r1 = (androidx.datastore.core.Data) r1
                androidx.datastore.core.DataStoreImpl r14 = r13.this$0
                r14.getClass()
                r13.L$0 = r1
                r13.label = r5
                java.lang.Object r14 = androidx.datastore.core.DataStoreTracer_androidKt.captureTraceToken(r2, r13)
                if (r14 != r0) goto L3c
                goto Lba
            L68:
                r9 = r14
                androidx.tracing.PropagationToken r9 = (androidx.tracing.PropagationToken) r9
                kotlin.coroutines.CoroutineContext r14 = r13.$callerContext
                androidx.datastore.core.DataStoreImpl$transformAndWrite$2$1$newData$1 r7 = new androidx.datastore.core.DataStoreImpl$transformAndWrite$2$1$newData$1
                androidx.datastore.core.DataStoreImpl r8 = r13.this$0
                kotlin.jvm.functions.Function2 r10 = r13.$transform
                r12 = 0
                r7.<init>(r8, r9, r10, r11, r12)
                r13.L$0 = r11
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r13.L$1 = r1
                r13.label = r4
                java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r7, r13)
                if (r14 != r0) goto L88
                goto Lba
            L88:
                r1 = r9
                r4 = r11
            L8a:
                java.lang.Object r5 = r4.value
                if (r5 == 0) goto L93
                int r5 = r5.hashCode()
                goto L94
            L93:
                r5 = 0
            L94:
                int r7 = r4.hashCode
                if (r5 != r7) goto Lbc
                java.lang.Object r2 = r4.getValue()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r14)
                if (r2 != 0) goto Lbb
                androidx.datastore.core.DataStoreImpl r2 = r13.this$0
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r13.L$0 = r4
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r13.L$1 = r1
                r13.L$2 = r14
                r13.label = r3
                java.lang.Object r13 = r2.writeData$datastore_core(r14, r6, r13)
                if (r13 != r0) goto Lbb
            Lba:
                return r0
            Lbb:
                return r14
            Lbc:
                java.lang.String r13 = "Data in DataStore was mutated but DataStore is only compatible with Immutable types."
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$transformAndWrite$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$transformAndWrite$2(DataStoreImpl dataStoreImpl, PropagationToken propagationToken, Continuation continuation, CoroutineContext coroutineContext, Function2 function2) {
        super(1, continuation);
        this.this$0 = dataStoreImpl;
        this.$token = propagationToken;
        this.$callerContext = coroutineContext;
        this.$transform = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DataStoreImpl$transformAndWrite$2(this.this$0, this.$token, continuation, this.$callerContext, this.$transform);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DataStoreImpl$transformAndWrite$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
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
        this.this$0.getClass();
        PropagationToken propagationToken = this.$token;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$callerContext, this.$transform, null);
        this.label = 1;
        Object objTrace = DataStoreTracer_androidKt.trace(null, "DataStore.transformAndWrite", propagationToken, anonymousClass1, this);
        return objTrace == coroutine_suspended ? coroutine_suspended : objTrace;
    }
}
