package com.android.wifitrackerlib;

import android.annotation.SuppressLint;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import java.util.StringJoiner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MergedCarrierEntry extends WifiEntry {
    public final String mKey;
    public final int mSubscriptionId;

    public MergedCarrierEntry(WifiTrackerInjector wifiTrackerInjector, Handler handler, WifiManager wifiManager, int i) {
        super(wifiTrackerInjector, handler, wifiManager);
        this.mSubscriptionId = i;
        this.mKey = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "MergedCarrierEntry:");
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean canConnect() {
        return getConnectedState() == 0;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final boolean canDisconnect() {
        return getConnectedState() == 2;
    }

    public final synchronized void connect(WifiEntry.ConnectCallback connectCallback, boolean z) {
        try {
            this.mConnectCallback = connectCallback;
            if (this.mInjector.getCachedWifiState() == 3) {
                this.mWifiManager.startRestrictingAutoJoinToSubscriptionId(this.mSubscriptionId);
                if (z) {
                    Toast.makeText(this.mContext, R.string.wifitrackerlib_wifi_wont_autoconnect_for_now, 0).show();
                }
            }
            if (this.mConnectCallback != null) {
                Handler handler = this.mCallbackHandler;
                MergedCarrierEntry$$ExternalSyntheticLambda0 mergedCarrierEntry$$ExternalSyntheticLambda0 = new MergedCarrierEntry$$ExternalSyntheticLambda0();
                mergedCarrierEntry$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(mergedCarrierEntry$$ExternalSyntheticLambda0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final boolean connectionInfoMatches(WifiInfo wifiInfo) {
        return wifiInfo.isCarrierMerged() && this.mSubscriptionId == wifiInfo.getSubscriptionId();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public String getKey() {
        return this.mKey;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    @SuppressLint({"HardwareIds"})
    public synchronized String getMacAddress() {
        WifiInfo wifiInfo = this.mWifiInfo;
        if (wifiInfo != null) {
            String macAddress = wifiInfo.getMacAddress();
            if (!TextUtils.isEmpty(macAddress)) {
                if (!TextUtils.equals(macAddress, "02:00:00:00:00:00")) {
                    return macAddress;
                }
            }
        }
        return null;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized String getSsid() {
        WifiInfo wifiInfo = this.mWifiInfo;
        if (wifiInfo == null) {
            return null;
        }
        return WifiInfo.sanitizeSsid(wifiInfo.getSSID());
    }

    public int getSubscriptionId() {
        return this.mSubscriptionId;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String getSummary(boolean z) {
        StringJoiner stringJoiner = new StringJoiner(this.mContext.getString(R.string.wifitrackerlib_summary_separator));
        if (!z) {
            WifiTrackerInjector wifiTrackerInjector = this.mInjector;
            if (!wifiTrackerInjector.mIsVerboseLoggingDisabledByClient && wifiTrackerInjector.mCachedWifiManagerVerboseLoggingValue) {
                String verboseSummary = Utils.getVerboseSummary(this);
                if (!TextUtils.isEmpty(verboseSummary)) {
                    stringJoiner.add(verboseSummary);
                }
            }
        }
        return stringJoiner.toString();
    }

    public void setEnabled(boolean z) {
        this.mWifiManager.setCarrierNetworkOffloadEnabled(this.mSubscriptionId, true, z);
        if (z) {
            return;
        }
        this.mWifiManager.stopRestrictingAutoJoinToSubscriptionId();
        this.mWifiManager.startScan();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner("][", "[", "]");
        stringJoiner.add("SubId:" + this.mSubscriptionId);
        return super.toString() + stringJoiner;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized void connect(WifiEntry.ConnectCallback connectCallback) {
        connect(connectCallback, true);
    }
}
