package com.oplus.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.model.RestoreProcessor;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PromoteTileAutoAddable implements AutoAddable, RestoreProcessor {
    private final MutableSharedFlow extraSignalFlow = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
    private final TileSpec spec;

    public PromoteTileAutoAddable(TileSpec tileSpec) {
        this.spec = tileSpec;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public Flow autoAddSignal(int i) {
        boolean zIsPromoteTile = isPromoteTile();
        TileSpec tileSpec = this.spec;
        return FlowKt.merge(zIsPromoteTile ? FlowKt.flowOf(new AutoAddSignal.Add(tileSpec, 0, 6)) : FlowKt.flowOf(new AutoAddSignal.RemoveTracking(tileSpec)), this.extraSignalFlow);
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public AutoAddTracking getAutoAddTracking() {
        return isPromoteTile() ? new AutoAddTracking.IfNotAdded(this.spec) : AutoAddTracking.Always.INSTANCE;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public abstract /* synthetic */ String getDescription();

    public final TileSpec getSpec() {
        return this.spec;
    }

    public abstract boolean isPromoteTile();

    @Override // com.android.systemui.qs.pipeline.data.model.RestoreProcessor
    public Object postProcessRestore(RestoreData restoreData, Continuation continuation) {
        if (isPromoteTile() || !restoreData.getRestoredAutoAddedTiles().contains(this.spec)) {
            return Unit.INSTANCE;
        }
        Object objEmit = this.extraSignalFlow.emit(new AutoAddSignal.RemoveTracking(this.spec), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ Object preProcessRestore(RestoreData restoreData, Continuation continuation) {
        return super.preProcessRestore(restoreData, continuation);
    }
}
