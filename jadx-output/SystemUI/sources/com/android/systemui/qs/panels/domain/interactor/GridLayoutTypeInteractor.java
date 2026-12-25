package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.GridLayoutTypeRepository;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GridLayoutTypeInteractor {
    private final Flow layout;
    private final GridLayoutTypeRepository repo;

    public GridLayoutTypeInteractor(GridLayoutTypeRepository gridLayoutTypeRepository, ShadeModeInteractor shadeModeInteractor) {
        this.repo = gridLayoutTypeRepository;
        this.layout = FlowKt.transformLatest(shadeModeInteractor.getShadeMode(), new GridLayoutTypeInteractor$special$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow getLayout() {
        return this.layout;
    }
}
