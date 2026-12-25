package com.android.systemui.qs.tiles.impl.airplane.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AirplaneModeTileDataInteractor implements QSTileDataInteractor {
    private final AirplaneModeRepository airplaneModeRepository;

    public AirplaneModeTileDataInteractor(AirplaneModeRepository airplaneModeRepository) {
        this.airplaneModeRepository = airplaneModeRepository;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        StateFlow stateFlowIsAirplaneMode = this.airplaneModeRepository.isAirplaneMode();
        AirplaneModeTileDataInteractor$tileData$$inlined$map$1 airplaneModeTileDataInteractor$tileData$$inlined$map$1 = new AirplaneModeTileDataInteractor$tileData$$inlined$map$1();
        airplaneModeTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsAirplaneMode;
        VarHandle.storeStoreFence();
        return airplaneModeTileDataInteractor$tileData$$inlined$map$1;
    }
}
