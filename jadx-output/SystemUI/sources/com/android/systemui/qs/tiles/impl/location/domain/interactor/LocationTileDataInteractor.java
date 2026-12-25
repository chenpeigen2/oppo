package com.android.systemui.qs.tiles.impl.location.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.util.kotlin.LocationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationTileDataInteractor implements QSTileDataInteractor {
    private final LocationController locationController;

    public LocationTileDataInteractor(LocationController locationController) {
        this.locationController = locationController;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        Flow flowIsLocationEnabledFlow = LocationControllerExtKt.isLocationEnabledFlow(this.locationController);
        LocationTileDataInteractor$tileData$$inlined$map$1 locationTileDataInteractor$tileData$$inlined$map$1 = new LocationTileDataInteractor$tileData$$inlined$map$1();
        locationTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowIsLocationEnabledFlow;
        VarHandle.storeStoreFence();
        return locationTileDataInteractor$tileData$$inlined$map$1;
    }
}
