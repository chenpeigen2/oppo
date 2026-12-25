package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MobileIconsInteractor {
    StateFlow getActiveDataConnectionHasDataEnabled();

    StateFlow getActiveDataIconInteractor();

    StateFlow getActiveMobileDataSubscriptionId();

    StateFlow getAlwaysShowDataRatIcon();

    StateFlow getAlwaysUseCdmaLevel();

    StateFlow getDefaultDataIconInteractor();

    Flow getDefaultDataSubId();

    StateFlow getDefaultMobileIconGroup();

    StateFlow getDefaultMobileIconMapping();

    Flow getFilteredSubscriptions();

    StateFlow getIcons();

    StateFlow getMobileCellularSubId();

    MobileIconInteractor getMobileConnectionInteractorForSubId(int i);

    StateFlow getMobileIsDefault();

    StateFlow isDefaultConnectionFailed();

    Flow isDeviceInEmergencyCallsOnlyMode();

    Flow isForceHidden();

    StateFlow isSingleCarrier();

    Flow isStackable();

    StateFlow isUserSetUp();
}
