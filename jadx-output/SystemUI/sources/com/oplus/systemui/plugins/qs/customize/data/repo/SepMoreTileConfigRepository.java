package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.data.SepTileType;
import com.oplus.systemui.plugins.qs.customize.data.model.TilePreviewsData;
import com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig;
import com.oplus.systemui.plugins.qs.customize.data.model.TileTypeConfig;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepMoreTileConfigRepository {
    public static final Companion Companion = new Companion();
    private static final String PREFIX = "custom(";
    public static final String TAG = "SepPendingAddTileSpecRepository";
    private final CoroutineDispatcher bgDispatcher;
    private final Lazy connectivityTileSpecs$delegate;
    private final Lazy displayTileSpecs$delegate;
    private final Mutex mutex = MutexKt.Mutex(false);
    public List previewConfigs;
    private final Lazy recommendTileSpecs$delegate;
    private final SepStaticTileConfigRepository staticTileRepository;
    public Map stockTileList;
    private final Lazy toolsTilesSpec$delegate;
    private final Map<SepTileType, String> typeToResources;
    public Map typeToTileSpecs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$getPreviewConfig$1, reason: invalid class name */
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
            return SepMoreTileConfigRepository.this.getPreviewConfig(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$getTypeToTileSpecs$1, reason: invalid class name and case insensitive filesystem */
    final class C21461 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C21461(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepMoreTileConfigRepository.this.getTypeToTileSpecs(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$loadPreviewConfig$1, reason: invalid class name and case insensitive filesystem */
    final class C21471 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21471(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepMoreTileConfigRepository.this.loadPreviewConfig(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$parseTileSpec$1, reason: invalid class name and case insensitive filesystem */
    final class C21481 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C21481(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepMoreTileConfigRepository.this.parseTileSpec(null, this);
        }
    }

    public SepMoreTileConfigRepository(ContextInstance contextInstance, SepStaticTileConfigRepository sepStaticTileConfigRepository, CoroutineDispatcher coroutineDispatcher) {
        this.staticTileRepository = sepStaticTileConfigRepository;
        this.bgDispatcher = coroutineDispatcher;
        this.typeToResources = MapsKt__MapsKt.mapOf(TuplesKt.to(SepTileType.RECOMMEND, contextInstance.getSysUiContext().getResources().getString(R.string.sep_qs_tiles_recommend_type)), TuplesKt.to(SepTileType.CONNECTIVITY, contextInstance.getSysUiContext().getResources().getString(R.string.sep_qs_tiles_connectivity_type)), TuplesKt.to(SepTileType.DISPLAY, contextInstance.getSysUiContext().getResources().getString(R.string.sep_qs_tiles_display_type)), TuplesKt.to(SepTileType.TOOLS, contextInstance.getSysUiContext().getResources().getString(R.string.sep_qs_tiles_tools_type)));
        SepMoreTileConfigRepository$$ExternalSyntheticLambda0 sepMoreTileConfigRepository$$ExternalSyntheticLambda0 = new SepMoreTileConfigRepository$$ExternalSyntheticLambda0(0);
        sepMoreTileConfigRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.recommendTileSpecs$delegate = LazyKt__LazyJVMKt.lazy(sepMoreTileConfigRepository$$ExternalSyntheticLambda0);
        SepMoreTileConfigRepository$$ExternalSyntheticLambda0 sepMoreTileConfigRepository$$ExternalSyntheticLambda02 = new SepMoreTileConfigRepository$$ExternalSyntheticLambda0(1);
        sepMoreTileConfigRepository$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.connectivityTileSpecs$delegate = LazyKt__LazyJVMKt.lazy(sepMoreTileConfigRepository$$ExternalSyntheticLambda02);
        SepMoreTileConfigRepository$$ExternalSyntheticLambda0 sepMoreTileConfigRepository$$ExternalSyntheticLambda03 = new SepMoreTileConfigRepository$$ExternalSyntheticLambda0(2);
        sepMoreTileConfigRepository$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.displayTileSpecs$delegate = LazyKt__LazyJVMKt.lazy(sepMoreTileConfigRepository$$ExternalSyntheticLambda03);
        SepMoreTileConfigRepository$$ExternalSyntheticLambda0 sepMoreTileConfigRepository$$ExternalSyntheticLambda04 = new SepMoreTileConfigRepository$$ExternalSyntheticLambda0(3);
        sepMoreTileConfigRepository$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.toolsTilesSpec$delegate = LazyKt__LazyJVMKt.lazy(sepMoreTileConfigRepository$$ExternalSyntheticLambda04);
    }

    public static final List access$toTileData(SepMoreTileConfigRepository sepMoreTileConfigRepository, List list) {
        sepMoreTileConfigRepository.getClass();
        List<TileStaticConfig> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (TileStaticConfig tileStaticConfig : list2) {
            String tileSpec = tileStaticConfig.getTileSpec();
            List<SpanSize> supportSizes = tileStaticConfig.getSupportSizes();
            SpanCache spanCache = SpanCache.INSTANCE;
            arrayList.add(new TilePreviewsData(tileSpec, (String) null, (QSTile.Icon) null, supportSizes.contains(spanCache.spanSize(1, 1)) ? spanCache.spanSize(1, 1) : tileStaticConfig.getDefaultSize(), (String) null, 46));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TileStaticConfig> getConnectivityTileSpecs() {
        return (List) this.connectivityTileSpecs$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TileStaticConfig> getDisplayTileSpecs() {
        return (List) this.displayTileSpecs$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TileStaticConfig> getOtherSystemTilesSpec() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Map map = this.typeToTileSpecs;
        if (map == null) {
            map = null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != SepTileType.RECOMMEND) {
                linkedHashSet.addAll((Collection) entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileStaticConfig) it.next()).getTileSpec());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        Map map2 = this.stockTileList;
        Collection collectionValues = (map2 != null ? map2 : null).values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues) {
            TileStaticConfig tileStaticConfig = (TileStaticConfig) obj;
            if (StringsKt__StringsKt.contains((CharSequence) tileStaticConfig.getTileSpec(), (CharSequence) PREFIX, false) && !set.contains(tileStaticConfig.getTileSpec())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TileStaticConfig> getRecommendTileSpecs() {
        return (List) this.recommendTileSpecs$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TileStaticConfig> getToolsTilesSpec() {
        return (List) this.toolsTilesSpec$delegate.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if (loadPreviewConfig(r0) != r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPreviewConfig(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$getPreviewConfig$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$getPreviewConfig$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$getPreviewConfig$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto L76
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L36:
            java.lang.Object r2 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository r2 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L67
        L3e:
            java.lang.Object r2 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository r2 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L57
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository r8 = r7.staticTileRepository
            r0.L$0 = r7
            r0.label = r6
            java.lang.Object r8 = r8.getTileConfigs(r0)
            if (r8 != r1) goto L56
            goto L75
        L56:
            r2 = r7
        L57:
            java.util.Map r8 = (java.util.Map) r8
            r2.stockTileList = r8
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r7.getTypeToTileSpecs(r0)
            if (r8 != r1) goto L66
            goto L75
        L66:
            r2 = r7
        L67:
            java.util.Map r8 = (java.util.Map) r8
            r2.typeToTileSpecs = r8
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r8 = r7.loadPreviewConfig(r0)
            if (r8 != r1) goto L76
        L75:
            return r1
        L76:
            java.util.List r7 = r7.previewConfigs
            if (r7 != 0) goto L7b
            return r3
        L7b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.getPreviewConfig(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final SepTileType getTypeBySpec(String str) {
        SepTileType tileType;
        List list = this.previewConfigs;
        Object obj = null;
        if (list == null) {
            list = null;
        }
        Iterator it = list.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            List<TilePreviewsData> tileList = ((TileTypeConfig) next).getTileList();
            if (!(tileList instanceof Collection) || !tileList.isEmpty()) {
                Iterator<T> it2 = tileList.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((TilePreviewsData) it2.next()).getTileSpec(), str)) {
                        obj = next;
                        break loop0;
                    }
                }
            }
        }
        TileTypeConfig tileTypeConfig = (TileTypeConfig) obj;
        return (tileTypeConfig == null || (tileType = tileTypeConfig.getTileType()) == null) ? SepTileType.OTHERS : tileType;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a0 -> B:21:0x00a1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getTypeToTileSpecs(kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.C21461
            if (r0 == 0) goto L13
            r0 = r12
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$getTypeToTileSpecs$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.C21461) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$getTypeToTileSpecs$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$getTypeToTileSpecs$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 != r4) goto L46
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$6
            java.lang.Object r6 = r0.L$5
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r0.L$4
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r7 = r0.L$3
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r7 = r0.L$2
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.L$1
            java.util.Map r8 = (java.util.Map) r8
            java.lang.Object r9 = r0.L$0
            java.util.Map r9 = (java.util.Map) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto La1
        L46:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L4d:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            java.util.Map<com.oplus.systemui.plugins.qs.customize.data.SepTileType, java.lang.String> r2 = r11.typeToResources
            java.util.Set r5 = r2.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r6 = r12
            r8 = r2
            r2 = r3
            r7 = r5
        L63:
            boolean r12 = r7.hasNext()
            if (r12 == 0) goto La6
            java.lang.Object r12 = r7.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r5 = r12.getKey()
            java.lang.Object r9 = r12.getValue()
            java.lang.String r9 = (java.lang.String) r9
            r0.L$0 = r6
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r10
            r0.L$2 = r7
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$3 = r10
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$4 = r12
            r0.L$5 = r6
            r0.L$6 = r5
            r0.I$0 = r2
            r0.I$1 = r3
            r0.label = r4
            java.lang.Object r12 = r11.parseTileSpec(r9, r0)
            if (r12 != r1) goto La0
            return r1
        La0:
            r9 = r6
        La1:
            r6.put(r5, r12)
            r6 = r9
            goto L63
        La6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.getTypeToTileSpecs(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadPreviewConfig(kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.C21471
            if (r0 == 0) goto L13
            r0 = r9
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$loadPreviewConfig$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.C21471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$loadPreviewConfig$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$loadPreviewConfig$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r8 = r0.L$1
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository r8 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository) r8
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L36
            goto L7f
        L36:
            r8 = move-exception
            goto L8d
        L38:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r6
        L3e:
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r5
            goto L60
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.List r9 = r8.previewConfigs
            if (r9 != 0) goto L91
            kotlinx.coroutines.sync.Mutex r9 = r8.mutex
            r0.L$0 = r9
            r0.I$0 = r3
            r0.label = r5
            java.lang.Object r2 = r9.lock(r6, r0)
            if (r2 != r1) goto L5f
            goto L7b
        L5f:
            r2 = r3
        L60:
            java.util.List r5 = r8.previewConfigs     // Catch: java.lang.Throwable -> L87
            if (r5 != 0) goto L89
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L87
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L87
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L87
            r0.I$1 = r3     // Catch: java.lang.Throwable -> L87
            r0.label = r4     // Catch: java.lang.Throwable -> L87
            kotlinx.coroutines.CoroutineDispatcher r2 = r8.bgDispatcher     // Catch: java.lang.Throwable -> L87
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$loadDataFromXMLByLock$2 r3 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository$loadDataFromXMLByLock$2     // Catch: java.lang.Throwable -> L87
            r3.<init>(r8, r6)     // Catch: java.lang.Throwable -> L87
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r3, r0)     // Catch: java.lang.Throwable -> L87
            if (r0 != r1) goto L7c
        L7b:
            return r1
        L7c:
            r7 = r0
            r0 = r9
            r9 = r7
        L7f:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> L36
            r8.previewConfigs = r9     // Catch: java.lang.Throwable -> L36
            r9 = r0
            goto L89
        L85:
            r0 = r9
            goto L8d
        L87:
            r8 = move-exception
            goto L85
        L89:
            r9.unlock(r6)
            goto L91
        L8d:
            r0.unlock(r6)
            throw r8
        L91:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.loadPreviewConfig(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00c5 -> B:21:0x00c9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object parseTileSpec(java.lang.String r17, kotlin.coroutines.jvm.internal.ContinuationImpl r18) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository.parseTileSpec(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
