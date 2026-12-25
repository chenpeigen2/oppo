package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.log.table.TableLogBuffer;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconInteractorKairosAdapter implements MobileIconInteractor {
    private final StateFlow activity;
    private final StateFlow alwaysShowDataRatIcon;
    private final StateFlow carrierName;
    private final StateFlow carrierNetworkChangeActive;
    private final StateFlow displayInfoNetworkType;
    private final StateFlow isAllowedDuringAirplaneMode;
    private final StateFlow isDataConnected;
    private final StateFlow isDataEnabled;
    private final StateFlow isEmergencyOnly;
    private final StateFlow isForceHidden;
    private final StateFlow isInService;
    private final StateFlow isNonTerrestrial;
    private final StateFlow isRoaming;
    private final StateFlow isSingleCarrier;
    private final StateFlow isSoftSimCard;
    private final StateFlow mobileCellularSubId;
    private final StateFlow mobileIsDefault;
    private final StateFlow networkName;
    private final StateFlow networkTypeIconGroup;
    private final StateFlow showSliceAttribution;
    private final StateFlow signalLevelIcon;
    public final int subscriptionId;
    private final TableLogBuffer tableLogBuffer;

    public MobileIconInteractorKairosAdapter(int i, TableLogBuffer tableLogBuffer, StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, StateFlow stateFlow4, StateFlow stateFlow5, StateFlow stateFlow6, StateFlow stateFlow7, StateFlow stateFlow8, StateFlow stateFlow9, StateFlow stateFlow10, StateFlow stateFlow11, StateFlow stateFlow12, StateFlow stateFlow13, StateFlow stateFlow14, StateFlow stateFlow15, StateFlow stateFlow16, StateFlow stateFlow17, StateFlow stateFlow18, StateFlow stateFlow19, StateFlow stateFlow20, StateFlow stateFlow21) {
        this.subscriptionId = i;
        this.tableLogBuffer = tableLogBuffer;
        this.mobileCellularSubId = stateFlow;
        this.activity = stateFlow2;
        this.mobileIsDefault = stateFlow3;
        this.isDataConnected = stateFlow4;
        this.isInService = stateFlow5;
        this.isEmergencyOnly = stateFlow6;
        this.isDataEnabled = stateFlow7;
        this.alwaysShowDataRatIcon = stateFlow8;
        this.signalLevelIcon = stateFlow9;
        this.networkTypeIconGroup = stateFlow10;
        this.showSliceAttribution = stateFlow11;
        this.isNonTerrestrial = stateFlow12;
        this.networkName = stateFlow13;
        this.carrierName = stateFlow14;
        this.isSingleCarrier = stateFlow15;
        this.isRoaming = stateFlow16;
        this.isForceHidden = stateFlow17;
        this.isAllowedDuringAirplaneMode = stateFlow18;
        this.carrierNetworkChangeActive = stateFlow19;
        this.isSoftSimCard = stateFlow20;
        this.displayInfoNetworkType = stateFlow21;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getDisplayInfoNetworkType() {
        return this.displayInfoNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getSignalLevelIcon() {
        return this.signalLevelIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public int getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isSoftSimCard() {
        return this.isSoftSimCard;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getActivity() {
        return this.activity;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getAlwaysShowDataRatIcon() {
        return this.alwaysShowDataRatIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getNetworkTypeIconGroup() {
        return this.networkTypeIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getShowSliceAttribution() {
        return this.showSliceAttribution;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isDataConnected() {
        return this.isDataConnected;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isDataEnabled() {
        return this.isDataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isForceHidden() {
        return this.isForceHidden;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isSingleCarrier() {
        return this.isSingleCarrier;
    }
}
