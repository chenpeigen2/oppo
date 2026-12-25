package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor;
import com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UprightChargingInteractorImpl implements UprightChargingInteractor {
    private final Flow isTriggered;

    public UprightChargingInteractorImpl(BatteryRepository batteryRepository, PosturingInteractor posturingInteractor) {
        this.isTriggered = FlowKt.transformLatest(FlowKt.distinctUntilChanged(batteryRepository.isPluggedIn()), new UprightChargingInteractorImpl$special$$inlined$flatMapLatest$1(posturingInteractor, null));
    }

    @Override // com.android.systemui.communal.domain.interactor.UprightChargingInteractor
    public Flow isTriggered() {
        return this.isTriggered;
    }
}
