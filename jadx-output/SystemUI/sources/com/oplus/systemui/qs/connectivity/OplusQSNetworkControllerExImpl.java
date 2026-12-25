package com.oplus.systemui.qs.connectivity;

import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.oplus.systemui.statusbar.phone.signal.OplusStatusBarSignalPolicy;
import com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository;
import com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel;
import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor;
import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractor;
import com.oplus.systemui.statusbar.pipeline.wifi.data.OplusWifiRepository;
import com.oplus.systemui.statusbar.pipeline.wifi.shared.OplusWifiModel;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSNetworkControllerExImpl extends OplusQSNetworkControllerEx {
    private final OplusMobileConnectionsRepository mobileConnectionsRepository;
    private final OplusMobileIconsInteractor oplusMobileIconsInteractor;
    private final OplusWifiRepository oplusWifiRepository;
    private final OplusStatusBarSignalPolicy statusBarSignalPolicy;

    public OplusQSNetworkControllerExImpl(OplusMobileConnectionsRepository oplusMobileConnectionsRepository, OplusStatusBarSignalPolicy oplusStatusBarSignalPolicy, OplusWifiRepository oplusWifiRepository, OplusMobileIconsInteractor oplusMobileIconsInteractor) {
        this.mobileConnectionsRepository = oplusMobileConnectionsRepository;
        this.statusBarSignalPolicy = oplusStatusBarSignalPolicy;
        this.oplusWifiRepository = oplusWifiRepository;
        this.oplusMobileIconsInteractor = oplusMobileIconsInteractor;
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public int getConnectWifiStandard() {
        return ((OplusWifiModel) this.oplusWifiRepository.getOplusWifiModel().getValue()).getWifiStandard();
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public boolean getIsWifiToData() {
        return ((Boolean) this.oplusWifiRepository.isWifiToData().getValue()).booleanValue();
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public boolean[] getSimForbiddenStatus() {
        return ((SimStateModel) this.mobileConnectionsRepository.getSimState().getValue()).getSimForbidden();
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public boolean[] getSimInsertedStatus() {
        return ((SimStateModel) this.mobileConnectionsRepository.getSimState().getValue()).getSimInserted();
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public boolean getVoWifiState() {
        return this.statusBarSignalPolicy.getVoWifiState();
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public final boolean isFiveG(int i) {
        StateFlow oplusIsNrType;
        OplusMobileIconInteractor oplusMobileIconInteractor = ((OplusMobileIconInteractor[]) this.oplusMobileIconsInteractor.getMobileIconInteractors().getValue())[i];
        if (oplusMobileIconInteractor == null || (oplusIsNrType = oplusMobileIconInteractor.getOplusIsNrType()) == null) {
            return false;
        }
        return ((Boolean) oplusIsNrType.getValue()).booleanValue();
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public boolean isRoamingEx(TelephonyManager telephonyManager, SubscriptionInfo subscriptionInfo) {
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().isRoamingEx(telephonyManager, subscriptionInfo.getSubscriptionId());
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public final boolean isVoWifiState(int i) {
        return this.statusBarSignalPolicy.isVoWifiState(i);
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public final boolean isWifiDouble() {
        return ((OplusWifiModel) this.oplusWifiRepository.getOplusWifiModel().getValue()).getWifiDouble();
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public final boolean isWifiTechnicalEnable() {
        return ((Boolean) this.oplusWifiRepository.getWifiTechnicalEnable().getValue()).booleanValue();
    }

    @Override // com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx
    public final boolean isWlanBandLabelOff() {
        return ((Boolean) this.oplusWifiRepository.getWlanBandLabelOff().getValue()).booleanValue();
    }
}
