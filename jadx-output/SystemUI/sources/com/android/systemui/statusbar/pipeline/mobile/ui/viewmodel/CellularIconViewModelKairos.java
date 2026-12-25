package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CellularIconViewModelKairos implements MobileIconViewModelKairosCommon, KairosBuilder {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State activity;
    private final State activityContainerVisible;
    private final State activityInVisible;
    private final State activityOutVisible;
    private final State contentDescription;
    private final MobileIconInteractorKairos iconInteractor;
    private final State isVisible;
    private final State networkTypeBackground;
    private final State networkTypeIcon;
    private final State roaming;
    private final State showNetworkTypeIcon;
    public final int subscriptionId;

    public CellularIconViewModelKairos(int i, MobileIconInteractorKairos mobileIconInteractorKairos, AirplaneModeInteractor airplaneModeInteractor, ConnectivityConstants connectivityConstants) {
        State stateBuildState;
        this.subscriptionId = i;
        this.iconInteractor = mobileIconInteractorKairos;
        final int i2 = 2;
        if (connectivityConstants.getHasDataCapabilities()) {
            CellularIconViewModelKairos$$ExternalSyntheticLambda3 cellularIconViewModelKairos$$ExternalSyntheticLambda3 = new CellularIconViewModelKairos$$ExternalSyntheticLambda3(i2);
            cellularIconViewModelKairos$$ExternalSyntheticLambda3.f$1 = airplaneModeInteractor;
            cellularIconViewModelKairos$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            stateBuildState = buildState(cellularIconViewModelKairos$$ExternalSyntheticLambda3);
        } else {
            stateBuildState = StateKt.stateOf(Boolean.FALSE);
        }
        this.isVisible = stateBuildState;
        State signalLevelIcon = getIconInteractor().getSignalLevelIcon();
        State networkName = getIconInteractor().getNetworkName();
        CellularIconViewModelKairos$$ExternalSyntheticLambda1 cellularIconViewModelKairos$$ExternalSyntheticLambda1 = new CellularIconViewModelKairos$$ExternalSyntheticLambda1();
        cellularIconViewModelKairos$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.contentDescription = CombineKt.combine(signalLevelIcon, networkName, cellularIconViewModelKairos$$ExternalSyntheticLambda1);
        State stateCombine = CombineKt.combine(getIconInteractor().isDataConnected(), getIconInteractor().isDataEnabled(), getIconInteractor().getAlwaysShowDataRatIcon(), getIconInteractor().getMobileIsDefault(), getIconInteractor().getCarrierNetworkChangeActive(), new CellularIconViewModelKairos$$ExternalSyntheticLambda2());
        final int i3 = 0;
        CellularIconViewModelKairos$$ExternalSyntheticLambda3 cellularIconViewModelKairos$$ExternalSyntheticLambda32 = new CellularIconViewModelKairos$$ExternalSyntheticLambda3(i3);
        cellularIconViewModelKairos$$ExternalSyntheticLambda32.f$0 = this;
        cellularIconViewModelKairos$$ExternalSyntheticLambda32.f$1 = stateCombine;
        VarHandle.storeStoreFence();
        onActivated(cellularIconViewModelKairos$$ExternalSyntheticLambda32);
        this.showNetworkTypeIcon = stateCombine;
        this.networkTypeIcon = CombineKt.combine(getIconInteractor().getNetworkTypeIconGroup(), stateCombine, new CellularIconViewModelKairos$$ExternalSyntheticLambda4());
        this.networkTypeBackground = StateKt.map(getIconInteractor().getShowSliceAttribution(), new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Icon.Resource resource;
                switch (i3) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        if (zBooleanValue) {
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background_updated, null);
                        } else {
                            if (!zBooleanValue) {
                                return null;
                            }
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background, null);
                        }
                        return resource;
                    case 1:
                        DataActivityModel dataActivityModel = (DataActivityModel) obj2;
                        return Boolean.valueOf(dataActivityModel != null ? dataActivityModel.getHasActivityIn() : false);
                    case 2:
                        DataActivityModel dataActivityModel2 = (DataActivityModel) obj2;
                        return Boolean.valueOf(dataActivityModel2 != null ? dataActivityModel2.getHasActivityOut() : false);
                    default:
                        DataActivityModel dataActivityModel3 = (DataActivityModel) obj2;
                        if (dataActivityModel3 != null && (dataActivityModel3.getHasActivityIn() || dataActivityModel3.getHasActivityOut())) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        State stateIsRoaming = getIconInteractor().isRoaming();
        final int i4 = 1;
        CellularIconViewModelKairos$$ExternalSyntheticLambda3 cellularIconViewModelKairos$$ExternalSyntheticLambda33 = new CellularIconViewModelKairos$$ExternalSyntheticLambda3(i4);
        cellularIconViewModelKairos$$ExternalSyntheticLambda33.f$1 = stateIsRoaming;
        cellularIconViewModelKairos$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        onActivated(cellularIconViewModelKairos$$ExternalSyntheticLambda33);
        this.roaming = stateIsRoaming;
        State stateStateOf = !connectivityConstants.getShouldShowActivityConfig() ? StateKt.stateOf(null) : getIconInteractor().getActivity();
        this.activity = stateStateOf;
        this.activityInVisible = StateKt.map(stateStateOf, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Icon.Resource resource;
                switch (i4) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        if (zBooleanValue) {
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background_updated, null);
                        } else {
                            if (!zBooleanValue) {
                                return null;
                            }
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background, null);
                        }
                        return resource;
                    case 1:
                        DataActivityModel dataActivityModel = (DataActivityModel) obj2;
                        return Boolean.valueOf(dataActivityModel != null ? dataActivityModel.getHasActivityIn() : false);
                    case 2:
                        DataActivityModel dataActivityModel2 = (DataActivityModel) obj2;
                        return Boolean.valueOf(dataActivityModel2 != null ? dataActivityModel2.getHasActivityOut() : false);
                    default:
                        DataActivityModel dataActivityModel3 = (DataActivityModel) obj2;
                        if (dataActivityModel3 != null && (dataActivityModel3.getHasActivityIn() || dataActivityModel3.getHasActivityOut())) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        this.activityOutVisible = StateKt.map(stateStateOf, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Icon.Resource resource;
                switch (i2) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        if (zBooleanValue) {
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background_updated, null);
                        } else {
                            if (!zBooleanValue) {
                                return null;
                            }
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background, null);
                        }
                        return resource;
                    case 1:
                        DataActivityModel dataActivityModel = (DataActivityModel) obj2;
                        return Boolean.valueOf(dataActivityModel != null ? dataActivityModel.getHasActivityIn() : false);
                    case 2:
                        DataActivityModel dataActivityModel2 = (DataActivityModel) obj2;
                        return Boolean.valueOf(dataActivityModel2 != null ? dataActivityModel2.getHasActivityOut() : false);
                    default:
                        DataActivityModel dataActivityModel3 = (DataActivityModel) obj2;
                        if (dataActivityModel3 != null && (dataActivityModel3.getHasActivityIn() || dataActivityModel3.getHasActivityOut())) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i5 = 3;
        this.activityContainerVisible = StateKt.map(stateStateOf, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Icon.Resource resource;
                switch (i5) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        if (zBooleanValue) {
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background_updated, null);
                        } else {
                            if (!zBooleanValue) {
                                return null;
                            }
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background, null);
                        }
                        return resource;
                    case 1:
                        DataActivityModel dataActivityModel = (DataActivityModel) obj2;
                        return Boolean.valueOf(dataActivityModel != null ? dataActivityModel.getHasActivityIn() : false);
                    case 2:
                        DataActivityModel dataActivityModel2 = (DataActivityModel) obj2;
                        return Boolean.valueOf(dataActivityModel2 != null ? dataActivityModel2.getHasActivityOut() : false);
                    default:
                        DataActivityModel dataActivityModel3 = (DataActivityModel) obj2;
                        if (dataActivityModel3 != null && (dataActivityModel3.getHasActivityIn() || dataActivityModel3.getHasActivityOut())) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder, com.android.systemui.KairosActivatable
    public void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> Events buildEvents(Function1 function1) {
        return this.$$delegate_0.buildEvents(function1);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <K, V> Incremental buildIncremental(Function1 function1) {
        return this.$$delegate_0.buildIncremental(function1);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> State buildState(Function1 function1) {
        return this.$$delegate_0.buildState(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityContainerVisible() {
        return this.activityContainerVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityInVisible() {
        return this.activityInVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityOutVisible() {
        return this.activityOutVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getIcon() {
        return getIconInteractor().getSignalLevelIcon();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public MobileIconInteractorKairos getIconInteractor() {
        return this.iconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getNetworkTypeBackground() {
        return this.networkTypeBackground;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getNetworkTypeIcon() {
        return this.networkTypeIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getRoaming() {
        return this.roaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public int getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State isVisible() {
        return this.isVisible;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
