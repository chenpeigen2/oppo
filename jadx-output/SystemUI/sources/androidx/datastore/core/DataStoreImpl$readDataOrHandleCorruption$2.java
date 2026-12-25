package androidx.datastore.core;

import androidx.tracing.PropagationToken;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DataStoreImpl$readDataOrHandleCorruption$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $getVersion;
    final /* synthetic */ boolean $hasWriteFileLock;
    final /* synthetic */ PropagationToken $readOrHandleCorruptionToken;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function2 $getVersion;
        final /* synthetic */ boolean $hasWriteFileLock;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ DataStoreImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes5.dex */
        final class C00421 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $getVersion;
            int I$0;
            Object L$0;
            Object L$1;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ DataStoreImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00421(DataStoreImpl dataStoreImpl, Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dataStoreImpl;
                this.$getVersion = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00421 c00421 = new C00421(this.this$0, this.$getVersion, continuation);
                c00421.Z$0 = ((Boolean) obj).booleanValue();
                return c00421;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C00421) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                int i;
                boolean z = this.Z$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DataStoreImpl dataStoreImpl = this.this$0;
                    this.Z$0 = z;
                    this.label = 1;
                    obj = DataStoreImpl.access$readDataFromFileOrDefault(dataStoreImpl, this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = this.I$0;
                    obj2 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    return new Data(obj2, i, ((Number) obj).intValue());
                }
                ResultKt.throwOnFailure(obj);
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Function2 function2 = this.$getVersion;
                Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                this.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                this.L$1 = obj;
                this.Z$0 = z;
                this.I$0 = iHashCode;
                this.label = 2;
                Object objInvoke = function2.invoke(boolBoxBoolean, this);
                if (objInvoke != coroutine_suspended) {
                    Object obj3 = obj;
                    obj = objInvoke;
                    obj2 = obj3;
                    i = iHashCode;
                    return new Data(obj2, i, ((Number) obj).intValue());
                }
                return coroutine_suspended;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2$1$2, reason: invalid class name */
        /* loaded from: classes5.dex */
        final class AnonymousClass2 extends SuspendLambda implements Function1 {
            final /* synthetic */ Function2 $getVersion;
            final /* synthetic */ boolean $hasWriteFileLock;
            final /* synthetic */ Ref$ObjectRef<Object> $newData;
            final /* synthetic */ Ref$IntRef $version;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ DataStoreImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Ref$ObjectRef ref$ObjectRef, DataStoreImpl dataStoreImpl, Ref$IntRef ref$IntRef, Function2 function2, boolean z, Continuation continuation) {
                super(1, continuation);
                this.$newData = ref$ObjectRef;
                this.this$0 = dataStoreImpl;
                this.$version = ref$IntRef;
                this.$getVersion = function2;
                this.$hasWriteFileLock = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass2(this.$newData, this.this$0, this.$version, this.$getVersion, this.$hasWriteFileLock, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Ref$IntRef ref$IntRef;
                Object obj2;
                Ref$ObjectRef<Object> ref$ObjectRef;
                T t;
                Ref$IntRef ref$IntRef2;
                Object obj3;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                } catch (CorruptionException e) {
                    Ref$IntRef ref$IntRef3 = this.$version;
                    DataStoreImpl dataStoreImpl = this.this$0;
                    Object obj4 = this.$newData.element;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                    this.L$1 = ref$IntRef3;
                    this.label = 3;
                    Object objWriteData$datastore_core = dataStoreImpl.writeData$datastore_core(obj4, true, this);
                    if (objWriteData$datastore_core != coroutine_suspended) {
                        ref$IntRef = ref$IntRef3;
                        obj2 = objWriteData$datastore_core;
                    }
                }
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ref$ObjectRef = this.$newData;
                    DataStoreImpl dataStoreImpl2 = this.this$0;
                    this.L$0 = ref$ObjectRef;
                    this.label = 1;
                    Object objAccess$readDataFromFileOrDefault = DataStoreImpl.access$readDataFromFileOrDefault(dataStoreImpl2, this);
                    t = objAccess$readDataFromFileOrDefault;
                    if (objAccess$readDataFromFileOrDefault == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i == 2) {
                        ref$IntRef2 = (Ref$IntRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj3 = obj;
                        ref$IntRef2.element = ((Number) obj3).intValue();
                        return Unit.INSTANCE;
                    }
                    if (i != 3) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ref$IntRef = (Ref$IntRef) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    ref$IntRef.element = ((Number) obj2).intValue();
                    return Unit.INSTANCE;
                }
                ref$ObjectRef = (Ref$ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t = obj;
                ref$ObjectRef.element = t;
                ref$IntRef2 = this.$version;
                Function2 function2 = this.$getVersion;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$hasWriteFileLock);
                this.L$0 = ref$IntRef2;
                this.label = 2;
                Object objInvoke = function2.invoke(boolBoxBoolean, this);
                obj3 = objInvoke;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ref$IntRef2.element = ((Number) obj3).intValue();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DataStoreImpl dataStoreImpl, Continuation continuation, Function2 function2, boolean z) {
            super(1, continuation);
            this.$hasWriteFileLock = z;
            this.this$0 = dataStoreImpl;
            this.$getVersion = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation, this.$getVersion, this.$hasWriteFileLock);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0072 A[Catch: CorruptionException -> 0x004d, TryCatch #0 {CorruptionException -> 0x004d, blocks: (B:17:0x0048, B:44:0x00b8, B:22:0x0055, B:39:0x0096, B:23:0x0059, B:33:0x0072, B:35:0x0078, B:26:0x0060, B:29:0x0066, B:41:0x00a2), top: B:64:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0100  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws androidx.datastore.core.CorruptionException {
            /*
                Method dump skipped, instructions count: 275
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataOrHandleCorruption$2(DataStoreImpl dataStoreImpl, PropagationToken propagationToken, boolean z, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dataStoreImpl;
        this.$readOrHandleCorruptionToken = propagationToken;
        this.$hasWriteFileLock = z;
        this.$getVersion = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DataStoreImpl$readDataOrHandleCorruption$2(this.this$0, this.$readOrHandleCorruptionToken, this.$hasWriteFileLock, this.$getVersion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$readDataOrHandleCorruption$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        PropagationToken propagationToken = this.$readOrHandleCorruptionToken;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null, this.$getVersion, this.$hasWriteFileLock);
        this.label = 1;
        Object objTrace = DataStoreTracer_androidKt.trace(null, "DataStore.readDataOrHandleCorruption", propagationToken, anonymousClass1, this);
        return objTrace == coroutine_suspended ? coroutine_suspended : objTrace;
    }
}
