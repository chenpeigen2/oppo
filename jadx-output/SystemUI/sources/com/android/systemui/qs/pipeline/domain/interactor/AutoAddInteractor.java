package com.android.systemui.qs.pipeline.domain.interactor;

import android.util.IndentingPrintWriter;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.pipeline.data.repository.AutoAddRepository;
import com.android.systemui.qs.pipeline.data.repository.TileSpecRepository;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AutoAddInteractor implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AutoAddInteractor";
    private final Set<AutoAddable> autoAddables;
    public CurrentTilesInteractor currentTilesInteractor;
    private final DumpManager dumpManager;
    public IconTilesInteractor iconTilesInteractor;
    private final AtomicBoolean initialized = new AtomicBoolean(false);
    private final QSPipelineLogger qsPipelineLogger;
    private final AutoAddRepository repository;
    private final CoroutineScope scope;
    private final TileSpecRepository tileSpecRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CurrentTilesInteractor $currentTilesInteractor;
        int label;
        final /* synthetic */ AutoAddInteractor this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1$1, reason: invalid class name and collision with other inner class name */
        final class C03541 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ AutoAddInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C03551 extends SuspendLambda implements Function2 {
                final /* synthetic */ int $userId;
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ AutoAddInteractor this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1$1$1$1, reason: invalid class name and collision with other inner class name */
                final class C03561 extends SuspendLambda implements Function2 {
                    final /* synthetic */ int $userId;
                    private /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ AutoAddInteractor this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03561(AutoAddInteractor autoAddInteractor, int i, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = autoAddInteractor;
                        this.$userId = i;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C03561 c03561 = new C03561(this.this$0, this.$userId, continuation);
                        c03561.L$0 = obj;
                        return c03561;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C03561) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            AutoAddInteractor autoAddInteractor = this.this$0;
                            int i2 = this.$userId;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.label = 1;
                            if (AutoAddInteractor.access$collectAutoAddSignalsForUser(autoAddInteractor, coroutineScope, i2, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1$1$1$2, reason: invalid class name */
                final class AnonymousClass2 extends SuspendLambda implements Function2 {
                    final /* synthetic */ int $userId;
                    int label;
                    final /* synthetic */ AutoAddInteractor this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(AutoAddInteractor autoAddInteractor, int i, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = autoAddInteractor;
                        this.$userId = i;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass2(this.this$0, this.$userId, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            AutoAddInteractor autoAddInteractor = this.this$0;
                            int i2 = this.$userId;
                            this.label = 1;
                            if (AutoAddInteractor.access$markTrackIfNotAddedTilesThatAreCurrent(autoAddInteractor, i2, this) == coroutine_suspended) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03551(AutoAddInteractor autoAddInteractor, int i, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = autoAddInteractor;
                    this.$userId = i;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C03551 c03551 = new C03551(this.this$0, this.$userId, continuation);
                    c03551.L$0 = obj;
                    return c03551;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03551) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03561(this.this$0, this.$userId, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, this.$userId, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03541(AutoAddInteractor autoAddInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = autoAddInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03541 c03541 = new C03541(this.this$0, continuation);
                c03541.I$0 = ((Number) obj).intValue();
                return c03541;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03541) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    C03551 c03551 = new C03551(this.this$0, i, null);
                    this.I$0 = i;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(c03551, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CurrentTilesInteractor currentTilesInteractor, AutoAddInteractor autoAddInteractor, Continuation continuation) {
            super(2, continuation);
            this.$currentTilesInteractor = currentTilesInteractor;
            this.this$0 = autoAddInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$currentTilesInteractor, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow userId = this.$currentTilesInteractor.getUserId();
                C03541 c03541 = new C03541(this.this$0, null);
                this.label = 1;
                if (FlowKt.collectLatest(userId, c03541, this) == coroutine_suspended) {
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

    public AutoAddInteractor(Set<AutoAddable> set, AutoAddRepository autoAddRepository, TileSpecRepository tileSpecRepository, DumpManager dumpManager, QSPipelineLogger qSPipelineLogger, CoroutineScope coroutineScope) {
        this.autoAddables = set;
        this.repository = autoAddRepository;
        this.tileSpecRepository = tileSpecRepository;
        this.dumpManager = dumpManager;
        this.qsPipelineLogger = qSPipelineLogger;
        this.scope = coroutineScope;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x010e, code lost:
    
        if (r2.collect(r3, r0) != r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectAutoAddSignalsForUser(com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor r11, kotlinx.coroutines.CoroutineScope r12, int r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor.access$collectAutoAddSignalsForUser(com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor, kotlinx.coroutines.CoroutineScope, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$markTrackIfNotAddedTilesThatAreCurrent(AutoAddInteractor autoAddInteractor, int i, Continuation continuation) {
        Set<AutoAddable> set = autoAddInteractor.autoAddables;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((AutoAddable) it.next()).getAutoAddTracking());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (obj instanceof AutoAddTracking.IfNotAdded) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            arrayList3.add(((AutoAddTracking.IfNotAdded) obj2).getSpec());
        }
        CurrentTilesInteractor currentTilesInteractor = autoAddInteractor.currentTilesInteractor;
        if (currentTilesInteractor == null) {
            currentTilesInteractor = null;
        }
        StateFlow currentTiles = currentTilesInteractor.getCurrentTiles();
        AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3 autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3 = new AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3();
        autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3.$trackIfNotAddedSpecs = arrayList3;
        autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3.this$0 = autoAddInteractor;
        autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3.$userId = i;
        VarHandle.storeStoreFence();
        AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2 autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2 = new AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2();
        autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2.$this_unsafeFlow = autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3;
        VarHandle.storeStoreFence();
        Object objCollect = currentTiles.collect(autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2, continuation);
        if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCollect = Unit.INSTANCE;
        }
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("AutoAddables:");
        indentingPrintWriterAsIndenting.increaseIndent();
        Iterator<T> it = this.autoAddables.iterator();
        while (it.hasNext()) {
            indentingPrintWriterAsIndenting.println(((AutoAddable) it.next()).getDescription());
        }
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    public final void init(CurrentTilesInteractor currentTilesInteractor, IconTilesInteractor iconTilesInteractor) {
        if (this.initialized.compareAndSet(false, true)) {
            this.currentTilesInteractor = currentTilesInteractor;
            this.iconTilesInteractor = iconTilesInteractor;
            this.dumpManager.registerNormalDumpable(TAG, this);
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(currentTilesInteractor, this, null), 7);
        }
    }
}
