package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.State;
import com.android.systemui.log.table.TableLogBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileIconInteractorKairos {
    State getActivity();

    State getAlwaysShowDataRatIcon();

    State getCarrierName();

    State getCarrierNetworkChangeActive();

    State getMobileIsDefault();

    State getNetworkName();

    State getNetworkTypeIconGroup();

    State getShowSliceAttribution();

    State getSignalLevelIcon();

    int getSubscriptionId();

    TableLogBuffer getTableLogBuffer();

    State isAllowedDuringAirplaneMode();

    State isDataConnected();

    State isDataEnabled();

    State isEmergencyOnly();

    State isForceHidden();

    State isInService();

    State isNonTerrestrial();

    State isRoaming();

    State isSingleCarrier();
}
