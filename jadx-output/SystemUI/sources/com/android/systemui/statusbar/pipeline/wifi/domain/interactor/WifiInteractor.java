package com.android.systemui.statusbar.pipeline.wifi.domain.interactor;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WifiInteractor {
    StateFlow getActivity();

    StateFlow getAreNetworksAvailable();

    Flow getSsid();

    Flow getWifiNetwork();

    StateFlow getWifiToggleState();

    Flow isDefault();

    Flow isEnabled();

    Flow isForceHidden();
}
