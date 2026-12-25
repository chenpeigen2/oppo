package com.android.systemui.statusbar.pipeline.wifi.data.repository;

import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface WifiRepository {
    public static final String COL_NAME_IS_DEFAULT = "isDefault";
    public static final String COL_NAME_IS_ENABLED = "isEnabled";
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String COL_NAME_IS_DEFAULT = "isDefault";
        public static final String COL_NAME_IS_ENABLED = "isEnabled";
    }

    void enableWifi();

    StateFlow getSecondaryNetworks();

    StateFlow getWifiActivity();

    StateFlow getWifiNetwork();

    StateFlow getWifiScanResults();

    StateFlow getWifiToggleState();

    default boolean isWifiConnectedWithValidSsid() {
        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) getWifiNetwork().getValue();
        return (wifiNetworkModel instanceof WifiNetworkModel.Active) && ((WifiNetworkModel.Active) wifiNetworkModel).hasValidSsid();
    }

    StateFlow isWifiDefault();

    StateFlow isWifiEnabled();

    void pauseWifi();

    void scanForWifi();
}
