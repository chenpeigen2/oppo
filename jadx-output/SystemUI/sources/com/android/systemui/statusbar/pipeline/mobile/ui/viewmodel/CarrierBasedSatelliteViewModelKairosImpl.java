package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CarrierBasedSatelliteViewModelKairosImpl implements MobileIconViewModelKairosCommon {
    private final State activityContainerVisible;
    private final State activityInVisible;
    private final State activityOutVisible;
    private final MobileIconInteractorKairos iconInteractor;
    private final State isVisible;
    private final State networkTypeBackground;
    private final State roaming;
    public final int subscriptionId;
    private final State contentDescription = StateKt.stateOf(null);
    private final State networkTypeIcon = StateKt.stateOf(null);

    public CarrierBasedSatelliteViewModelKairosImpl(int i, MobileIconInteractorKairos mobileIconInteractorKairos, State state) {
        this.subscriptionId = i;
        this.iconInteractor = mobileIconInteractorKairos;
        this.isVisible = StateKt.map(state, new CarrierBasedSatelliteViewModelKairosImpl$$ExternalSyntheticLambda0());
        Boolean bool = Boolean.FALSE;
        this.roaming = StateKt.stateOf(bool);
        this.networkTypeBackground = StateKt.stateOf(null);
        this.activityInVisible = StateKt.stateOf(bool);
        this.activityOutVisible = StateKt.stateOf(bool);
        this.activityContainerVisible = StateKt.stateOf(bool);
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
}
