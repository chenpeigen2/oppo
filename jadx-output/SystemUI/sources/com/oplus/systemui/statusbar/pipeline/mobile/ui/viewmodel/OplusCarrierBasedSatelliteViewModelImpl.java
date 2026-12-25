package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl;
import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCarrierBasedSatelliteViewModelImpl implements OplusMobileIconViewModelCommon {
    private final StateFlow activityVisible;
    private final StateFlow icon;
    private final StateFlow isRoaming;
    private final StateFlow isUnstackedUseTheme17;
    private final StateFlow isVisible;
    private final StateFlow mobileActivityResId;
    private final StateFlow networkTypeIcon;
    private final StateFlow networkTypeText;
    private final StateFlow roamId;
    public final int subscriptionId;

    public OplusCarrierBasedSatelliteViewModelImpl(int i, OplusMobileIconInteractorImpl oplusMobileIconInteractorImpl, OplusMobileIconsInteractor oplusMobileIconsInteractor, CoroutineScope coroutineScope) {
        this.subscriptionId = i;
        Boolean bool = Boolean.FALSE;
        this.activityVisible = StateFlowKt.MutableStateFlow(bool);
        this.mobileActivityResId = StateFlowKt.MutableStateFlow(0);
        this.roamId = StateFlowKt.MutableStateFlow(0);
        this.isRoaming = StateFlowKt.MutableStateFlow(bool);
        this.networkTypeIcon = StateFlowKt.MutableStateFlow(null);
        this.networkTypeText = StateFlowKt.MutableStateFlow(null);
        this.isUnstackedUseTheme17 = oplusMobileIconsInteractor.isUnstackedUseTheme17();
        this.icon = oplusMobileIconInteractorImpl.getSignalLevelIcon();
        StateFlow stateFlowIsAirplaneMode = oplusMobileIconsInteractor.isAirplaneMode();
        OplusCarrierBasedSatelliteViewModelImpl$special$$inlined$map$1 oplusCarrierBasedSatelliteViewModelImpl$special$$inlined$map$1 = new OplusCarrierBasedSatelliteViewModelImpl$special$$inlined$map$1();
        oplusCarrierBasedSatelliteViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsAirplaneMode;
        VarHandle.storeStoreFence();
        this.isVisible = FlowKt.stateIn(oplusCarrierBasedSatelliteViewModelImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), bool);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow getActivityVisible() {
        return this.activityVisible;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow getIcon() {
        return this.icon;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow getMobileActivityResId() {
        return this.mobileActivityResId;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow getNetworkTypeIcon() {
        return this.networkTypeIcon;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow getNetworkTypeText() {
        return this.networkTypeText;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow getRoamId() {
        return this.roamId;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public int getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow isRoaming() {
        return this.isRoaming;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow isUnstackedUseTheme17() {
        return this.isUnstackedUseTheme17;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon
    public StateFlow isVisible() {
        return this.isVisible;
    }
}
