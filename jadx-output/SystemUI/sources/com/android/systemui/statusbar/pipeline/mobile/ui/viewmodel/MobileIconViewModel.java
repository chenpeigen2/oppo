package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconViewModel implements MobileIconViewModelCommon {
    private final Flow activityContainerVisible;
    private final Flow activityInVisible;
    private final Flow activityOutVisible;
    private final Lazy cellProvider$delegate;
    private final Flow contentDescription;
    private final Flow icon;
    private final StateFlow isVisible;
    private final StateFlow networkTypeBackground;
    private final Flow networkTypeIcon;
    private final Flow roaming;
    private final Lazy satelliteProvider$delegate;
    public final int subscriptionId;
    private final Flow vmProvider;

    public static MobileIconViewModelCommon $r8$lambda$nJcx0tY0wUjT0XEPywxtc4T5X3o(MobileIconViewModel mobileIconViewModel, boolean z) {
        return z ? mobileIconViewModel.getSatelliteProvider() : mobileIconViewModel.getCellProvider();
    }

    public MobileIconViewModel(int i, MobileIconInteractor mobileIconInteractor, AirplaneModeInteractor airplaneModeInteractor, ConnectivityConstants connectivityConstants, CoroutineScope coroutineScope) {
        this.subscriptionId = i;
        MobileIconViewModel$$ExternalSyntheticLambda0 mobileIconViewModel$$ExternalSyntheticLambda0 = new MobileIconViewModel$$ExternalSyntheticLambda0();
        mobileIconViewModel$$ExternalSyntheticLambda0.f$0 = this;
        mobileIconViewModel$$ExternalSyntheticLambda0.f$1 = mobileIconInteractor;
        mobileIconViewModel$$ExternalSyntheticLambda0.f$2 = airplaneModeInteractor;
        mobileIconViewModel$$ExternalSyntheticLambda0.f$3 = connectivityConstants;
        mobileIconViewModel$$ExternalSyntheticLambda0.f$4 = coroutineScope;
        VarHandle.storeStoreFence();
        this.cellProvider$delegate = LazyKt__LazyJVMKt.lazy(mobileIconViewModel$$ExternalSyntheticLambda0);
        MobileIconViewModel$$ExternalSyntheticLambda1 mobileIconViewModel$$ExternalSyntheticLambda1 = new MobileIconViewModel$$ExternalSyntheticLambda1();
        mobileIconViewModel$$ExternalSyntheticLambda1.f$0 = this;
        mobileIconViewModel$$ExternalSyntheticLambda1.f$1 = airplaneModeInteractor;
        mobileIconViewModel$$ExternalSyntheticLambda1.f$2 = mobileIconInteractor;
        mobileIconViewModel$$ExternalSyntheticLambda1.f$3 = coroutineScope;
        VarHandle.storeStoreFence();
        this.satelliteProvider$delegate = LazyKt__LazyJVMKt.lazy(mobileIconViewModel$$ExternalSyntheticLambda1);
        Flow flowIsNonTerrestrial = mobileIconInteractor.isNonTerrestrial();
        MobileIconViewModel$$ExternalSyntheticLambda2 mobileIconViewModel$$ExternalSyntheticLambda2 = new MobileIconViewModel$$ExternalSyntheticLambda2();
        mobileIconViewModel$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(flowIsNonTerrestrial);
        MobileIconViewModel$special$$inlined$mapDirect$1 mobileIconViewModel$special$$inlined$mapDirect$1 = new MobileIconViewModel$special$$inlined$mapDirect$1();
        mobileIconViewModel$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        mobileIconViewModel$special$$inlined$mapDirect$1.$callee$inlined = mobileIconViewModel$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(mobileIconViewModel$special$$inlined$mapDirect$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), getCellProvider());
        this.vmProvider = stateFlowStateIn;
        this.isVisible = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.FALSE);
        this.icon = FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$2(3, null));
        this.contentDescription = FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$3(3, null));
        this.roaming = FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$4(3, null));
        this.networkTypeIcon = FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$5(3, null));
        this.networkTypeBackground = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$6(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.activityInVisible = FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$7(3, null));
        this.activityOutVisible = FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$8(3, null));
        this.activityContainerVisible = FlowKt.transformLatest(stateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$9(3, null));
    }

    private final CellularIconViewModel getCellProvider() {
        return (CellularIconViewModel) this.cellProvider$delegate.getValue();
    }

    private final CarrierBasedSatelliteViewModelImpl getSatelliteProvider() {
        return (CarrierBasedSatelliteViewModelImpl) this.satelliteProvider$delegate.getValue();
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
