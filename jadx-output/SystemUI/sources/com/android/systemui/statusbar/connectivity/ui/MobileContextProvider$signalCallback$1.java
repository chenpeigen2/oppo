package com.android.systemui.statusbar.connectivity.ui;

import android.telephony.SubscriptionInfo;
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import com.android.systemui.statusbar.connectivity.WifiIndicators;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MobileContextProvider$signalCallback$1 implements SignalCallback {
    public /* synthetic */ MobileContextProvider this$0;

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setCallIndicator(IconState iconState, int i) {
        super.setCallIndicator(iconState, i);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setEthernetIndicators(IconState iconState) {
        super.setEthernetIndicators(iconState);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setHasAnySimReady(boolean z) {
        super.setHasAnySimReady(z);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setIsAirplaneMode(IconState iconState) {
        super.setIsAirplaneMode(iconState);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setMobileDataEnabled(boolean z) {
        super.setMobileDataEnabled(z);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setMobileDataIndicators(MobileDataIndicators mobileDataIndicators) {
        super.setMobileDataIndicators(mobileDataIndicators);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public void setSubs(List<? extends SubscriptionInfo> list) {
        MobileContextProvider mobileContextProvider = this.this$0;
        mobileContextProvider.subscriptions.clear();
        for (SubscriptionInfo subscriptionInfo : list) {
            mobileContextProvider.subscriptions.put(Integer.valueOf(subscriptionInfo.getSubscriptionId()), subscriptionInfo);
        }
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public /* bridge */ /* synthetic */ void setWifiIndicators(WifiIndicators wifiIndicators) {
        super.setWifiIndicators(wifiIndicators);
    }
}
