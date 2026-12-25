package com.android.systemui.statusbar.pipeline.wifi.domain.interactor;

import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WifiInteractorImpl implements WifiInteractor {
    private final StateFlow activity;
    private final StateFlow areNetworksAvailable;
    private final Flow isDefault;
    private final Flow isEnabled;
    private final Flow isForceHidden;
    private final Flow ssid;
    private final Flow wifiNetwork;
    private final StateFlow wifiToggleState;

    public WifiInteractorImpl(ConnectivityRepository connectivityRepository, WifiRepository wifiRepository, CoroutineScope coroutineScope) {
        StateFlow wifiNetwork = wifiRepository.getWifiNetwork();
        WifiInteractorImpl$special$$inlined$map$1 wifiInteractorImpl$special$$inlined$map$1 = new WifiInteractorImpl$special$$inlined$map$1(0);
        wifiInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = wifiNetwork;
        VarHandle.storeStoreFence();
        this.ssid = wifiInteractorImpl$special$$inlined$map$1;
        this.isEnabled = wifiRepository.isWifiEnabled();
        StateFlow defaultConnections = connectivityRepository.getDefaultConnections();
        WifiInteractorImpl$special$$inlined$map$1 wifiInteractorImpl$special$$inlined$map$12 = new WifiInteractorImpl$special$$inlined$map$1(1);
        wifiInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = defaultConnections;
        VarHandle.storeStoreFence();
        this.isDefault = wifiInteractorImpl$special$$inlined$map$12;
        this.wifiNetwork = wifiRepository.getWifiNetwork();
        this.activity = wifiRepository.getWifiActivity();
        StateFlow forceHiddenSlots = connectivityRepository.getForceHiddenSlots();
        WifiInteractorImpl$special$$inlined$map$1 wifiInteractorImpl$special$$inlined$map$13 = new WifiInteractorImpl$special$$inlined$map$1(2);
        wifiInteractorImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = forceHiddenSlots;
        VarHandle.storeStoreFence();
        this.isForceHidden = wifiInteractorImpl$special$$inlined$map$13;
        this.areNetworksAvailable = FlowKt.stateIn(FlowKt.combine(getWifiNetwork(), wifiRepository.getWifiScanResults(), new WifiInteractorImpl$areNetworksAvailable$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
        this.wifiToggleState = wifiRepository.getWifiToggleState();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor
    public StateFlow getActivity() {
        return this.activity;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor
    public StateFlow getAreNetworksAvailable() {
        return this.areNetworksAvailable;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor
    public Flow getSsid() {
        return this.ssid;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor
    public Flow getWifiNetwork() {
        return this.wifiNetwork;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor
    public StateFlow getWifiToggleState() {
        return this.wifiToggleState;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor
    public Flow isDefault() {
        return this.isDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor
    public Flow isEnabled() {
        return this.isEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor
    public Flow isForceHidden() {
        return this.isForceHidden;
    }
}
