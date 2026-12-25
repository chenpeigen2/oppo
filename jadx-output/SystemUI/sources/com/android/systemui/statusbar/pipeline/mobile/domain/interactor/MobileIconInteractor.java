package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.log.table.TableLogBuffer;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileIconInteractor {
    Flow getActivity();

    Flow getAlwaysShowDataRatIcon();

    Flow getCarrierName();

    Flow getCarrierNetworkChangeActive();

    StateFlow getDisplayInfoNetworkType();

    Flow getMobileCellularSubId();

    Flow getMobileIsDefault();

    Flow getNetworkName();

    Flow getNetworkTypeIconGroup();

    Flow getShowSliceAttribution();

    StateFlow getSignalLevelIcon();

    int getSubscriptionId();

    TableLogBuffer getTableLogBuffer();

    Flow isAllowedDuringAirplaneMode();

    Flow isDataConnected();

    Flow isDataEnabled();

    Flow isEmergencyOnly();

    Flow isForceHidden();

    Flow isInService();

    Flow isNonTerrestrial();

    Flow isRoaming();

    Flow isSingleCarrier();

    StateFlow isSoftSimCard();
}
