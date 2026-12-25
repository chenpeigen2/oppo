package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository;
import com.android.systemui.qs.panels.data.repository.StockTilesRepository;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTilesListInteractor {
    private final IconAndNameCustomRepository iconAndNameCustomRepository;
    private final QSTileConfigProvider qsTileConfigProvider;
    private final StockTilesRepository stockTilesRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor$getTilesToEdit$1, reason: invalid class name */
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
            return EditTilesListInteractor.this.getTilesToEdit(this);
        }
    }

    public EditTilesListInteractor(StockTilesRepository stockTilesRepository, QSTileConfigProvider qSTileConfigProvider, IconAndNameCustomRepository iconAndNameCustomRepository) {
        this.stockTilesRepository = stockTilesRepository;
        this.qsTileConfigProvider = qSTileConfigProvider;
        this.iconAndNameCustomRepository = iconAndNameCustomRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getTilesToEdit(kotlin.coroutines.Continuation r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor$getTilesToEdit$1 r0 = (com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor$getTilesToEdit$1 r0 = new com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor$getTilesToEdit$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L32
            java.lang.Object r12 = r0.L$1
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto Le4
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            r12 = 0
            return r12
        L39:
            kotlin.ResultKt.throwOnFailure(r13)
            com.android.systemui.qs.panels.data.repository.StockTilesRepository r13 = r12.stockTilesRepository
            java.util.List r13 = r13.getStockTiles()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r13, r4)
            r2.<init>(r4)
            java.util.Iterator r13 = r13.iterator()
        L53:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto Ld0
            java.lang.Object r4 = r13.next()
            r6 = r4
            com.android.systemui.qs.pipeline.shared.TileSpec r6 = (com.android.systemui.qs.pipeline.shared.TileSpec) r6
            com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider r4 = r12.qsTileConfigProvider
            java.lang.String r5 = r6.getSpec()
            boolean r4 = r4.hasConfig(r5)
            if (r4 == 0) goto La9
            com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider r4 = r12.qsTileConfigProvider
            java.lang.String r5 = r6.getSpec()
            com.android.systemui.qs.tiles.base.shared.model.QSTileConfig r4 = r4.getConfig(r5)
            com.android.systemui.qs.panels.shared.model.EditTileData r5 = new com.android.systemui.qs.panels.shared.model.EditTileData
            com.android.systemui.common.shared.model.Icon$Resource r7 = new com.android.systemui.common.shared.model.Icon$Resource
            com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig r8 = r4.getUiConfig()
            int r8 = r8.getIconRes()
            com.android.systemui.common.shared.model.ContentDescription$Resource r9 = new com.android.systemui.common.shared.model.ContentDescription$Resource
            com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig r10 = r4.getUiConfig()
            int r10 = r10.getLabelRes()
            r9.<init>(r10)
            r7.<init>(r8, r9)
            com.android.systemui.common.shared.model.Text$Resource r8 = new com.android.systemui.common.shared.model.Text$Resource
            com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig r9 = r4.getUiConfig()
            int r9 = r9.getLabelRes()
            r8.<init>(r9)
            r10 = 0
            com.android.systemui.qs.shared.model.TileCategory r11 = r4.getCategory()
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            goto Lcc
        La9:
            com.android.systemui.qs.panels.shared.model.EditTileData r5 = new com.android.systemui.qs.panels.shared.model.EditTileData
            com.android.systemui.common.shared.model.Icon$Resource r7 = new com.android.systemui.common.shared.model.Icon$Resource
            com.android.systemui.common.shared.model.ContentDescription$Loaded r4 = new com.android.systemui.common.shared.model.ContentDescription$Loaded
            java.lang.String r8 = r6.getSpec()
            r4.<init>(r8)
            r8 = 17301620(0x1080074, float:2.497958E-38)
            r7.<init>(r8, r4)
            com.android.systemui.common.shared.model.Text$Loaded r8 = new com.android.systemui.common.shared.model.Text$Loaded
            java.lang.String r4 = r6.getSpec()
            r8.<init>(r4)
            r10 = 0
            com.android.systemui.qs.shared.model.TileCategory r11 = com.android.systemui.qs.shared.model.TileCategory.UNKNOWN
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
        Lcc:
            r2.add(r5)
            goto L53
        Ld0:
            com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository r12 = r12.iconAndNameCustomRepository
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r13
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r13 = r12.getCustomTileData(r0)
            if (r13 != r1) goto Le3
            return r1
        Le3:
            r12 = r2
        Le4:
            java.util.List r13 = (java.util.List) r13
            com.android.systemui.qs.panels.domain.model.EditTilesModel r0 = new com.android.systemui.qs.panels.domain.model.EditTilesModel
            r0.<init>(r12, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor.getTilesToEdit(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
