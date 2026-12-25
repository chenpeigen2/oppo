package com.oplus.systemui.statusbar.pipeline.battery.domain.interactor;

import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface StatBatteryIconInteractor {
    StateFlow getBatteryLevel();

    StateFlow getBatteryStyle();

    StateFlow getChargeState();

    StateFlow getSpeedModeTurnedOn();

    StateFlow isSavingMode();
}
