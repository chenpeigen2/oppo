package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileConnectionsRepositoryKairos {
    State getActiveMobileDataRepository();

    State getActiveMobileDataSubscriptionId();

    Events getActiveSubChangedInGroupEvent();

    State getDefaultConnectionIsValidated();

    State getDefaultDataSubId();

    State getDefaultDataSubRatConfig();

    State getDefaultMobileIconGroup();

    State getDefaultMobileIconMapping();

    State getHasCarrierMergedConnection();

    State getMobileCellularSubId();

    Incremental getMobileConnectionsBySubId();

    State getMobileIsDefault();

    State getSubscriptions();

    State isAnySimSecure();

    State isDeviceEmergencyCallCapable();

    State isInEcmMode();
}
