package com.android.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import android.util.SparseArray;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository;
import com.android.systemui.qs.pipeline.shared.QSPipelineLoggerEx;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.retail.data.repository.RetailModeRepository;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TileSpecSettingsRepository implements TileSpecRepository {
    public static final Companion Companion = new Companion();
    private static final String DELIMITER = ",";
    private final Channel _tilesUpgradePath;
    private final CoroutineScope applicationScope;
    private final StateFlow isAvailable = StateFlowKt.MutableStateFlow(Boolean.TRUE);
    private final QSPipelineLogger logger;
    private final QSPipelineLoggerEx loggerEx;
    private final Resources resources;
    private final RetailModeRepository retailModeRepository;
    private final Lazy retailModeTiles$delegate;
    private final Mutex sparseArrayMutex;
    private final Channel tilesUpgradePath;
    private final SparseArray<UserTileSpecRepository> userTileRepositories;
    private final UserTileSpecRepository.Factory userTileSpecRepositoryFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$addTile$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return TileSpecSettingsRepository.this.addTile(0, null, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$1, reason: invalid class name and case insensitive filesystem */
    final class C14901 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14901(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            TileSpecSettingsRepository tileSpecSettingsRepository = TileSpecSettingsRepository.this;
            Companion companion = TileSpecSettingsRepository.Companion;
            return tileSpecSettingsRepository.getTileRepositoryForUser(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$maybeGetTileRepositoryForUser$1, reason: invalid class name and case insensitive filesystem */
    final class C14911 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14911(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            TileSpecSettingsRepository tileSpecSettingsRepository = TileSpecSettingsRepository.this;
            Companion companion = TileSpecSettingsRepository.Companion;
            return tileSpecSettingsRepository.maybeGetTileRepositoryForUser(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$prependDefault$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14921 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C14921(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileSpecSettingsRepository.this.prependDefault(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$reconcileRestore$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14931(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileSpecSettingsRepository.this.reconcileRestore(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removePackage$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14941 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14941(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileSpecSettingsRepository.this.removePackage(null, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removeTiles$1, reason: invalid class name and case insensitive filesystem */
    final class C14951 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14951(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileSpecSettingsRepository.this.removeTiles(0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$resetToDefault$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14961 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C14961(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileSpecSettingsRepository.this.resetToDefault(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$setTiles$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14971 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14971(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileSpecSettingsRepository.this.setTiles(0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$1, reason: invalid class name and case insensitive filesystem */
    final class C14981 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C14981(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileSpecSettingsRepository.this.tilesSpecs(0, this);
        }
    }

    public static List $r8$lambda$rX9z7m6lSYfvvkqbc5mk2kw1xbk(TileSpecSettingsRepository tileSpecSettingsRepository) {
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(tileSpecSettingsRepository.resources.getString(R.string.quick_settings_tiles_retail_mode), new String[]{","}, 0, 6);
        TileSpec.Companion companion = TileSpec.Companion;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.create((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!(((TileSpec) obj) instanceof TileSpec.Invalid)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public TileSpecSettingsRepository(Resources resources, QSPipelineLogger qSPipelineLogger, RetailModeRepository retailModeRepository, UserTileSpecRepository.Factory factory, CoroutineScope coroutineScope, QSPipelineLoggerEx qSPipelineLoggerEx) {
        this.resources = resources;
        this.logger = qSPipelineLogger;
        this.retailModeRepository = retailModeRepository;
        this.userTileSpecRepositoryFactory = factory;
        this.applicationScope = coroutineScope;
        this.loggerEx = qSPipelineLoggerEx;
        TileSpecSettingsRepository$$ExternalSyntheticLambda0 tileSpecSettingsRepository$$ExternalSyntheticLambda0 = new TileSpecSettingsRepository$$ExternalSyntheticLambda0();
        tileSpecSettingsRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.retailModeTiles$delegate = LazyKt__LazyJVMKt.lazy(tileSpecSettingsRepository$$ExternalSyntheticLambda0);
        Channel channelChannel$default = ChannelKt.Channel$default(5, 6, null);
        this._tilesUpgradePath = channelChannel$default;
        this.tilesUpgradePath = channelChannel$default;
        this.sparseArrayMutex = MutexKt.Mutex(false);
        this.userTileRepositories = new SparseArray<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TileSpec> getRetailModeTiles() {
        return (List) this.retailModeTiles$delegate.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        if (r9.addTile(r7, r8, r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object addTile(int r6, com.android.systemui.qs.pipeline.shared.TileSpec r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$addTile$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$addTile$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$addTile$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            com.android.systemui.qs.pipeline.shared.TileSpec r5 = (com.android.systemui.qs.pipeline.shared.TileSpec) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7f
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            int r8 = r0.I$1
            int r6 = r0.I$0
            java.lang.Object r5 = r0.L$0
            r7 = r5
            com.android.systemui.qs.pipeline.shared.TileSpec r7 = (com.android.systemui.qs.pipeline.shared.TileSpec) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L68
        L44:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.retail.data.repository.RetailModeRepository r9 = r5.retailModeRepository
            boolean r9 = r9.getInRetailMode()
            if (r9 == 0) goto L52
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L52:
            boolean r9 = r7 instanceof com.android.systemui.qs.pipeline.shared.TileSpec.Invalid
            if (r9 == 0) goto L59
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L59:
            r0.L$0 = r7
            r0.I$0 = r6
            r0.I$1 = r8
            r0.label = r4
            java.lang.Object r9 = r5.maybeGetTileRepositoryForUser(r6, r0)
            if (r9 != r1) goto L68
            goto L7e
        L68:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r9 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r9
            if (r9 == 0) goto L82
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r5
            r0.I$0 = r6
            r0.I$1 = r8
            r0.label = r3
            java.lang.Object r5 = r9.addTile(r7, r8, r0)
            if (r5 != r1) goto L7f
        L7e:
            return r1
        L7f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L82:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.addTile(int, com.android.systemui.qs.pipeline.shared.TileSpec, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (r2.lock(null, r0) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
    
        if (r2.lock(null, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getTileRepositoryForUser(int r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14901
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14901) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L35
            int r13 = r0.I$0
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r14)
            r2 = r0
            goto Lb1
        L35:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r5
        L3b:
            int r13 = r0.I$0
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r14)
            r2 = r0
            goto L63
        L46:
            kotlin.ResultKt.throwOnFailure(r14)
            android.util.SparseArray<com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository> r14 = r12.userTileRepositories
            boolean r14 = r14.contains(r13)
            kotlinx.coroutines.sync.Mutex r2 = r12.sparseArrayMutex
            r6 = 0
            if (r14 != 0) goto La2
            r0.L$0 = r2
            r0.I$0 = r13
            r0.I$1 = r6
            r0.label = r4
            java.lang.Object r14 = r2.lock(r5, r0)
            if (r14 != r1) goto L63
            goto Lb0
        L63:
            android.util.SparseArray<com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository> r14 = r12.userTileRepositories     // Catch: java.lang.Throwable -> L8b
            boolean r14 = r14.contains(r13)     // Catch: java.lang.Throwable -> L8b
            if (r14 != 0) goto L8e
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$Factory r14 = r12.userTileSpecRepositoryFactory     // Catch: java.lang.Throwable -> L8b
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r14 = r14.create(r13)     // Catch: java.lang.Throwable -> L8b
            android.util.SparseArray<com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository> r0 = r12.userTileRepositories     // Catch: java.lang.Throwable -> L8b
            r0.put(r13, r14)     // Catch: java.lang.Throwable -> L8b
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r0 = r12.logger     // Catch: java.lang.Throwable -> L8b
            r0.logTileSpecRespoitoryCreatedForUser(r13)     // Catch: java.lang.Throwable -> L8b
            kotlinx.coroutines.CoroutineScope r6 = r12.applicationScope     // Catch: java.lang.Throwable -> L8b
            java.lang.String r7 = "TileSpecRepository.aggregateTilesPerUser"
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$2$1 r10 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$2$1     // Catch: java.lang.Throwable -> L8b
            r10.<init>(r14, r12, r13, r5)     // Catch: java.lang.Throwable -> L8b
            r11 = 6
            r8 = 0
            r9 = 0
            com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L8b
            goto L97
        L8b:
            r0 = move-exception
            r12 = r0
            goto L9e
        L8e:
            android.util.SparseArray<com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository> r12 = r12.userTileRepositories     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r12 = r12.get(r13)     // Catch: java.lang.Throwable -> L8b
            r14 = r12
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r14 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r14     // Catch: java.lang.Throwable -> L8b
        L97:
            r2.unlock(r5)
            r14.getClass()
            return r14
        L9e:
            r2.unlock(r5)
            throw r12
        La2:
            r0.L$0 = r2
            r0.I$0 = r13
            r0.I$1 = r6
            r0.label = r3
            java.lang.Object r14 = r2.lock(r5, r0)
            if (r14 != r1) goto Lb1
        Lb0:
            return r1
        Lb1:
            android.util.SparseArray<com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository> r12 = r12.userTileRepositories     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r12 = r12.get(r13)     // Catch: java.lang.Throwable -> Lc0
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r12 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r12     // Catch: java.lang.Throwable -> Lc0
            r2.unlock(r5)
            r12.getClass()
            return r12
        Lc0:
            r0 = move-exception
            r12 = r0
            r2.unlock(r5)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.getTileRepositoryForUser(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public StateFlow isAvailable() {
        return this.isAvailable;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object maybeGetTileRepositoryForUser(int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14911
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$maybeGetTileRepositoryForUser$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14911) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$maybeGetTileRepositoryForUser$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$maybeGetTileRepositoryForUser$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L30
            int r6 = r0.I$0
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4c
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Mutex r7 = r5.sparseArrayMutex
            r0.L$0 = r7
            r0.I$0 = r6
            r2 = 0
            r0.I$1 = r2
            r0.label = r3
            java.lang.Object r0 = r7.lock(r4, r0)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r0 = r7
        L4c:
            android.util.SparseArray<com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository> r5 = r5.userTileRepositories     // Catch: java.lang.Throwable -> L58
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L58
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r5 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r5     // Catch: java.lang.Throwable -> L58
            r0.unlock(r4)
            return r5
        L58:
            r5 = move-exception
            r0.unlock(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.maybeGetTileRepositoryForUser(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public /* bridge */ /* synthetic */ Object modifyTiles(int i, List list, List list2, Continuation continuation) {
        return super.modifyTiles(i, list, list2, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r7.prependDefault(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object prependDefault(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14921
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$prependDefault$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14921) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$prependDefault$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$prependDefault$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            int r6 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.retail.data.repository.RetailModeRepository r7 = r5.retailModeRepository
            boolean r7 = r7.getInRetailMode()
            if (r7 == 0) goto L47
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L47:
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.maybeGetTileRepositoryForUser(r6, r0)
            if (r7 != r1) goto L52
            goto L60
        L52:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r7 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r7
            if (r7 == 0) goto L64
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r5 = r7.prependDefault(r0)
            if (r5 != r1) goto L61
        L60:
            return r1
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.prependDefault(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        if (r8.reconcileRestore(r6, r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object reconcileRestore(com.android.systemui.qs.pipeline.data.model.RestoreData r6, java.util.Set<? extends com.android.systemui.qs.pipeline.shared.TileSpec> r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14931
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$reconcileRestore$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14931) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$reconcileRestore$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$reconcileRestore$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$1
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.qs.pipeline.data.model.RestoreData r5 = (com.android.systemui.qs.pipeline.data.model.RestoreData) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L76
        L34:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L3b:
            java.lang.Object r5 = r0.L$1
            r7 = r5
            java.util.Set r7 = (java.util.Set) r7
            java.lang.Object r5 = r0.L$0
            r6 = r5
            com.android.systemui.qs.pipeline.data.model.RestoreData r6 = (com.android.systemui.qs.pipeline.data.model.RestoreData) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L49:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r6.getUserId()
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r5.maybeGetTileRepositoryForUser(r8, r0)
            if (r8 != r1) goto L5d
            goto L75
        L5d:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r8 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r8
            if (r8 == 0) goto L79
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r5 = r8.reconcileRestore(r6, r7, r0)
            if (r5 != r1) goto L76
        L75:
            return r1
        L76:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L79:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.reconcileRestore(com.android.systemui.qs.pipeline.data.model.RestoreData, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (r8.onPackageRemoved(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object removePackage(java.lang.String r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14941
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removePackage$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14941) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removePackage$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removePackage$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L67
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            int r7 = r0.I$0
            java.lang.Object r5 = r0.L$0
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.I$0 = r7
            r0.label = r4
            java.lang.Object r8 = r5.maybeGetTileRepositoryForUser(r7, r0)
            if (r8 != r1) goto L52
            goto L66
        L52:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r8 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r8
            if (r8 == 0) goto L6a
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r5
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r5 = r8.onPackageRemoved(r6, r0)
            if (r5 != r1) goto L67
        L66:
            return r1
        L67:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L6a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.removePackage(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r8.removeTiles(r7, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object removeTiles(int r6, java.util.Collection<? extends com.android.systemui.qs.pipeline.shared.TileSpec> r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14951
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removeTiles$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14951) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removeTiles$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removeTiles$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            java.util.Collection r5 = (java.util.Collection) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            int r6 = r0.I$0
            java.lang.Object r5 = r0.L$0
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.retail.data.repository.RetailModeRepository r8 = r5.retailModeRepository
            boolean r8 = r8.getInRetailMode()
            if (r8 == 0) goto L50
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L50:
            r0.L$0 = r7
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r8 = r5.maybeGetTileRepositoryForUser(r6, r0)
            if (r8 != r1) goto L5d
            goto L71
        L5d:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r8 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r8
            if (r8 == 0) goto L75
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r5
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r5 = r8.removeTiles(r7, r0)
            if (r5 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L75:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.removeTiles(int, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resetToDefault(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14961
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$resetToDefault$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14961) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$resetToDefault$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$resetToDefault$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            int r6 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.maybeGetTileRepositoryForUser(r6, r0)
            if (r7 != r1) goto L47
            goto L55
        L47:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r7 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r7
            if (r7 == 0) goto L5c
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.resetToDefault(r0)
            if (r7 != r1) goto L56
        L55:
            return r1
        L56:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L5b
            goto L5c
        L5b:
            return r7
        L5c:
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.resetToDefault(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r8.setTiles(r7, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setTiles(int r6, java.util.List<? extends com.android.systemui.qs.pipeline.shared.TileSpec> r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14971
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$setTiles$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14971) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$setTiles$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$setTiles$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            int r6 = r0.I$0
            java.lang.Object r5 = r0.L$0
            r7 = r5
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.retail.data.repository.RetailModeRepository r8 = r5.retailModeRepository
            boolean r8 = r8.getInRetailMode()
            if (r8 == 0) goto L50
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L50:
            r0.L$0 = r7
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r8 = r5.maybeGetTileRepositoryForUser(r6, r0)
            if (r8 != r1) goto L5d
            goto L71
        L5d:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r8 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r8
            if (r8 == 0) goto L75
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r5
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r5 = r8.setTiles(r7, r0)
            if (r5 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L75:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.setTiles(int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r8 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object tilesSpecs(int r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14981
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C14981) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            int r7 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L56
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L35:
            int r7 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.I$0 = r7
            r0.label = r5
            java.lang.Object r8 = r6.getTileRepositoryForUser(r7, r0)
            if (r8 != r1) goto L49
            goto L55
        L49:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r8 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r8
            r0.I$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.tiles(r0)
            if (r8 != r1) goto L56
        L55:
            return r1
        L56:
            kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
            com.android.systemui.retail.data.repository.RetailModeRepository r0 = r6.retailModeRepository
            kotlinx.coroutines.flow.StateFlow r0 = r0.getRetailMode()
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$$inlined$flatMapLatest$1 r1 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$$inlined$flatMapLatest$1
            r1.<init>(r3, r6, r7, r8)
            kotlinx.coroutines.flow.Flow r6 = kotlinx.coroutines.flow.FlowKt.transformLatest(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.tilesSpecs(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Channel getTilesUpgradePath() {
        return this.tilesUpgradePath;
    }
}
