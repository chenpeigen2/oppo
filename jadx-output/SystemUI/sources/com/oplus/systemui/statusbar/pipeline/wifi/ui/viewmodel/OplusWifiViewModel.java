package com.oplus.systemui.statusbar.pipeline.wifi.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.pipeline.wifi.interactor.OplusWifiInteractor;
import com.oplus.systemui.statusbar.util.WifiUtils;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusWifiViewModel {
    private final Context context;
    private final CoroutineScope scope;
    private final StateFlow wifiActivityResId;
    private final Flow wifiConnected;
    private final StateFlow wifiLeftResId;
    private final StateFlow wifiLeftText;

    public OplusWifiViewModel(CoroutineScope coroutineScope, Context context, OplusWifiInteractor oplusWifiInteractor) {
        this.scope = coroutineScope;
        this.context = context;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(oplusWifiInteractor.getOplusWifiModel(), oplusWifiInteractor.getTechnicalEnable(), oplusWifiInteractor.isUseWifiStyle17(), new OplusWifiViewModel$wifiLeftResId$1(this, null)));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.wifiLeftResId = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.wifiLeftText = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(oplusWifiInteractor.getOplusWifiModel(), oplusWifiInteractor.getTechnicalEnable(), oplusWifiInteractor.isUseWifiStyle17(), new OplusWifiViewModel$wifiLeftText$1(this, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.wifiActivityResId = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(oplusWifiInteractor.isValidated(), oplusWifiInteractor.getActivity(), oplusWifiInteractor.isUseWifiStyle17(), new OplusWifiViewModel$wifiActivityResId$1(4, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.wifiConnected = oplusWifiInteractor.getWifiConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPassPointIcon() {
        return CustomizeFeatureOption.sIsSupportCustomizePasspointIcon ? WifiUtils.isHomeProviderNetwork(this.context) ? R.drawable.stat_signal_wifi_h_passpoint : R.drawable.stat_signal_wifi_r_passpoint : R.drawable.stat_signal_wifi_passpoint;
    }

    public final StateFlow getWifiActivityResId() {
        return this.wifiActivityResId;
    }

    public final Flow getWifiConnected() {
        return this.wifiConnected;
    }

    public final StateFlow getWifiLeftResId() {
        return this.wifiLeftResId;
    }

    public final StateFlow getWifiLeftText() {
        return this.wifiLeftText;
    }
}
