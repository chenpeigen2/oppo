package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsViewModelKairos$trackedInteractor$1 implements MobileIconInteractorKairos {
    public State activity;
    public State alwaysShowDataRatIcon;
    public State carrierName;
    public State carrierNetworkChangeActive;
    public String defaultName;
    public State iconInteractorState;
    public State isAllowedDuringAirplaneMode;
    public State isDataConnected;
    public State isDataEnabled;
    public State isEmergencyOnly;
    public State isForceHidden;
    public State isInService;
    public State isNonTerrestrial;
    public State isRoaming;
    public State isSingleCarrier;
    public State mobileIsDefault;
    public State networkName;
    public State networkTypeIconGroup;
    public State showSliceAttribution;
    public State signalLevelIcon;
    public int subscriptionId;
    public TableLogBuffer tableLogBuffer;

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getActivity() {
        return this.activity;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getAlwaysShowDataRatIcon() {
        return this.alwaysShowDataRatIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    public final String getDefaultName() {
        return this.defaultName;
    }

    public final State getIconInteractorState() {
        return this.iconInteractorState;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getNetworkTypeIconGroup() {
        return this.networkTypeIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getShowSliceAttribution() {
        return this.showSliceAttribution;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getSignalLevelIcon() {
        return this.signalLevelIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public int getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isDataConnected() {
        return this.isDataConnected;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isDataEnabled() {
        return this.isDataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isForceHidden() {
        return this.isForceHidden;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public final State isSingleCarrier() {
        return this.isSingleCarrier;
    }

    public final State latest(Object obj, Function1 function1) {
        State state = this.iconInteractorState;
        MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19 mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19 = new MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19(0);
        mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19.f$0 = function1;
        mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19.f$1 = obj;
        VarHandle.storeStoreFence();
        return StateKt.flatMap(state, mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19);
    }
}
