package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.WifiToggleState;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DisabledWifiRepository implements RealWifiRepository {
    private final StateFlow isWifiDefault;
    private final StateFlow isWifiEnabled;
    private final StateFlow secondaryNetworks;
    private final StateFlow wifiActivity;
    private final StateFlow wifiNetwork;
    private final StateFlow wifiScanResults;
    private final StateFlow wifiToggleState;
    public static final Companion Companion = new Companion();
    private static final WifiNetworkModel.Unavailable NETWORK = WifiNetworkModel.Unavailable.INSTANCE;
    private static final DataActivityModel ACTIVITY = new DataActivityModel(false, false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DisabledWifiRepository() {
        Boolean bool = Boolean.FALSE;
        this.isWifiEnabled = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.isWifiDefault = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.wifiNetwork = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(NETWORK));
        this.secondaryNetworks = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList()));
        this.wifiActivity = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(ACTIVITY));
        this.wifiScanResults = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList()));
        this.wifiToggleState = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(WifiToggleState.Normal));
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void enableWifi() {
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getSecondaryNetworks() {
        return this.secondaryNetworks;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiActivity() {
        return this.wifiActivity;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiNetwork() {
        return this.wifiNetwork;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiScanResults() {
        return this.wifiScanResults;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiToggleState() {
        return this.wifiToggleState;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow isWifiDefault() {
        return this.isWifiDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow isWifiEnabled() {
        return this.isWifiEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void pauseWifi() {
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void scanForWifi() {
    }
}
