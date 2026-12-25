package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileIconsInteractorKairos {
    State getActiveDataConnectionHasDataEnabled();

    State getActiveDataIconInteractor();

    State getAlwaysShowDataRatIcon();

    State getAlwaysUseCdmaLevel();

    State getDefaultDataIconInteractor();

    State getDefaultMobileIconGroup();

    State getDefaultMobileIconMapping();

    State getFilteredSubscriptions();

    Incremental getIcons();

    State getMobileIsDefault();

    State isDefaultConnectionFailed();

    State isDeviceInEmergencyCallsOnlyMode();

    State isForceHidden();

    State isSingleCarrier();

    State isStackable();

    State isUserSetUp();
}
