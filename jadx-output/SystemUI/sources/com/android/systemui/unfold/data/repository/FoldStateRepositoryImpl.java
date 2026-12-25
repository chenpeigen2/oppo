package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.updates.FoldStateProvider;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FoldStateRepositoryImpl implements FoldStateRepository {
    private final FoldStateProvider foldStateProvider;

    public FoldStateRepositoryImpl(FoldStateProvider foldStateProvider) {
        this.foldStateProvider = foldStateProvider;
    }

    @Override // com.android.systemui.unfold.data.repository.FoldStateRepository
    public Flow getFoldUpdate() {
        return FlowKt.buffer$default(-1, 2, FlowKt.callbackFlow(new FoldStateRepositoryImpl$foldUpdate$1(this, null)));
    }

    @Override // com.android.systemui.unfold.data.repository.FoldStateRepository
    public Flow getHingeAngle() {
        return FlowKt.buffer$default(-1, 2, FlowKt.callbackFlow(new FoldStateRepositoryImpl$hingeAngle$1(this, null)));
    }
}
