package com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.oplus.systemui.statusbar.policy.MobileIconSets;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusMobileIconsInteractor {
    StateFlow getActiveMobileDataSubscriptionId();

    MobileIconSets getCurrentMobileIconSets();

    StateFlow getDefaultConnections();

    StateFlow getForceHiddenHDPlus();

    StateFlow getMobileIconInteractors();

    StateFlow getMobileIconSets();

    StateFlow getSignalIconDisplayMode();

    StateFlow getSimState();

    StateFlow getWifiIcon();

    StateFlow is5GNewCall();

    StateFlow isAirplaneMode();

    StateFlow isDualPsOpen();

    StateFlow isDualSim();

    StateFlow isSatelliteForbid();

    StateFlow isUnstackedUseTheme17();
}
