package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CarrierBasedSatelliteViewModelImpl implements MobileIconViewModelCommon {
    private final Flow activityContainerVisible;
    private final Flow activityInVisible;
    private final Flow activityOutVisible;
    private final Flow contentDescription;
    private final Flow icon;
    private final StateFlow isVisible;
    private final StateFlow networkTypeBackground;
    private final Flow networkTypeIcon;
    private final Flow roaming;
    public final int subscriptionId;

    public CarrierBasedSatelliteViewModelImpl(int i, AirplaneModeInteractor airplaneModeInteractor, MobileIconInteractor mobileIconInteractor, CoroutineScope coroutineScope) {
        this.subscriptionId = i;
        StateFlow stateFlowIsAirplaneMode = airplaneModeInteractor.isAirplaneMode();
        CarrierBasedSatelliteViewModelImpl$special$$inlined$map$1 carrierBasedSatelliteViewModelImpl$special$$inlined$map$1 = new CarrierBasedSatelliteViewModelImpl$special$$inlined$map$1();
        carrierBasedSatelliteViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsAirplaneMode;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isVisible = FlowKt.stateIn(carrierBasedSatelliteViewModelImpl$special$$inlined$map$1, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.icon = mobileIconInteractor.getSignalLevelIcon();
        this.contentDescription = StateFlowKt.MutableStateFlow(null);
        this.networkTypeIcon = FlowKt.flowOf((Object) null);
        this.roaming = FlowKt.flowOf(bool);
        this.networkTypeBackground = StateFlowKt.MutableStateFlow(null);
        this.activityInVisible = FlowKt.flowOf(bool);
        this.activityOutVisible = FlowKt.flowOf(bool);
        this.activityContainerVisible = FlowKt.flowOf(bool);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityContainerVisible() {
        return this.activityContainerVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityInVisible() {
        return this.activityInVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityOutVisible() {
        return this.activityOutVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getIcon() {
        return this.icon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public StateFlow getNetworkTypeBackground() {
        return this.networkTypeBackground;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getNetworkTypeIcon() {
        return this.networkTypeIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getRoaming() {
        return this.roaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public int getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public StateFlow isVisible() {
        return this.isVisible;
    }
}
