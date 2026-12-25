package com.android.wifitrackerlib;

import android.annotation.SuppressLint;
import android.content.Context;
import android.icu.text.MessageFormat;
import android.net.wifi.WifiInfo;
import android.net.wifi.sharedconnectivity.app.HotspotNetwork;
import android.net.wifi.sharedconnectivity.app.SharedConnectivityManager;
import android.os.Handler;
import android.text.BidiFormatter;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.R;
import com.android.wifitrackerlib.StandardWifiEntry;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HotspotNetworkEntry extends WifiEntry {
    public boolean mConnectionError;
    public Context mContext;
    public HotspotNetwork mHotspotNetworkData;
    public HotspotNetworkEntryKey mKey;
    public int mLastStatus;
    public SharedConnectivityManager mSharedConnectivityManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HotspotNetworkEntryKey {
        public final long mDeviceId;
        public final boolean mIsVirtualEntry;
        public final StandardWifiEntry.ScanResultKey mScanResultKey;

        public HotspotNetworkEntryKey(HotspotNetwork hotspotNetwork) {
            this.mDeviceId = hotspotNetwork.getDeviceId();
            if (hotspotNetwork.getHotspotSsid() == null || hotspotNetwork.getHotspotSecurityTypes() == null) {
                this.mIsVirtualEntry = true;
                this.mScanResultKey = null;
            } else {
                this.mIsVirtualEntry = false;
                this.mScanResultKey = new StandardWifiEntry.ScanResultKey(hotspotNetwork.getHotspotSsid(), new ArrayList(hotspotNetwork.getHotspotSecurityTypes()));
            }
        }

        public long getDeviceId() {
            return this.mDeviceId;
        }

        public StandardWifiEntry.ScanResultKey getScanResultKey() {
            return this.mScanResultKey;
        }

        public final String toString() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("IS_VIRTUAL_ENTRY_KEY", this.mIsVirtualEntry);
                jSONObject.put("DEVICE_ID_KEY", this.mDeviceId);
                StandardWifiEntry.ScanResultKey scanResultKey = this.mScanResultKey;
                if (scanResultKey != null) {
                    jSONObject.put("SCAN_RESULT_KEY", scanResultKey.toString());
                }
            } catch (JSONException e) {
                Log.wtf("HotspotNetworkEntry", "JSONException while converting HotspotNetworkEntryKey to string: " + e);
            }
            return "HotspotNetworkEntry:" + jSONObject.toString();
        }
    }

    public static String getDeviceTypeId(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN" : "VEHICLE" : "WATCH" : "COMPUTER" : "TABLET" : "PHONE";
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean canConnect() {
        return getConnectedState() == 0;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean canDisconnect() {
        return getConnectedState() != 0;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized void connect(WifiEntry.ConnectCallback connectCallback) {
        this.mConnectCallback = connectCallback;
        SharedConnectivityManager sharedConnectivityManager = this.mSharedConnectivityManager;
        if (sharedConnectivityManager != null) {
            sharedConnectivityManager.connectHotspotNetwork(this.mHotspotNetworkData);
            return;
        }
        if (connectCallback != null) {
            Handler handler = this.mCallbackHandler;
            HotspotNetworkEntry$$ExternalSyntheticLambda0 hotspotNetworkEntry$$ExternalSyntheticLambda0 = new HotspotNetworkEntry$$ExternalSyntheticLambda0(2);
            hotspotNetworkEntry$$ExternalSyntheticLambda0.f$0 = connectCallback;
            VarHandle.storeStoreFence();
            handler.post(hotspotNetworkEntry$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean connectionInfoMatches(WifiInfo wifiInfo) {
        HotspotNetworkEntryKey hotspotNetworkEntryKey = this.mKey;
        if (hotspotNetworkEntryKey.mIsVirtualEntry) {
            return false;
        }
        return Objects.equals(hotspotNetworkEntryKey.getScanResultKey(), new StandardWifiEntry.ScanResultKey(WifiInfo.sanitizeSsid(wifiInfo.getSSID()), Collections.singletonList(Integer.valueOf(wifiInfo.getCurrentSecurityType()))));
    }

    public synchronized String getAlternateSummary() {
        if (this.mHotspotNetworkData == null) {
            return "";
        }
        return this.mContext.getString(R.string.wifitrackerlib_hotspot_network_alternate, BidiFormatter.getInstance().unicodeWrap(this.mHotspotNetworkData.getNetworkName()), BidiFormatter.getInstance().unicodeWrap(this.mHotspotNetworkData.getNetworkProviderInfo().getDeviceName()));
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized String getBandString() {
        WifiInfo wifiInfo = this.mWifiInfo;
        if (wifiInfo == null) {
            return "";
        }
        return Utils.wifiInfoToBandString(this.mContext, wifiInfo);
    }

    public synchronized int getBatteryPercentage() {
        HotspotNetwork hotspotNetwork = this.mHotspotNetworkData;
        if (hotspotNetwork == null) {
            return 0;
        }
        return hotspotNetwork.getNetworkProviderInfo().getBatteryPercentage();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized int getConnectedState() {
        return super.getConnectedState();
    }

    public synchronized int getDeviceType() {
        HotspotNetwork hotspotNetwork = this.mHotspotNetworkData;
        if (hotspotNetwork == null) {
            return 0;
        }
        return hotspotNetwork.getNetworkProviderInfo().getDeviceType();
    }

    public HotspotNetwork getHotspotNetworkData() {
        return this.mHotspotNetworkData;
    }

    public HotspotNetworkEntryKey getHotspotNetworkEntryKey() {
        return this.mKey;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public String getKey() {
        return this.mKey.toString();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public int getLevel() {
        if (getConnectedState() == 0) {
            return 4;
        }
        return super.getLevel();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    @SuppressLint({"HardwareIds"})
    public synchronized String getMacAddress() {
        WifiInfo wifiInfo = this.mWifiInfo;
        if (wifiInfo == null) {
            return null;
        }
        String macAddress = wifiInfo.getMacAddress();
        if (!TextUtils.isEmpty(macAddress) && !TextUtils.equals(macAddress, "02:00:00:00:00:00")) {
            return macAddress;
        }
        if (getPrivacy() != 1) {
            String[] factoryMacAddresses = this.mWifiManager.getFactoryMacAddresses();
            if (factoryMacAddresses.length > 0) {
                return factoryMacAddresses[0];
            }
        }
        return null;
    }

    public synchronized int getNetworkType() {
        HotspotNetwork hotspotNetwork = this.mHotspotNetworkData;
        if (hotspotNetwork == null) {
            return 0;
        }
        return hotspotNetwork.getHostNetworkType();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public int getPrivacy() {
        return 1;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized String getSecurityString() {
        if (this.mHotspotNetworkData == null) {
            return "";
        }
        return Utils.getSecurityString(this.mContext, new ArrayList(this.mHotspotNetworkData.getHotspotSecurityTypes()), true);
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized String getSsid() {
        StandardWifiEntry.ScanResultKey scanResultKey = this.mKey.getScanResultKey();
        if (scanResultKey == null) {
            return null;
        }
        return scanResultKey.getSsid();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized String getStandardString() {
        WifiInfo wifiInfo = this.mWifiInfo;
        if (wifiInfo == null) {
            return "";
        }
        return Utils.getStandardString(wifiInfo.getWifiStandard(), this.mContext);
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized String getSummary(boolean z) {
        if (this.mHotspotNetworkData == null) {
            return "";
        }
        if (this.mCalledConnect) {
            return this.mContext.getString(R.string.wifitrackerlib_hotspot_network_connecting);
        }
        if (!this.mConnectionError) {
            MessageFormat messageFormat = new MessageFormat(this.mContext.getString(R.string.wifitrackerlib_hotspot_network_summary_new));
            HashMap map = new HashMap();
            map.put("DEVICE_TYPE", getDeviceTypeId(this.mHotspotNetworkData.getNetworkProviderInfo().getDeviceType()));
            map.put("NETWORK_NAME", this.mHotspotNetworkData.getNetworkName());
            return messageFormat.format(map);
        }
        switch (this.mLastStatus) {
            case 3:
            case 4:
                return this.mContext.getString(R.string.wifitrackerlib_hotspot_network_summary_error_carrier_incomplete, BidiFormatter.getInstance().unicodeWrap(this.mHotspotNetworkData.getNetworkName()));
            case 5:
                return this.mContext.getString(R.string.wifitrackerlib_hotspot_network_summary_error_carrier_block, BidiFormatter.getInstance().unicodeWrap(this.mHotspotNetworkData.getNetworkName()));
            case 6:
            case 7:
            case 8:
            case 9:
                MessageFormat messageFormat2 = new MessageFormat(this.mContext.getString(R.string.wifitrackerlib_hotspot_network_summary_error_settings));
                HashMap map2 = new HashMap();
                map2.put("DEVICE_TYPE", getDeviceTypeId(this.mHotspotNetworkData.getNetworkProviderInfo().getDeviceType()));
                return messageFormat2.format(map2);
            default:
                return this.mContext.getString(R.string.wifitrackerlib_hotspot_network_summary_error_generic);
        }
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized String getTitle() {
        HotspotNetwork hotspotNetwork = this.mHotspotNetworkData;
        if (hotspotNetwork == null) {
            return "";
        }
        return hotspotNetwork.getNetworkProviderInfo().getDeviceName();
    }

    public synchronized int getUpstreamConnectionStrength() {
        HotspotNetwork hotspotNetwork = this.mHotspotNetworkData;
        if (hotspotNetwork == null) {
            return 0;
        }
        return hotspotNetwork.getNetworkProviderInfo().getConnectionStrength();
    }

    public final void onConnectionStatusChanged(int i) {
        this.mLastStatus = i;
        Handler handler = this.mCallbackHandler;
        switch (i) {
            case 1:
                this.mCalledConnect = true;
                this.mConnectionError = false;
                notifyOnUpdated();
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                HotspotNetworkEntry$$ExternalSyntheticLambda0 hotspotNetworkEntry$$ExternalSyntheticLambda0 = new HotspotNetworkEntry$$ExternalSyntheticLambda0(0);
                hotspotNetworkEntry$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(hotspotNetworkEntry$$ExternalSyntheticLambda0);
                this.mCalledConnect = false;
                this.mConnectionError = true;
                notifyOnUpdated();
                break;
            case 10:
                HotspotNetworkEntry$$ExternalSyntheticLambda0 hotspotNetworkEntry$$ExternalSyntheticLambda02 = new HotspotNetworkEntry$$ExternalSyntheticLambda0(1);
                hotspotNetworkEntry$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(hotspotNetworkEntry$$ExternalSyntheticLambda02);
                this.mCalledConnect = false;
                this.mConnectionError = false;
                notifyOnUpdated();
                break;
        }
    }
}
