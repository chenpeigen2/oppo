package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.data.repository.CarProjectionRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CarProjectionInteractor {
    private final Flow projectionActive;

    public CarProjectionInteractor(CarProjectionRepository carProjectionRepository) {
        this.projectionActive = carProjectionRepository.getProjectionActive();
    }

    public final Flow getProjectionActive() {
        return this.projectionActive;
    }
}
