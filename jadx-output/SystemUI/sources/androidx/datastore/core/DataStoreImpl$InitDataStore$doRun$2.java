package androidx.datastore.core;

import androidx.datastore.core.DataStoreImpl;
import androidx.tracing.PropagationToken;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DataStoreImpl$InitDataStore$doRun$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ PropagationToken $readAndInitToken;
    int label;
    final /* synthetic */ DataStoreImpl this$0;
    final /* synthetic */ DataStoreImpl.InitDataStore this$1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        Object L$0;
        int label;
        final /* synthetic */ DataStoreImpl.InitDataStore this$0;
        final /* synthetic */ DataStoreImpl this$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DataStoreImpl.InitDataStore initDataStore, DataStoreImpl dataStoreImpl, Continuation continuation) {
            super(1, continuation);
            this.this$0 = initDataStore;
            this.this$1 = dataStoreImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.this$1, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
        
            if (r8 == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
        
            if (r8 == r0) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L1d
                if (r1 != r3) goto L17
                java.lang.Object r0 = r7.L$0
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L65
            L17:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r2
            L1d:
                java.lang.Object r0 = r7.L$0
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7a
            L25:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$2$1$getVersion$1 r8 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$2$1$getVersion$1
                androidx.datastore.core.DataStoreImpl r1 = r7.this$1
                r8.<init>(r1, r2)
                androidx.datastore.core.DataStoreImpl$InitDataStore r1 = r7.this$0
                java.util.List r1 = androidx.datastore.core.DataStoreImpl.InitDataStore.access$getInitTasks$p(r1)
                if (r1 == 0) goto L68
                androidx.datastore.core.DataStoreImpl$InitDataStore r1 = r7.this$0
                java.util.List r1 = androidx.datastore.core.DataStoreImpl.InitDataStore.access$getInitTasks$p(r1)
                r1.getClass()
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L47
                goto L68
            L47:
                androidx.datastore.core.DataStoreImpl r1 = r7.this$1
                androidx.datastore.core.InterProcessCoordinator r1 = androidx.datastore.core.DataStoreImpl.access$getCoordinator(r1)
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$2$1$initData$1 r4 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$2$1$initData$1
                androidx.datastore.core.DataStoreImpl r5 = r7.this$1
                androidx.datastore.core.DataStoreImpl$InitDataStore r6 = r7.this$0
                r4.<init>(r5, r8, r6, r2)
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$0 = r8
                r7.label = r3
                java.lang.Object r8 = r1.lock(r4, r7)
                if (r8 != r0) goto L65
                goto L79
            L65:
                androidx.datastore.core.Data r8 = (androidx.datastore.core.Data) r8
                goto L7c
            L68:
                androidx.datastore.core.DataStoreImpl r1 = r7.this$1
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$0 = r2
                r7.label = r4
                r2 = 0
                java.lang.Object r8 = androidx.datastore.core.DataStoreImpl.access$readDataOrHandleCorruption(r1, r2, r8, r7)
                if (r8 != r0) goto L7a
            L79:
                return r0
            L7a:
                androidx.datastore.core.Data r8 = (androidx.datastore.core.Data) r8
            L7c:
                androidx.datastore.core.DataStoreImpl r7 = r7.this$1
                androidx.datastore.core.DataStoreInMemoryCache r7 = androidx.datastore.core.DataStoreImpl.access$getInMemoryCache$p(r7)
                androidx.datastore.core.State r7 = r7.tryUpdate(r8)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$InitDataStore$doRun$2(DataStoreImpl dataStoreImpl, PropagationToken propagationToken, DataStoreImpl.InitDataStore initDataStore, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dataStoreImpl;
        this.$readAndInitToken = propagationToken;
        this.this$1 = initDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DataStoreImpl$InitDataStore$doRun$2(this.this$0, this.$readAndInitToken, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$InitDataStore$doRun$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        PropagationToken propagationToken = this.$readAndInitToken;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$1, this.this$0, null);
        this.label = 1;
        Object objTrace = DataStoreTracer_androidKt.trace(null, "DataStore.InitDataStore.doRun", propagationToken, anonymousClass1, this);
        return objTrace == coroutine_suspended ? coroutine_suspended : objTrace;
    }
}
