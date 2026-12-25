package com.oplus.systemui.separate;

import com.android.systemui.plugins.qs.QSHostWrapper;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSeparateQSManager$qSHostWrapper$1 implements QSHostWrapper {
    public /* synthetic */ OplusSeparateQSManager this$0;

    @Override // com.android.systemui.plugins.qs.QSHostWrapper
    public Flow getCurrentTiles() {
        StateFlow currentTiles = this.this$0.currentTilesInteractor.getCurrentTiles();
        OplusSeparateQSManager$qSHostWrapper$1$special$$inlined$map$1 oplusSeparateQSManager$qSHostWrapper$1$special$$inlined$map$1 = new OplusSeparateQSManager$qSHostWrapper$1$special$$inlined$map$1();
        oplusSeparateQSManager$qSHostWrapper$1$special$$inlined$map$1.$this_unsafeTransform$inlined = currentTiles;
        VarHandle.storeStoreFence();
        return oplusSeparateQSManager$qSHostWrapper$1$special$$inlined$map$1;
    }

    @Override // com.android.systemui.plugins.qs.QSHostWrapper
    public Flow getRemoveTiles() {
        OplusSeparateQSManager oplusSeparateQSManager = this.this$0;
        return FlowKt.transformLatest(oplusSeparateQSManager.currentTilesInteractor.getUserId(), new OplusSeparateQSManager$qSHostWrapper$1$special$$inlined$flatMapLatest$1(null, oplusSeparateQSManager));
    }

    @Override // com.android.systemui.plugins.qs.QSHostWrapper
    public StateFlow getUserId() {
        return this.this$0.currentTilesInteractor.getUserId();
    }
}
