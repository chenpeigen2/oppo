package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import android.content.Context;
import android.content.res.Resources;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.SepQSTileQueryHelper;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.addtile.AddTileCalculator;
import com.oplus.systemui.plugins.qs.customize.data.SepTileType;
import com.oplus.systemui.plugins.qs.customize.data.model.TilePreviewsData;
import com.oplus.systemui.plugins.qs.customize.data.model.TileTypeConfig;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewData;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.ResourcePreviewData;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.TilePreviewData;
import com.oplus.systemui.plugins.qs.customize.viewmodel.AllTilesState;
import com.oplus.systemui.plugins.qs.customize.viewmodel.SepQSHostAdapter;
import com.oplus.systemui.plugins.qs.customize.viewmodel.model.DialogPreviewConfig;
import com.oplus.systemui.qs.tiles.OplusInnerFakeTile;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import com.oplusos.systemui.common.viewholder.GridViewHolderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AllTilesInteractor {
    public static final Companion Companion = new Companion();
    private static final String PREFIX = "custom(";
    private static final String TAG = "AllTilesInteractor";
    private final MutableStateFlow _allTileData;
    private final MutableStateFlow _tileTypeConfigFlow;
    private final Flow allSelectableData;
    private final CoroutineDispatcher bgDispatcher;
    private final ContextInstance contextInstance;
    private final CoroutineScope mainScope;
    private final SepMoreTileConfigRepository moreTileConfigRepo;
    private final PanelPluginInteractor panelPluginInteractor;
    private final SepQSHostAdapter separateQSHostAdapter;
    private final OplusSeparateQSPlugin.IStub separateQsPluginStub;
    private final SepStaticTileConfigRepository staticTileConfigRepo;
    public final SepQSTileQueryHelper tileQueryHelper;
    public List tileTypeConfig;
    private final StateFlow tileTypeConfigFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final String getResourceStringByType(Context context, SepTileType sepTileType) {
            Resources resources = context.getResources();
            int iOrdinal = sepTileType.ordinal();
            if (iOrdinal == 0) {
                return resources.getString(R.string.oplus_qs_sep_addtile_label_recommend);
            }
            if (iOrdinal == 1) {
                return resources.getString(R.string.oplus_qs_sep_addtile_label_connectivity_only);
            }
            if (iOrdinal == 2) {
                return resources.getString(R.string.oplus_qs_sep_addtile_label_display_only);
            }
            if (iOrdinal == 3) {
                return resources.getString(R.string.oplus_qs_sep_addtile_label_tools);
            }
            if (iOrdinal == 4) {
                return resources.getString(R.string.oplus_qs_sep_addtile_label_others);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor$startQueryTileByPM$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AllTilesInteractor.this.startQueryTileByPM(this);
        }
    }

    /* renamed from: $r8$lambda$yzs-kr5Lm56w2Alh5x2YDgwfjOI, reason: not valid java name */
    public static Unit m10393$r8$lambda$yzskr5Lm56w2Alh5x2YDgwfjOI(AllTilesInteractor allTilesInteractor, List list) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onStockTilesChanged: tiles: " + (list != null ? Integer.valueOf(list.size()) : null), null, 8);
        CoroutineTracingKt.launchTraced$default(allTilesInteractor.mainScope, "AllTilesInteractor-launch-setScanTileData", allTilesInteractor.bgDispatcher, null, new AllTilesInteractor$startQueryTileByPM$3$1(allTilesInteractor, list, null), 4);
        return Unit.INSTANCE;
    }

    public AllTilesInteractor(ContextInstance contextInstance, OplusSeparateQSPlugin.IStub iStub, PanelPluginInteractor panelPluginInteractor, SepQSHostAdapter sepQSHostAdapter, SepMoreTileConfigRepository sepMoreTileConfigRepository, SepStaticTileConfigRepository sepStaticTileConfigRepository, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.contextInstance = contextInstance;
        this.separateQsPluginStub = iStub;
        this.panelPluginInteractor = panelPluginInteractor;
        this.separateQSHostAdapter = sepQSHostAdapter;
        this.moreTileConfigRepo = sepMoreTileConfigRepository;
        this.staticTileConfigRepo = sepStaticTileConfigRepository;
        this.mainScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        MutableStateFlow mutableStateFlowTraceAs = FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(AllTilesState.Loading.INSTANCE), "AllTilesInteractor-flow-allTileData");
        this._allTileData = mutableStateFlowTraceAs;
        MutableStateFlow mutableStateFlowTraceAs2 = FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList()), "AllTilesInteractor-flow-tileTypeConfigFlow");
        this._tileTypeConfigFlow = mutableStateFlowTraceAs2;
        this.tileTypeConfigFlow = FlowKt.asStateFlow(mutableStateFlowTraceAs2);
        this.tileQueryHelper = iStub.bindSepQSTileQueryHelper();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "startLoadPreViewConfig", null, 8);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "AllTilesInteractor-launch-loadPreViewConfig", coroutineDispatcher, null, new AllTilesInteractor$loadPreViewConfig$1(this, null), 4);
        this.allSelectableData = FlowKt.transformLatest(mutableStateFlowTraceAs, new AllTilesInteractor$special$$inlined$flatMapLatest$1(this, null));
    }

    public static final List access$convertDataToUIConfig(AllTilesInteractor allTilesInteractor, List list) {
        Resources resources = allTilesInteractor.contextInstance.getSysUiContext().getResources();
        List<TileTypeConfig> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (TileTypeConfig tileTypeConfig : list2) {
            List<TilePreviewsData> tileList = tileTypeConfig.getTileList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tileList, 10));
            for (TilePreviewsData tilePreviewsData : tileList) {
                String tileSpec = tilePreviewsData.getTileSpec();
                arrayList2.add(new GridData(GridViewHolderKt.toUniqueLong(tilePreviewsData.getTileSpec()), tilePreviewsData.getDefaultSize(), Intrinsics.areEqual(tileSpec, OplusInnerFakeTile.SPEC_BRIGHTNESS_VOLUME) ? new ResourcePreviewData(AddTileCalculator.INSTANCE.getBrightnessVolumePreviewDrawable(allTilesInteractor.contextInstance.getSysUiContext()), resources.getString(R.string.oplus_qs_sep_brightness_volume), tilePreviewsData.getTileSpec()) : Intrinsics.areEqual(tileSpec, OplusInnerFakeTile.SPEC_MEDIA) ? new ResourcePreviewData(AddTileCalculator.INSTANCE.getMediaPreviewDrawable(allTilesInteractor.contextInstance.getSysUiContext()), resources.getString(R.string.oplus_qs_sep_media), tilePreviewsData.getTileSpec()) : new TilePreviewData(tilePreviewsData.getIcon(), tilePreviewsData.getLabel(), tilePreviewsData.getTileSpec(), tilePreviewsData.getSecondaryLabel())));
            }
            arrayList.add(new DialogPreviewConfig(Companion.getResourceStringByType(allTilesInteractor.contextInstance.getSysUiContext(), tileTypeConfig.getTileType()), arrayList2));
        }
        return arrayList;
    }

    public static final Object access$setScanTileData(AllTilesInteractor allTilesInteractor, List list, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(allTilesInteractor.bgDispatcher, new AllTilesInteractor$setScanTileData$2(allTilesInteractor, list, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static final List access$toTilePreviewsDataForConfig(AllTilesInteractor allTilesInteractor, List list, List list2) {
        allTilesInteractor.getClass();
        List<TilePreviewsData> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (TilePreviewsData tilePreviewsData : list3) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                SepQSTileQueryHelper.TileInfo tileInfo = (SepQSTileQueryHelper.TileInfo) it.next();
                if (Intrinsics.areEqual(tilePreviewsData.getTileSpec(), tileInfo.getSpec())) {
                    tilePreviewsData.setLabel(tileInfo.getState().label.toString());
                    tilePreviewsData.setIcon((!StringsKt__StringsKt.contains((CharSequence) tilePreviewsData.getTileSpec(), (CharSequence) PREFIX, false) || tileInfo.getState().iconSupplier == null) ? tileInfo.getState().icon : tileInfo.getState().iconSupplier.get());
                }
            }
            arrayList.add(tilePreviewsData);
        }
        return arrayList;
    }

    public static /* synthetic */ void getAllSelectableData$annotations() {
    }

    public final Flow getAllSelectableData() {
        return this.allSelectableData;
    }

    public final CharSequence getLabelOfSpec(String str) {
        Object obj;
        BasePreviewData basePreviewData;
        CharSequence label;
        if (this._allTileData.getValue() instanceof AllTilesState.Normal) {
            List<DialogPreviewConfig> dialogPreviewConfig = ((AllTilesState.Normal) this._allTileData.getValue()).getDialogPreviewConfig();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = dialogPreviewConfig.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((DialogPreviewConfig) it.next()).getTiles());
            }
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (Intrinsics.areEqual(((BasePreviewData) ((GridData) obj).getData()).getSpec(), str)) {
                    break;
                }
            }
            GridData gridData = (GridData) obj;
            if (gridData != null && (basePreviewData = (BasePreviewData) gridData.getData()) != null && (label = basePreviewData.getLabel()) != null) {
                return label;
            }
        }
        return "";
    }

    public final StateFlow getTileTypeConfigFlow() {
        return this.tileTypeConfigFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startQueryTileByPM(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor$startQueryTileByPM$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor$startQueryTileByPM$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor$startQueryTileByPM$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r1 = r0.L$1
            com.android.systemui.plugins.qs.SepQSTileQueryHelper r1 = (com.android.systemui.plugins.qs.SepQSTileQueryHelper) r1
            java.lang.Object r0 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.viewmodel.UserQSTileAndConfig r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.UserQSTileAndConfig) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = "startQueryTileByPM"
            r2 = 8
            java.lang.String r5 = "QuickSettings"
            java.lang.String r6 = "AllTilesInteractor"
            com.oplusos.systemui.common.util.LogUtil.i$default(r5, r6, r8, r3, r2)
            com.oplus.systemui.plugins.qs.customize.viewmodel.SepQSHostAdapter r8 = r7.separateQSHostAdapter
            com.oplus.systemui.plugins.qs.customize.viewmodel.UserQSTileAndConfig r8 = r8.getCurrentTileAndUiConfig()
            com.android.systemui.plugins.qs.SepQSTileQueryHelper r2 = r7.tileQueryHelper
            if (r2 != 0) goto L52
            goto L53
        L52:
            r3 = r2
        L53:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository r2 = r7.staticTileConfigRepo
            r0.L$0 = r8
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r0 = r2.getTileConfigs(r0)
            if (r0 != r1) goto L62
            return r1
        L62:
            r1 = r0
            r0 = r8
            r8 = r1
            r1 = r3
        L66:
            java.util.Map r8 = (java.util.Map) r8
            java.util.Set r8 = r8.keySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.toList(r8)
            java.util.List r0 = r0.getTileConfigs()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L87:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L9b
            java.lang.Object r3 = r0.next()
            com.oplus.systemui.plugins.qs.customize.data.model.TileConfig r3 = (com.oplus.systemui.plugins.qs.customize.data.model.TileConfig) r3
            java.lang.String r3 = r3.getTileSpec()
            r2.add(r3)
            goto L87
        L9b:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.querySepTile(r8, r2, r0)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor.startQueryTileByPM(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void stopQueryTileByPM() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "stopQueryTileByPM", null, 8);
        List list = this.tileTypeConfig;
        if (list != null) {
            List<TileTypeConfig> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (TileTypeConfig tileTypeConfig : list2) {
                List<TilePreviewsData> tileList = tileTypeConfig.getTileList();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tileList, 10));
                for (TilePreviewsData tilePreviewsData : tileList) {
                    arrayList2.add(tilePreviewsData.copy(tilePreviewsData.tileSpec, "", null, null, tilePreviewsData.defaultSize, tilePreviewsData.secondaryLabel));
                }
                arrayList.add(tileTypeConfig.copy(tileTypeConfig.tileType, arrayList2));
            }
            this.tileTypeConfig = arrayList;
        } else {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "tileTypeConfig not initialized, must be initialized before use", null, 8);
        }
        this._allTileData.setValue(AllTilesState.Loading.INSTANCE);
    }
}
