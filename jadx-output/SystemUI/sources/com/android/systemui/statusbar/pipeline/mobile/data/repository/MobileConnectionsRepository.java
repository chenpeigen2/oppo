package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MobileConnectionsRepository {
    StateFlow getActiveMobileDataRepository();

    StateFlow getActiveMobileDataSubscriptionId();

    Flow getActiveSubChangedInGroupEvent();

    StateFlow getDefaultConnectionIsValidated();

    StateFlow getDefaultDataSubId();

    StateFlow getDefaultDataSubRatConfig();

    Flow getDefaultMobileIconGroup();

    Flow getDefaultMobileIconMapping();

    Flow getHasCarrierMergedConnection();

    boolean getIsAnySimSecure();

    StateFlow getMobileCellularSubId();

    StateFlow getMobileIsDefault();

    MobileConnectionRepository getRepoForSubId(int i);

    StateFlow getSubscriptions();

    Flow isAnySimSecure();

    StateFlow isDeviceEmergencyCallCapable();

    Object isInEcmMode(Continuation continuation);
}
