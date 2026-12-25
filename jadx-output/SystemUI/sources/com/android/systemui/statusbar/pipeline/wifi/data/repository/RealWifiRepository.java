package com.android.systemui.statusbar.pipeline.wifi.data.repository;

import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface RealWifiRepository extends WifiRepository {
    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    /* synthetic */ StateFlow getSecondaryNetworks();

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    /* synthetic */ StateFlow getWifiActivity();

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    /* synthetic */ StateFlow getWifiNetwork();

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    /* synthetic */ StateFlow getWifiScanResults();

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    /* synthetic */ StateFlow getWifiToggleState();

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    /* synthetic */ StateFlow isWifiDefault();

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    /* synthetic */ StateFlow isWifiEnabled();
}
