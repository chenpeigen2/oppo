package com.android.systemui.qs.connectivity;

import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusQSNetworkControllerEx {
    public int getConnectWifiStandard() {
        return 0;
    }

    public boolean getIsWifiToData() {
        return false;
    }

    public boolean[] getSimForbiddenStatus() {
        return new boolean[]{false, false};
    }

    public boolean[] getSimInsertedStatus() {
        return new boolean[]{false, false};
    }

    public boolean getVoWifiState() {
        return false;
    }

    public boolean isFiveG(int i) {
        return false;
    }

    public boolean isRoamingEx(TelephonyManager telephonyManager, SubscriptionInfo subscriptionInfo) {
        return telephonyManager.getCdmaEnhancedRoamingIndicatorDisplayNumber() != 1;
    }

    public boolean isVoWifiState(int i) {
        return false;
    }

    public boolean isWifiDouble() {
        return false;
    }

    public boolean isWifiTechnicalEnable() {
        return false;
    }

    public boolean isWlanBandLabelOff() {
        return false;
    }
}
