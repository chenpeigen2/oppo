package com.oplus.systemui.qs.impl;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.customize.OplusCustomizeConnectivityManager;
import android.util.ArraySet;
import com.android.settingslib.wifi.AccessPoint;
import com.android.settingslib.wifi.WifiTracker;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusAccessPointControllerEx;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusAccessPointControllerExImpl extends OplusAccessPointControllerEx {
    public final Context mContext;
    public boolean mDeviceSupportWiFi7 = false;
    public final WeakHashMap mAccessPointState = new WeakHashMap();
    public final WeakHashMap mAPState = new WeakHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class AccessPointState {
        public boolean mIs24GHz;
        public boolean mIs5GHz;
        public boolean mIs6GHz;
        public int mWifiGeneration;
    }

    public OplusAccessPointControllerExImpl(Context context) {
        this.mContext = context;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final void clear() {
        this.mAccessPointState.clear();
        this.mAPState.clear();
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final boolean connect(AccessPoint accessPoint, WifiManager.ActionListener actionListener, WifiTracker wifiTracker) {
        if (accessPoint.getConfig().networkId >= 0) {
            return false;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "OplusAccessPointControllerExt", "networkId is negative in saved ap");
        }
        if (!accessPoint.isPasspoint()) {
            return true;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "OplusAccessPointControllerExt", "connect passpoint");
        }
        wifiTracker.getManager().connect(accessPoint.getConfig(), actionListener);
        return true;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final List filterUnsavedAPs(List list) {
        if (!OplusCustomizeConnectivityManager.getInstance(this.mContext).isWifiEditDisabled()) {
            return list;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "OplusAccessPointControllerExt", "Enterprise customization isWifiEditDisabled = true, filter unsaved APs");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AccessPoint accessPoint = (AccessPoint) it.next();
            if (accessPoint.isSaved()) {
                arrayList.add(accessPoint);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getIcon(com.android.settingslib.wifi.AccessPoint r6) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.impl.OplusAccessPointControllerExImpl.getIcon(com.android.settingslib.wifi.AccessPoint):int");
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final Intent getWifiConnectIntent(AccessPoint accessPoint, Intent intent) {
        String string = this.mContext.getString(R.string.wifi_editor_connect_action);
        if (string.isEmpty()) {
            return intent;
        }
        Intent intent2 = new Intent(string);
        Bundle bundle = new Bundle();
        if (accessPoint.ssid != null) {
            bundle.putString("key_ssid", accessPoint.getSsidStr());
        }
        bundle.putInt("key_security", accessPoint.security);
        bundle.putInt("key_speed", accessPoint.mSpeed);
        bundle.putInt("key_psktype", accessPoint.pskType);
        bundle.putInt("eap_psktype", accessPoint.mEapType);
        WifiConfiguration wifiConfiguration = accessPoint.mConfig;
        if (wifiConfiguration != null) {
            bundle.putParcelable("key_config", wifiConfiguration);
        }
        bundle.putParcelable("key_wifiinfo", accessPoint.mInfo);
        synchronized (accessPoint.mLock) {
            ArraySet arraySet = accessPoint.mScanResults;
            bundle.putParcelableArray("key_scanresults", (Parcelable[]) arraySet.toArray(new Parcelable[arraySet.size() + accessPoint.mExtraScanResults.size()]));
        }
        bundle.putParcelableArrayList("key_scorednetworkcache", new ArrayList<>(accessPoint.mScoredNetworkCache.values()));
        NetworkInfo networkInfo = accessPoint.mNetworkInfo;
        if (networkInfo != null) {
            bundle.putParcelable("key_networkinfo", networkInfo);
        }
        String str = accessPoint.mPasspointUniqueId;
        if (str != null) {
            bundle.putString("key_passpoint_unique_id", str);
        }
        String str2 = accessPoint.mFqdn;
        if (str2 != null) {
            bundle.putString("key_fqdn", str2);
        }
        String str3 = accessPoint.mProviderFriendlyName;
        if (str3 != null) {
            bundle.putString("key_provider_friendly_name", str3);
        }
        bundle.putLong("key_subscription_expiration_time_in_millis", accessPoint.mSubscriptionExpirationTimeInMillis);
        bundle.putInt("key_passpoint_configuration_version", accessPoint.mPasspointConfigurationVersion);
        bundle.putBoolean("key_is_psk_sae_transition_mode", accessPoint.mIsPskSaeTransitionMode);
        bundle.putBoolean("key_is_owe_transition_mode", accessPoint.mIsOweTransitionMode);
        bundle.putBoolean(this.mContext.getString(R.string.wifi_extra_network_edit), false);
        bundle.putBoolean(this.mContext.getString(R.string.wifi_extra_network_config), false);
        bundle.putBoolean(this.mContext.getString(R.string.wifi_extra_network_reset), false);
        bundle.putBoolean(this.mContext.getString(R.string.wifi_extra_network_setup_wizard), false);
        bundle.putBoolean(this.mContext.getString(R.string.wifi_extra_network_change_data), false);
        intent2.putExtras(bundle);
        intent2.addFlags(268435456);
        return intent2;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final boolean is24GHzWifi(WifiEntry wifiEntry) {
        AccessPointState accessPointState = (AccessPointState) this.mAccessPointState.get(wifiEntry);
        if (accessPointState != null) {
            return accessPointState.mIs24GHz;
        }
        return false;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final boolean is5GHzWifi(WifiEntry wifiEntry) {
        AccessPointState accessPointState = (AccessPointState) this.mAccessPointState.get(wifiEntry);
        if (accessPointState != null) {
            return accessPointState.mIs5GHz;
        }
        return false;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final boolean is6GHzWifi(AccessPoint accessPoint) {
        AccessPointState accessPointState = (AccessPointState) this.mAPState.get(accessPoint);
        if (accessPointState != null) {
            return accessPointState.mIs6GHz;
        }
        return false;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final void isDeviceSupportWiFi7(boolean z) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("isDeviceSupportWiFi7: ", LogUtil.TAG_STATUSBAR, "OplusAccessPointControllerExt", z);
        }
        this.mDeviceSupportWiFi7 = z;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final boolean scanForAccessPoints(Handler handler, WifiPickerTracker wifiPickerTracker, WifiTracker wifiTracker, Function1 function1, OplusAccessPointControllerEx.ScanForAccessPointsCallback scanForAccessPointsCallback) {
        OplusAccessPointControllerExImpl$$ExternalSyntheticLambda0 oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0 = new OplusAccessPointControllerExImpl$$ExternalSyntheticLambda0(0);
        oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$0 = this;
        oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$1 = wifiPickerTracker;
        oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$2 = function1;
        oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$3 = wifiTracker;
        oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$4 = scanForAccessPointsCallback;
        oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$5 = handler;
        VarHandle.storeStoreFence();
        handler.post(oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0);
        return true;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final void updateAccessPointState(AccessPoint accessPoint) {
        boolean z;
        boolean z2;
        int i;
        Set<ScanResult> scanResults = accessPoint.getScanResults();
        AccessPointState accessPointState = new AccessPointState();
        boolean z3 = false;
        if (scanResults == null || scanResults.size() <= 0) {
            z = false;
            z2 = false;
            i = 0;
        } else {
            boolean z4 = false;
            z = false;
            z2 = false;
            i = 0;
            for (ScanResult scanResult : scanResults) {
                if (scanResult != null) {
                    int i2 = scanResult.frequency;
                    if (!z4) {
                        z4 = i2 >= 2412 && i2 <= 2484;
                    }
                    if (!z) {
                        z = i2 >= 5160 && i2 <= 5885;
                    }
                    if (this.mDeviceSupportWiFi7 && !z2) {
                        z2 = i2 == 5935 || (i2 >= 5955 && i2 <= 7115);
                    }
                    int wifiStandard = scanResult.getWifiStandard();
                    if (wifiStandard > i) {
                        i = wifiStandard;
                    }
                }
            }
            z3 = z4;
        }
        accessPointState.mIs24GHz = z3;
        accessPointState.mIs5GHz = z;
        accessPointState.mIs6GHz = z2;
        accessPointState.mWifiGeneration = i;
        this.mAPState.put(accessPoint, accessPointState);
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final boolean is24GHzWifi(AccessPoint accessPoint) {
        AccessPointState accessPointState = (AccessPointState) this.mAPState.get(accessPoint);
        if (accessPointState != null) {
            return accessPointState.mIs24GHz;
        }
        return false;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final boolean is5GHzWifi(AccessPoint accessPoint) {
        AccessPointState accessPointState = (AccessPointState) this.mAPState.get(accessPoint);
        if (accessPointState != null) {
            return accessPointState.mIs5GHz;
        }
        return false;
    }

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx
    public final void updateAccessPointState(WifiEntry wifiEntry) {
        AccessPointState accessPointState = new AccessPointState();
        accessPointState.mWifiGeneration = 0;
        this.mAccessPointState.put(wifiEntry, accessPointState);
    }
}
