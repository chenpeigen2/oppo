package com.oplus.systemui.qs.pipeline.domain.interactor;

import com.oplus.systemui.qs.pipeline.data.model.TileModifySignal;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusTileModifyInteractor$collectTilesModifyEvent$3 implements FlowCollector {
    public /* synthetic */ int $userId;
    public /* synthetic */ OplusTileModifyInteractor this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        TileModifySignal tileModifySignal = (TileModifySignal) obj;
        int i = this.$userId;
        OplusTileModifyInteractor oplusTileModifyInteractor = this.this$0;
        if (tileModifySignal instanceof TileModifySignal.Reset) {
            Object objResetTiles = oplusTileModifyInteractor.resetTiles(i, continuation);
            return objResetTiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objResetTiles : Unit.INSTANCE;
        }
        if (tileModifySignal instanceof TileModifySignal.Add) {
            TileModifySignal.Add add = (TileModifySignal.Add) tileModifySignal;
            Object objAddTile = oplusTileModifyInteractor.addTile(i, add.getSpec(), add.getPosition(), continuation);
            return objAddTile == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddTile : Unit.INSTANCE;
        }
        if (tileModifySignal instanceof TileModifySignal.Remove) {
            Object objRemoveTiles = oplusTileModifyInteractor.removeTiles(i, ((TileModifySignal.Remove) tileModifySignal).getSpecs(), continuation);
            return objRemoveTiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveTiles : Unit.INSTANCE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
