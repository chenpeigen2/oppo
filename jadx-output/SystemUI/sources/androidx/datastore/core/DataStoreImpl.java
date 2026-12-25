package androidx.datastore.core;

import androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2;
import androidx.datastore.core.Message;
import androidx.datastore.core.UpdatingDataContextElement;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import androidx.tracing.PropagationToken;
import androidx.tracing.Tracer;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DataStoreImpl implements CurrentDataProviderStore {
    public static final String BUG_MESSAGE = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542";
    public static final Companion Companion = new Companion();
    public int collectorCounter;
    private Job collectorJob;
    private final Mutex collectorMutex;
    private final Lazy coordinatorDelegate;
    private final CorruptionHandler corruptionHandler;
    private final Flow data;
    private final DataStoreInMemoryCache inMemoryCache;
    private final InitDataStore readAndInit;
    private final CoroutineScope scope;
    private final Storage storage;
    private final Lazy storageConnectionDelegate;
    private final Tracer tracer;
    private final SimpleActor writeActor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InitDataStore extends RunOnce {
        private final CoroutineContext context;
        private List<? extends Function2> initTasks;

        public InitDataStore(List<? extends Function2> list, CoroutineContext coroutineContext) {
            this.context = coroutineContext;
            this.initTasks = CollectionsKt___CollectionsKt.toList(list);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r2, r6, r0) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.datastore.core.RunOnce
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object doRun(kotlin.coroutines.Continuation r8) {
            /*
                r7 = this;
                boolean r0 = r8 instanceof androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1
                if (r0 == 0) goto L13
                r0 = r8
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1 r0 = (androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1 r0 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1
                r0.<init>(r7, r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                androidx.datastore.core.DataStoreImpl r4 = androidx.datastore.core.DataStoreImpl.this
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L3d
                if (r2 == r6) goto L39
                if (r2 != r5) goto L33
                java.lang.Object r7 = r0.L$0
                androidx.tracing.PropagationToken r7 = (androidx.tracing.PropagationToken) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L64
            L33:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4c
            L3d:
                kotlin.ResultKt.throwOnFailure(r8)
                r4.getClass()
                r0.label = r6
                java.lang.Object r8 = androidx.datastore.core.DataStoreTracer_androidKt.captureTraceToken(r3, r0)
                if (r8 != r1) goto L4c
                goto L63
            L4c:
                androidx.tracing.PropagationToken r8 = (androidx.tracing.PropagationToken) r8
                kotlin.coroutines.CoroutineContext r2 = r7.context
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$2 r6 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$2
                r6.<init>(r4, r8, r7, r3)
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r7
                r0.label = r5
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r6, r0)
                if (r7 != r1) goto L64
            L63:
                return r1
            L64:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.InitDataStore.doRun(kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final CoroutineContext getContext() {
            return this.context;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$currentData$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataStoreImpl.this.currentData(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1, reason: invalid class name and case insensitive filesystem */
    final class C11181 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C11181(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataStoreImpl.this.readDataAndUpdateCache(false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function2 $getVersion;
        final /* synthetic */ boolean $requireLock;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, Function2 function2, boolean z) {
            super(1, continuation);
            this.$getVersion = function2;
            this.$requireLock = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return DataStoreImpl.this.new AnonymousClass3(continuation, this.$getVersion, this.$requireLock);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Object readException;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Throwable th2) {
                Function2 function2 = this.$getVersion;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$requireLock);
                this.L$0 = SpillingKt.nullOutSpilledVariable(th2);
                this.L$1 = th2;
                this.label = 2;
                Object objInvoke = function2.invoke(boolBoxBoolean, this);
                if (objInvoke != coroutine_suspended) {
                    th = th2;
                    obj = objInvoke;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DataStoreImpl dataStoreImpl = DataStoreImpl.this;
                Function2 function22 = this.$getVersion;
                this.label = 1;
                obj = DataStoreImpl.access$readDataOrHandleCorruption(dataStoreImpl, true, function22, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    readException = new ReadException(th, ((Number) obj).intValue());
                    return TuplesKt.to(readException, Boxing.boxBoolean(true));
                }
                ResultKt.throwOnFailure(obj);
            }
            readException = (State) obj;
            return TuplesKt.to(readException, Boxing.boxBoolean(true));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $getVersion;
        Object L$0;
        Object L$1;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$getVersion = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = DataStoreImpl.this.new AnonymousClass4(this.$getVersion, continuation);
            anonymousClass4.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass4) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Object readException;
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Throwable th2) {
                Function2 function2 = this.$getVersion;
                Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                this.L$0 = SpillingKt.nullOutSpilledVariable(th2);
                this.L$1 = th2;
                this.Z$0 = z;
                this.label = 2;
                Object objInvoke = function2.invoke(boolBoxBoolean, this);
                if (objInvoke != coroutine_suspended) {
                    th = th2;
                    obj = objInvoke;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DataStoreImpl dataStoreImpl = DataStoreImpl.this;
                Function2 function22 = this.$getVersion;
                this.Z$0 = z;
                this.label = 1;
                obj = DataStoreImpl.access$readDataOrHandleCorruption(dataStoreImpl, z, function22, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    readException = new ReadException(th, ((Number) obj).intValue());
                    return TuplesKt.to(readException, Boxing.boxBoolean(z));
                }
                ResultKt.throwOnFailure(obj);
            }
            readException = (State) obj;
            return TuplesKt.to(readException, Boxing.boxBoolean(z));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$readState$1, reason: invalid class name and case insensitive filesystem */
    final class C11191 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C11191(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataStoreImpl.this.readState(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreImpl$updateData$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function2 $transform;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.datastore.core.DataStoreImpl$updateData$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ PropagationToken $token;
            final /* synthetic */ Function2 $transform;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            final /* synthetic */ DataStoreImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DataStoreImpl dataStoreImpl, Function2 function2, PropagationToken propagationToken, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dataStoreImpl;
                this.$transform = function2;
                this.$token = propagationToken;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$transform, this.$token, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
                State currentState = this.this$0.inMemoryCache.getCurrentState();
                State noValueDataState = currentState instanceof Data ? new NoValueDataState(((Data) currentState).getVersion()) : currentState;
                Message.Update update = new Message.Update(this.$transform, CompletableDeferred, noValueDataState, coroutineScope.getCoroutineContext(), this.$token);
                this.this$0.writeActor.offer(update);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(CompletableDeferred);
                this.L$2 = SpillingKt.nullOutSpilledVariable(currentState);
                this.L$3 = SpillingKt.nullOutSpilledVariable(noValueDataState);
                this.L$4 = SpillingKt.nullOutSpilledVariable(update);
                this.label = 1;
                Object objAwait = CompletableDeferred.await(this);
                return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, Continuation continuation) {
            super(1, continuation);
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return DataStoreImpl.this.new AnonymousClass2(this.$transform, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DataStoreImpl.this.getClass();
                this.label = 1;
                obj = DataStoreTracer_androidKt.captureTraceToken(null, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            PropagationToken propagationToken = (PropagationToken) obj;
            UpdatingDataContextElement updatingDataContextElement = (UpdatingDataContextElement) getContext().get(UpdatingDataContextElement.Companion.Key.INSTANCE);
            if (updatingDataContextElement != null) {
                updatingDataContextElement.checkNotUpdating(DataStoreImpl.this);
            }
            UpdatingDataContextElement updatingDataContextElement2 = new UpdatingDataContextElement(updatingDataContextElement, DataStoreImpl.this);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(DataStoreImpl.this, this.$transform, propagationToken, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(propagationToken);
            this.L$1 = SpillingKt.nullOutSpilledVariable(updatingDataContextElement);
            this.L$2 = SpillingKt.nullOutSpilledVariable(updatingDataContextElement2);
            this.label = 2;
            Object objWithContext = BuildersKt.withContext(updatingDataContextElement2, anonymousClass1, this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    public static Unit $r8$lambda$G5ElBZMU4r_BzNYCG9q0_dZ2E1g(DataStoreImpl dataStoreImpl, Throwable th) {
        if (th != null) {
            dataStoreImpl.inMemoryCache.tryUpdate(new Final(th));
        }
        if (dataStoreImpl.storageConnectionDelegate.isInitialized()) {
            ((FileStorageConnection) dataStoreImpl.getStorageConnection$datastore_core()).close();
        }
        return Unit.INSTANCE;
    }

    public DataStoreImpl(Storage storage, List<? extends Function2> list, CorruptionHandler corruptionHandler, CoroutineContext coroutineContext, Tracer tracer) {
        this.storage = storage;
        this.corruptionHandler = corruptionHandler;
        Job job = (Job) coroutineContext.get(Job.Key);
        if (job == null) {
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) coroutineContext, "Missing Job on Coroutine context: ");
            throw null;
        }
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineContext.plus(job));
        this.scope = CoroutineScope;
        this.data = FlowKt.flow(new DataStoreImpl$data$1(this, null));
        this.collectorMutex = MutexKt.Mutex(false);
        this.inMemoryCache = new DataStoreInMemoryCache();
        this.readAndInit = new InitDataStore(list, CoroutineScope.getCoroutineContext());
        DataStoreImpl$$ExternalSyntheticLambda0 dataStoreImpl$$ExternalSyntheticLambda0 = new DataStoreImpl$$ExternalSyntheticLambda0(0);
        dataStoreImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.storageConnectionDelegate = LazyKt__LazyJVMKt.lazy(dataStoreImpl$$ExternalSyntheticLambda0);
        DataStoreImpl$$ExternalSyntheticLambda0 dataStoreImpl$$ExternalSyntheticLambda02 = new DataStoreImpl$$ExternalSyntheticLambda0(1);
        dataStoreImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.coordinatorDelegate = LazyKt__LazyJVMKt.lazy(dataStoreImpl$$ExternalSyntheticLambda02);
        DataStoreImpl$$ExternalSyntheticLambda2 dataStoreImpl$$ExternalSyntheticLambda2 = new DataStoreImpl$$ExternalSyntheticLambda2();
        dataStoreImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.writeActor = new SimpleActor(CoroutineScope, dataStoreImpl$$ExternalSyntheticLambda2, new DataStoreImpl$$ExternalSyntheticLambda3(), new DataStoreImpl$writeActor$3(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$decrementCollector(androidx.datastore.core.DataStoreImpl r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof androidx.datastore.core.DataStoreImpl$decrementCollector$1
            if (r0 == 0) goto L16
            r0 = r6
            androidx.datastore.core.DataStoreImpl$decrementCollector$1 r0 = (androidx.datastore.core.DataStoreImpl$decrementCollector$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.datastore.core.DataStoreImpl$decrementCollector$1 r0 = new androidx.datastore.core.DataStoreImpl$decrementCollector$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L31
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.Mutex r6 = r5.collectorMutex
            r0.L$0 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r0 = r6.lock(r4, r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = r6
        L4b:
            int r6 = r5.collectorCounter     // Catch: java.lang.Throwable -> L5f
            int r6 = r6 + (-1)
            r5.collectorCounter = r6     // Catch: java.lang.Throwable -> L5f
            if (r6 != 0) goto L61
            kotlinx.coroutines.Job r6 = r5.collectorJob     // Catch: java.lang.Throwable -> L5f
            if (r6 == 0) goto L5c
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.Key     // Catch: java.lang.Throwable -> L5f
            r6.cancel(r4)     // Catch: java.lang.Throwable -> L5f
        L5c:
            r5.collectorJob = r4     // Catch: java.lang.Throwable -> L5f
            goto L61
        L5f:
            r5 = move-exception
            goto L67
        L61:
            r0.unlock(r4)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L67:
            r0.unlock(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$decrementCollector(androidx.datastore.core.DataStoreImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$doWithWriteFileLock(DataStoreImpl dataStoreImpl, boolean z, Function1 function1, Continuation continuation) {
        if (!z) {
            return dataStoreImpl.getCoordinator().lock(new DataStoreImpl$doWithWriteFileLock$2(function1, null), continuation);
        }
        dataStoreImpl.getClass();
        return ((DataStoreImpl$readDataOrHandleCorruption$2.AnonymousClass1.AnonymousClass2) function1).invoke(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$incrementCollector(androidx.datastore.core.DataStoreImpl r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof androidx.datastore.core.DataStoreImpl$incrementCollector$1
            if (r0 == 0) goto L16
            r0 = r6
            androidx.datastore.core.DataStoreImpl$incrementCollector$1 r0 = (androidx.datastore.core.DataStoreImpl$incrementCollector$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.datastore.core.DataStoreImpl$incrementCollector$1 r0 = new androidx.datastore.core.DataStoreImpl$incrementCollector$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L31
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.Mutex r6 = r5.collectorMutex
            r0.L$0 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r0 = r6.lock(r4, r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = r6
        L4b:
            int r6 = r5.collectorCounter     // Catch: java.lang.Throwable -> L61
            int r6 = r6 + r3
            r5.collectorCounter = r6     // Catch: java.lang.Throwable -> L61
            if (r6 != r3) goto L63
            kotlinx.coroutines.CoroutineScope r6 = r5.scope     // Catch: java.lang.Throwable -> L61
            androidx.datastore.core.DataStoreImpl$incrementCollector$2$1 r1 = new androidx.datastore.core.DataStoreImpl$incrementCollector$2$1     // Catch: java.lang.Throwable -> L61
            r1.<init>(r5, r4)     // Catch: java.lang.Throwable -> L61
            r2 = 3
            kotlinx.coroutines.Job r6 = kotlinx.coroutines.BuildersKt.launch$default(r6, r4, r4, r1, r2)     // Catch: java.lang.Throwable -> L61
            r5.collectorJob = r6     // Catch: java.lang.Throwable -> L61
            goto L63
        L61:
            r5 = move-exception
            goto L69
        L63:
            r0.unlock(r4)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L69:
            r0.unlock(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$incrementCollector(androidx.datastore.core.DataStoreImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$readDataFromFileOrDefault(DataStoreImpl dataStoreImpl, SuspendLambda suspendLambda) {
        dataStoreImpl.getClass();
        return DataStoreTracer_androidKt.trace(null, "DataStore.readDataFromFileOrDefault", null, new DataStoreImpl$readDataFromFileOrDefault$2(dataStoreImpl, null), suspendLambda);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$readDataOrHandleCorruption(androidx.datastore.core.DataStoreImpl r11, boolean r12, kotlin.jvm.functions.Function2 r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r11.getClass()
            boolean r0 = r14 instanceof androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1
            if (r0 == 0) goto L16
            r0 = r14
            androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1 r0 = (androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1 r0 = new androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1
            r0.<init>(r11, r14)
        L1b:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r11 = r0.L$1
            androidx.tracing.PropagationToken r11 = (androidx.tracing.PropagationToken) r11
            java.lang.Object r11 = r0.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.ResultKt.throwOnFailure(r14)
            return r14
        L38:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r3
        L3e:
            boolean r12 = r0.Z$0
            java.lang.Object r13 = r0.L$0
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            kotlin.ResultKt.throwOnFailure(r14)
        L47:
            r8 = r12
            r9 = r13
            goto L5a
        L4a:
            kotlin.ResultKt.throwOnFailure(r14)
            r0.L$0 = r13
            r0.Z$0 = r12
            r0.label = r5
            java.lang.Object r14 = androidx.datastore.core.DataStoreTracer_androidKt.captureTraceToken(r3, r0)
            if (r14 != r1) goto L47
            goto L80
        L5a:
            r7 = r14
            androidx.tracing.PropagationToken r7 = (androidx.tracing.PropagationToken) r7
            kotlinx.coroutines.CoroutineScope r12 = r11.scope
            kotlin.coroutines.CoroutineContext r12 = r12.getCoroutineContext()
            androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2 r5 = new androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2
            r10 = 0
            r6 = r11
            r5.<init>(r6, r7, r8, r9, r10)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r11
            r0.Z$0 = r8
            r0.label = r4
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r12, r5, r0)
            if (r11 != r1) goto L81
        L80:
            return r1
        L81:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$readDataOrHandleCorruption(androidx.datastore.core.DataStoreImpl, boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterProcessCoordinator getCoordinator() {
        return (InterProcessCoordinator) this.coordinatorDelegate.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r7 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.datastore.core.CurrentDataProviderStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object currentData(kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.datastore.core.DataStoreImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.datastore.core.DataStoreImpl$currentData$1 r0 = (androidx.datastore.core.DataStoreImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.DataStoreImpl$currentData$1 r0 = new androidx.datastore.core.DataStoreImpl$currentData$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            androidx.tracing.PropagationToken r6 = (androidx.tracing.PropagationToken) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineScope r7 = r6.scope
            kotlin.coroutines.CoroutineContext r7 = r7.getCoroutineContext()
            kotlinx.coroutines.JobKt.ensureActive(r7)
            r0.label = r5
            java.lang.Object r7 = androidx.datastore.core.DataStoreTracer_androidKt.captureTraceToken(r3, r0)
            if (r7 != r1) goto L50
            goto L60
        L50:
            androidx.tracing.PropagationToken r7 = (androidx.tracing.PropagationToken) r7
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r6.readState(r7, r0)
            if (r7 != r1) goto L61
        L60:
            return r1
        L61:
            androidx.datastore.core.State r7 = (androidx.datastore.core.State) r7
            boolean r6 = r7 instanceof androidx.datastore.core.Data
            if (r6 == 0) goto L6e
            androidx.datastore.core.Data r7 = (androidx.datastore.core.Data) r7
            java.lang.Object r6 = r7.getValue()
            return r6
        L6e:
            boolean r6 = r7 instanceof androidx.datastore.core.UnInitialized
            java.lang.String r0 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            if (r6 != 0) goto L96
            boolean r6 = r7 instanceof androidx.datastore.core.ReadException
            if (r6 != 0) goto L8f
            boolean r6 = r7 instanceof androidx.datastore.core.Final
            if (r6 != 0) goto L88
            boolean r6 = r7 instanceof androidx.datastore.core.NoValueDataState
            if (r6 == 0) goto L84
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r3
        L84:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        L88:
            androidx.datastore.core.Final r7 = (androidx.datastore.core.Final) r7
            java.lang.Throwable r6 = r7.getFinalException()
            throw r6
        L8f:
            androidx.datastore.core.ReadException r7 = (androidx.datastore.core.ReadException) r7
            java.lang.Throwable r6 = r7.getReadException()
            throw r6
        L96:
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.currentData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.datastore.core.CurrentDataProviderStore, androidx.datastore.core.DataStore
    public Flow getData() {
        return this.data;
    }

    public final StorageConnection getStorageConnection$datastore_core() {
        return (StorageConnection) this.storageConnectionDelegate.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        if (r11 == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00da, code lost:
    
        if (r11 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readDataAndUpdateCache(boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.readDataAndUpdateCache(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readState(androidx.tracing.PropagationToken r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.datastore.core.DataStoreImpl.C11191
            if (r0 == 0) goto L13
            r0 = r8
            androidx.datastore.core.DataStoreImpl$readState$1 r0 = (androidx.datastore.core.DataStoreImpl.C11191) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.DataStoreImpl$readState$1 r0 = new androidx.datastore.core.DataStoreImpl$readState$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            androidx.tracing.PropagationToken r6 = (androidx.tracing.PropagationToken) r6
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            boolean r7 = r0.Z$0
            java.lang.Object r2 = r0.L$0
            androidx.tracing.PropagationToken r2 = (androidx.tracing.PropagationToken) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L8b
            goto L79
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.datastore.core.DataStoreInMemoryCache r8 = r6.inMemoryCache
            androidx.datastore.core.State r8 = r8.getCurrentState()
            boolean r8 = r8 instanceof androidx.datastore.core.Final
            if (r8 == 0) goto L55
            androidx.datastore.core.DataStoreInMemoryCache r6 = r6.inMemoryCache
            androidx.datastore.core.State r6 = r6.getCurrentState()
            return r6
        L55:
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L8b
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L8b
            r8 = 0
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L8b
            r0.label = r5     // Catch: java.lang.Throwable -> L8b
            java.lang.String r2 = "DataStore.readAndInitOrPropagateAndThrowFailure"
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2 r5 = new androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$2     // Catch: java.lang.Throwable -> L8b
            r5.<init>(r6, r3)     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r2 = androidx.datastore.core.DataStoreTracer_androidKt.trace(r3, r2, r7, r5, r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L8b
            if (r2 != r3) goto L72
            goto L74
        L72:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8b
        L74:
            if (r2 != r1) goto L77
            goto L89
        L77:
            r2 = r7
            r7 = r8
        L79:
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r8
            r0.Z$0 = r7
            r0.label = r4
            java.lang.Object r6 = r6.readDataAndUpdateCache(r7, r0)
            if (r6 != r1) goto L8a
        L89:
            return r1
        L8a:
            return r6
        L8b:
            r6 = move-exception
            androidx.datastore.core.ReadException r7 = new androidx.datastore.core.ReadException
            r8 = -1
            r7.<init>(r6, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.readState(androidx.tracing.PropagationToken, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.datastore.core.CurrentDataProviderStore, androidx.datastore.core.DataStore
    public Object updateData(Function2 function2, Continuation continuation) {
        JobKt.ensureActive(this.scope.getCoroutineContext());
        return DataStoreTracer_androidKt.trace(null, "DataStore.updateData", null, new AnonymousClass2(function2, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object writeData$datastore_core(java.lang.Object r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof androidx.datastore.core.DataStoreImpl$writeData$1
            if (r0 == 0) goto L13
            r0 = r13
            androidx.datastore.core.DataStoreImpl$writeData$1 r0 = (androidx.datastore.core.DataStoreImpl$writeData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.DataStoreImpl$writeData$1 r0 = new androidx.datastore.core.DataStoreImpl$writeData$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r10 = (kotlin.jvm.internal.Ref$IntRef) r10
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5d
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L34:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.jvm.internal.Ref$IntRef r6 = new kotlin.jvm.internal.Ref$IntRef
            r6.<init>()
            androidx.datastore.core.StorageConnection r13 = r10.getStorageConnection$datastore_core()
            androidx.datastore.core.DataStoreImpl$writeData$2 r4 = new androidx.datastore.core.DataStoreImpl$writeData$2
            r9 = 0
            r5 = r10
            r7 = r11
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r10
            r0.L$1 = r6
            r0.Z$0 = r8
            r0.label = r3
            java.lang.Object r10 = r13.writeScope(r4, r0)
            if (r10 != r1) goto L5c
            return r1
        L5c:
            r10 = r6
        L5d:
            int r10 = r10.element
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.writeData$datastore_core(java.lang.Object, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
