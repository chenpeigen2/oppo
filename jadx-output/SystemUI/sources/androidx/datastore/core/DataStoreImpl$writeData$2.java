package androidx.datastore.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DataStoreImpl$writeData$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Object $newData;
    final /* synthetic */ Ref$IntRef $newVersion;
    final /* synthetic */ boolean $updateCache;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$writeData$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ WriteScope $$this$writeScope;
        final /* synthetic */ Object $newData;
        final /* synthetic */ Ref$IntRef $newVersion;
        final /* synthetic */ boolean $updateCache;
        Object L$0;
        int label;
        final /* synthetic */ DataStoreImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$IntRef ref$IntRef, DataStoreImpl dataStoreImpl, WriteScope writeScope, Object obj, boolean z, Continuation continuation) {
            super(1, continuation);
            this.$newVersion = ref$IntRef;
            this.this$0 = dataStoreImpl;
            this.$$this$writeScope = writeScope;
            this.$newData = obj;
            this.$updateCache = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.$newVersion, this.this$0, this.$$this$writeScope, this.$newData, this.$updateCache, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r6.writeData(r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4e
            L13:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                return r2
            L19:
                java.lang.Object r1 = r5.L$0
                kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref$IntRef) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L37
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.jvm.internal.Ref$IntRef r1 = r5.$newVersion
                androidx.datastore.core.DataStoreImpl r6 = r5.this$0
                androidx.datastore.core.InterProcessCoordinator r6 = androidx.datastore.core.DataStoreImpl.access$getCoordinator(r6)
                r5.L$0 = r1
                r5.label = r4
                java.lang.Object r6 = r6.incrementAndGetVersion(r5)
                if (r6 != r0) goto L37
                goto L4d
            L37:
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                r1.element = r6
                androidx.datastore.core.WriteScope r6 = r5.$$this$writeScope
                java.lang.Object r1 = r5.$newData
                r5.L$0 = r2
                r5.label = r3
                java.lang.Object r6 = r6.writeData(r1, r5)
                if (r6 != r0) goto L4e
            L4d:
                return r0
            L4e:
                boolean r6 = r5.$updateCache
                if (r6 == 0) goto L6e
                androidx.datastore.core.DataStoreImpl r6 = r5.this$0
                androidx.datastore.core.DataStoreInMemoryCache r6 = androidx.datastore.core.DataStoreImpl.access$getInMemoryCache$p(r6)
                androidx.datastore.core.Data r0 = new androidx.datastore.core.Data
                java.lang.Object r1 = r5.$newData
                if (r1 == 0) goto L63
                int r2 = r1.hashCode()
                goto L64
            L63:
                r2 = 0
            L64:
                kotlin.jvm.internal.Ref$IntRef r5 = r5.$newVersion
                int r5 = r5.element
                r0.<init>(r1, r2, r5)
                r6.tryUpdate(r0)
            L6e:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$writeData$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(DataStoreImpl dataStoreImpl, Ref$IntRef ref$IntRef, Object obj, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dataStoreImpl;
        this.$newVersion = ref$IntRef;
        this.$newData = obj;
        this.$updateCache = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(this.this$0, this.$newVersion, this.$newData, this.$updateCache, continuation);
        dataStoreImpl$writeData$2.L$0 = obj;
        return dataStoreImpl$writeData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$writeData$2) create((WriteScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WriteScope writeScope = (WriteScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getClass();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$newVersion, this.this$0, writeScope, this.$newData, this.$updateCache, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(writeScope);
            this.label = 1;
            if (DataStoreTracer_androidKt.trace(null, "DataStore.writeData", null, anonymousClass1, this) == coroutine_suspended) {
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
