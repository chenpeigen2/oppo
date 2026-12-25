package com.android.settingslib.wifi;

import android.app.AppGlobals;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.NetworkInfo;
import android.net.NetworkKey;
import android.net.ScoredNetwork;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkScoreCache;
import android.net.wifi.hotspot2.OsuProvider;
import android.net.wifi.hotspot2.PasspointConfiguration;
import android.net.wifi.hotspot2.ProvisioningCallback;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.CollectionUtils;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AccessPoint implements Comparable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public String bssid;
    public WifiConfiguration mConfig;
    public Context mContext;
    public int mEapType;
    public ArraySet mExtraScanResults;
    public String mFqdn;
    public WifiInfo mInfo;
    public boolean mIsOweTransitionMode;
    public boolean mIsPskSaeTransitionMode;
    public boolean mIsScoredNetworkMetered;
    public String mKey;
    public Object mLock;
    public NetworkInfo mNetworkInfo;
    public OsuProvider mOsuProvider;
    public int mPasspointConfigurationVersion;
    public String mPasspointUniqueId;
    public String mProviderFriendlyName;
    public int mRssi;
    public ArraySet mScanResults;
    public Map mScoredNetworkCache;
    public int mSpeed;
    public long mSubscriptionExpirationTimeInMillis;
    public Object mTag;
    public WifiManager mWifiManager;
    public int networkId;
    public int pskType;
    public int security;
    public String ssid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AccessPointListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    class AccessPointProvisioningCallback extends ProvisioningCallback {
        public final void onProvisioningComplete() {
            throw null;
        }

        public final void onProvisioningFailure(int i) {
            throw null;
        }

        public final void onProvisioningStatus(int i) {
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    throw null;
                case 8:
                case 9:
                case 10:
                case 11:
                    throw null;
                default:
                    throw null;
            }
        }
    }

    static {
        new AtomicInteger(0);
    }

    public AccessPoint(Context context, PasspointConfiguration passpointConfiguration) {
        this.mLock = new Object();
        this.mScanResults = new ArraySet();
        this.mExtraScanResults = new ArraySet();
        this.mScoredNetworkCache = new HashMap();
        this.networkId = -1;
        this.pskType = 0;
        this.mEapType = 0;
        this.mRssi = Integer.MIN_VALUE;
        this.mSpeed = 0;
        this.mIsScoredNetworkMetered = false;
        this.mPasspointConfigurationVersion = 0;
        this.mIsPskSaeTransitionMode = false;
        this.mIsOweTransitionMode = false;
        this.mContext = context;
        this.mPasspointUniqueId = passpointConfiguration.getUniqueId();
        this.mFqdn = passpointConfiguration.getHomeSp().getFqdn();
        this.mProviderFriendlyName = passpointConfiguration.getHomeSp().getFriendlyName();
        this.mSubscriptionExpirationTimeInMillis = passpointConfiguration.getSubscriptionExpirationTimeMillis();
        if (passpointConfiguration.isOsuProvisioned()) {
            this.mPasspointConfigurationVersion = 2;
        } else {
            this.mPasspointConfigurationVersion = 1;
        }
        updateKey();
    }

    public static String getKey(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder("AP:");
        if (TextUtils.isEmpty(str)) {
            sb.append(str2);
        } else {
            sb.append(str);
        }
        sb.append(',');
        sb.append(i);
        return sb.toString();
    }

    public static int getSecurity(Context context, ScanResult scanResult) {
        boolean zContains = scanResult.capabilities.contains("WEP");
        boolean zContains2 = scanResult.capabilities.contains("SAE");
        boolean zContains3 = scanResult.capabilities.contains("PSK");
        boolean zContains4 = scanResult.capabilities.contains("EAP_SUITE_B_192");
        boolean zContains5 = scanResult.capabilities.contains("EAP");
        boolean zContains6 = scanResult.capabilities.contains("OWE");
        boolean zContains7 = scanResult.capabilities.contains("OWE_TRANSITION");
        boolean zContains8 = scanResult.capabilities.contains("WAPI-PSK");
        boolean zContains9 = scanResult.capabilities.contains("WAPI-CERT");
        if (zContains2 && zContains3) {
            return ((WifiManager) context.getSystemService("wifi")).isWpa3SaeSupported() ? 5 : 2;
        }
        if (zContains7) {
            return ((WifiManager) context.getSystemService("wifi")).isEnhancedOpenSupported() ? 4 : 0;
        }
        if (zContains) {
            return 1;
        }
        if (zContains2) {
            return 5;
        }
        if (zContains3) {
            return 2;
        }
        if (zContains4) {
            return 6;
        }
        if (zContains5) {
            return 3;
        }
        if (zContains6) {
            return 4;
        }
        if (zContains8) {
            return 8;
        }
        return zContains9 ? 9 : 0;
    }

    public static String getSpeedLabel(int i, Context context) {
        if (i == 5) {
            return context.getString(R.string.speed_label_slow);
        }
        if (i == 10) {
            return context.getString(R.string.speed_label_okay);
        }
        if (i == 20) {
            return context.getString(R.string.speed_label_fast);
        }
        if (i != 30) {
            return null;
        }
        return context.getString(R.string.speed_label_very_fast);
    }

    private WifiManager getWifiManager() {
        if (this.mWifiManager == null) {
            this.mWifiManager = (WifiManager) this.mContext.getSystemService("wifi");
        }
        return this.mWifiManager;
    }

    public static String removeDoubleQuotes(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int length = str.length();
        if (length <= 1 || str.charAt(0) != '\"') {
            return str;
        }
        int i = length - 1;
        return str.charAt(i) == '\"' ? str.substring(1, i) : str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(AccessPoint accessPoint) {
        if (isActive() && !accessPoint.isActive()) {
            return -1;
        }
        if (!isActive() && accessPoint.isActive()) {
            return 1;
        }
        if (isReachable() && !accessPoint.isReachable()) {
            return -1;
        }
        if (!isReachable() && accessPoint.isReachable()) {
            return 1;
        }
        if (isSaved() && !accessPoint.isSaved()) {
            return -1;
        }
        if (!isSaved() && accessPoint.isSaved()) {
            return 1;
        }
        if (getSpeed() != accessPoint.getSpeed()) {
            return accessPoint.getSpeed() - getSpeed();
        }
        WifiManager wifiManager = getWifiManager();
        int iCalculateSignalLevel = wifiManager.calculateSignalLevel(accessPoint.mRssi) - wifiManager.calculateSignalLevel(this.mRssi);
        if (iCalculateSignalLevel != 0) {
            return iCalculateSignalLevel;
        }
        int iCompareToIgnoreCase = getTitle().compareToIgnoreCase(accessPoint.getTitle());
        return iCompareToIgnoreCase != 0 ? iCompareToIgnoreCase : getSsidStr().compareTo(accessPoint.getSsidStr());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AccessPoint) && compareTo((AccessPoint) obj) == 0;
    }

    public String getBssid() {
        return this.bssid;
    }

    public WifiConfiguration getConfig() {
        return this.mConfig;
    }

    @Deprecated
    public String getConfigName() {
        WifiConfiguration wifiConfiguration = this.mConfig;
        return (wifiConfiguration == null || !wifiConfiguration.isPasspoint()) ? this.mPasspointUniqueId != null ? this.mProviderFriendlyName : this.ssid : this.mConfig.providerFriendlyName;
    }

    public NetworkInfo.DetailedState getDetailedState() {
        NetworkInfo networkInfo = this.mNetworkInfo;
        if (networkInfo != null) {
            return networkInfo.getDetailedState();
        }
        Log.w("SettingsLib.AccessPoint", "NetworkInfo is null, cannot return detailed state");
        return null;
    }

    public WifiInfo getInfo() {
        return this.mInfo;
    }

    public int getLevel() {
        return getWifiManager().calculateSignalLevel(this.mRssi);
    }

    public NetworkInfo getNetworkInfo() {
        return this.mNetworkInfo;
    }

    public String getPasspointFqdn() {
        return this.mFqdn;
    }

    public int getRssi() {
        return this.mRssi;
    }

    public String getSavedNetworkSummary() {
        ApplicationInfo applicationInfo;
        WifiConfiguration wifiConfiguration = this.mConfig;
        if (wifiConfiguration != null) {
            PackageManager packageManager = this.mContext.getPackageManager();
            String nameForUid = packageManager.getNameForUid(1000);
            int userId = UserHandle.getUserId(wifiConfiguration.creatorUid);
            String str = wifiConfiguration.creatorName;
            if (str == null || !str.equals(nameForUid)) {
                try {
                    applicationInfo = AppGlobals.getPackageManager().getApplicationInfo(wifiConfiguration.creatorName, 0L, userId);
                } catch (RemoteException unused) {
                    applicationInfo = null;
                }
            } else {
                applicationInfo = this.mContext.getApplicationInfo();
            }
            if (applicationInfo != null && !applicationInfo.packageName.equals(this.mContext.getString(R.string.settings_package)) && !applicationInfo.packageName.equals(this.mContext.getString(R.string.certinstaller_package))) {
                return this.mContext.getString(R.string.saved_network, applicationInfo.loadLabel(packageManager));
            }
        }
        return (this.mPasspointConfigurationVersion != 1 || this.mSubscriptionExpirationTimeInMillis <= 0 || System.currentTimeMillis() < this.mSubscriptionExpirationTimeInMillis) ? "" : this.mContext.getString(R.string.wifi_passpoint_expired);
    }

    public Set<ScanResult> getScanResults() {
        ArraySet arraySet = new ArraySet();
        synchronized (this.mLock) {
            arraySet.addAll((Collection) this.mScanResults);
            arraySet.addAll((Collection) this.mExtraScanResults);
        }
        return arraySet;
    }

    public Map<String, TimestampedScoredNetwork> getScoredNetworkCache() {
        return this.mScoredNetworkCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getSettingsSummary() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.wifi.AccessPoint.getSettingsSummary():java.lang.String");
    }

    public int getSpeed() {
        return this.mSpeed;
    }

    public CharSequence getSsid() {
        return this.ssid;
    }

    public String getSsidStr() {
        return this.ssid;
    }

    public String getSummary() {
        return getSettingsSummary();
    }

    public Object getTag() {
        return this.mTag;
    }

    public String getTitle() {
        if (isPasspoint() && !TextUtils.isEmpty(this.mConfig.providerFriendlyName)) {
            return this.mConfig.providerFriendlyName;
        }
        if (this.mPasspointUniqueId != null && this.mConfig == null && !TextUtils.isEmpty(this.mProviderFriendlyName)) {
            return this.mProviderFriendlyName;
        }
        OsuProvider osuProvider = this.mOsuProvider;
        return (osuProvider == null || TextUtils.isEmpty(osuProvider.getFriendlyName())) ? !TextUtils.isEmpty(getSsidStr()) ? getSsidStr() : "" : this.mOsuProvider.getFriendlyName();
    }

    public final int hashCode() {
        WifiInfo wifiInfo = this.mInfo;
        return (this.ssid.hashCode() * 29) + (this.networkId * 23) + (this.mRssi * 19) + (wifiInfo != null ? wifiInfo.hashCode() * 13 : 0);
    }

    public final boolean isActive() {
        NetworkInfo networkInfo = this.mNetworkInfo;
        if (networkInfo != null) {
            return (this.networkId == -1 && networkInfo.getState() == NetworkInfo.State.DISCONNECTED) ? false : true;
        }
        return false;
    }

    public final boolean isOpenNetwork() {
        int i = this.security;
        return i == 0 || i == 4;
    }

    public final boolean isPasspoint() {
        WifiConfiguration wifiConfiguration = this.mConfig;
        return wifiConfiguration != null && wifiConfiguration.isPasspoint();
    }

    public final boolean isReachable() {
        return this.mRssi != Integer.MIN_VALUE;
    }

    public final boolean isSaved() {
        return this.mConfig != null;
    }

    @VisibleForTesting
    public void loadConfig(WifiConfiguration wifiConfiguration) {
        String str = wifiConfiguration.SSID;
        this.ssid = str == null ? "" : removeDoubleQuotes(str);
        this.bssid = wifiConfiguration.BSSID;
        this.security = getSecurity(wifiConfiguration);
        this.networkId = wifiConfiguration.networkId;
        this.mConfig = wifiConfiguration;
    }

    @VisibleForTesting
    public boolean matches(ScanResult scanResult) {
        int i;
        int security;
        String str;
        if (scanResult != null) {
            if (isPasspoint() || this.mOsuProvider != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Should not matches a Passpoint by ScanResult");
                return false;
            }
            if (TextUtils.equals(this.ssid, scanResult.SSID) || ((str = scanResult.BSSID) != null && TextUtils.equals(this.bssid, str))) {
                if (this.mIsPskSaeTransitionMode) {
                    if ((!scanResult.capabilities.contains("SAE") || !getWifiManager().isWpa3SaeSupported()) && !scanResult.capabilities.contains("PSK")) {
                    }
                    return true;
                }
                int i2 = this.security;
                if ((i2 == 5 || i2 == 2) && scanResult.capabilities.contains("PSK") && scanResult.capabilities.contains("SAE")) {
                    return true;
                }
                if (!this.mIsOweTransitionMode ? !(((i = this.security) == 4 || i == 0) && scanResult.capabilities.contains("OWE_TRANSITION")) : !(((security = getSecurity(this.mContext, scanResult)) == 4 && getWifiManager().isEnhancedOpenSupported()) || security == 0)) {
                    if (this.security == getSecurity(this.mContext, scanResult)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void setListener(AccessPointListener accessPointListener) {
    }

    @VisibleForTesting
    public void setRssi(int i) {
        this.mRssi = i;
    }

    public void setScanResults(Collection<ScanResult> collection) {
        if (CollectionUtils.isEmpty(collection)) {
            Log.d("SettingsLib.AccessPoint", "Cannot set scan results to empty list");
            return;
        }
        if (this.mKey != null && !isPasspoint() && this.mOsuProvider == null) {
            for (ScanResult scanResult : collection) {
                if (!matches(scanResult)) {
                    Context context = this.mContext;
                    String key = getKey(getSecurity(context, scanResult), scanResult.SSID, scanResult.BSSID);
                    String str = this.mKey;
                    StringBuilder sb = new StringBuilder("ScanResult ");
                    sb.append(scanResult);
                    sb.append("\nkey of ");
                    sb.append(key);
                    sb.append(" did not match current AP key ");
                    ExifInterface$$ExternalSyntheticOutline1.m(sb, str, "SettingsLib.AccessPoint");
                    return;
                }
            }
        }
        int level = getLevel();
        synchronized (this.mLock) {
            this.mScanResults.clear();
            this.mScanResults.addAll(collection);
        }
        updateBestRssiInfo();
        int level2 = getLevel();
        if (level2 > 0 && level2 != level) {
            updateSpeed();
            AccessPoint$$ExternalSyntheticLambda0 accessPoint$$ExternalSyntheticLambda0 = new AccessPoint$$ExternalSyntheticLambda0();
            accessPoint$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ThreadUtils.postOnMainThread(accessPoint$$ExternalSyntheticLambda0);
        }
        AccessPoint$$ExternalSyntheticLambda0 accessPoint$$ExternalSyntheticLambda02 = new AccessPoint$$ExternalSyntheticLambda0();
        accessPoint$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnMainThread(accessPoint$$ExternalSyntheticLambda02);
    }

    public final void setScanResultsPasspoint(Collection collection, Collection collection2) {
        synchronized (this.mLock) {
            try {
                this.mExtraScanResults.clear();
                if (!CollectionUtils.isEmpty(collection)) {
                    if (!CollectionUtils.isEmpty(collection2)) {
                        this.mExtraScanResults.addAll(collection2);
                    }
                    setScanResults(collection);
                } else if (!CollectionUtils.isEmpty(collection2)) {
                    setScanResults(collection2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setTag(Object obj) {
        this.mTag = obj;
    }

    public final String toString() {
        NetworkInfo networkInfo;
        StringBuilder sb = new StringBuilder("AccessPoint(");
        sb.append(this.ssid);
        if (this.bssid != null) {
            sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            sb.append(this.bssid);
        }
        if (isSaved()) {
            sb.append(",saved");
        }
        if (isActive()) {
            sb.append(",active");
        }
        WifiInfo wifiInfo = this.mInfo;
        if (wifiInfo != null && wifiInfo.isEphemeral() && (networkInfo = this.mNetworkInfo) != null && networkInfo.getState() != NetworkInfo.State.DISCONNECTED) {
            sb.append(",ephemeral");
        }
        if (getLevel() != -1 && getDetailedState() == null) {
            sb.append(",connectable");
        }
        int i = this.security;
        boolean z = true;
        if (i != 0 && i != 4) {
            sb.append(',');
            int i2 = this.security;
            int i3 = this.pskType;
            sb.append(i2 == 1 ? "WEP" : i2 == 2 ? i3 == 1 ? "WPA" : i3 == 2 ? "WPA2" : i3 == 3 ? "WPA_WPA2" : "PSK" : i2 == 3 ? "EAP" : i2 == 5 ? "SAE" : i2 == 6 ? "SUITE_B" : i2 == 4 ? "OWE" : "NONE");
        }
        sb.append(",level=");
        sb.append(getLevel());
        if (this.mSpeed != 0) {
            sb.append(",speed=");
            sb.append(this.mSpeed);
        }
        sb.append(",metered=");
        if (!this.mIsScoredNetworkMetered && !WifiConfiguration.isMetered(this.mConfig, this.mInfo)) {
            z = false;
        }
        sb.append(z);
        if (WifiTracker.sVerboseLogging) {
            sb.append(",rssi=");
            sb.append(this.mRssi);
            synchronized (this.mLock) {
                sb.append(",scan cache size=");
                sb.append(this.mScanResults.size() + this.mExtraScanResults.size());
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean update(android.net.wifi.WifiConfiguration r5, android.net.wifi.WifiInfo r6, android.net.NetworkInfo r7) {
        /*
            r4 = this;
            r4.getLevel()
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Ld9
            boolean r2 = r6.isOsuAp()
            if (r2 != 0) goto L93
            boolean r2 = r6.isPasspointAp()
            if (r2 != 0) goto L6a
            boolean r2 = r4.isPasspoint()
            if (r2 == 0) goto L1a
            goto L6a
        L1a:
            int r2 = r4.networkId
            r3 = -1
            if (r2 == r3) goto L2b
            int r3 = r6.getNetworkId()
            if (r2 != r3) goto L28
        L25:
            r2 = r0
            goto L97
        L28:
            r2 = r1
            goto L97
        L2b:
            if (r5 == 0) goto L5b
            boolean r2 = r5.isPasspoint()
            if (r2 != 0) goto L56
            java.lang.String r2 = r4.ssid
            java.lang.String r3 = r6.getSSID()
            java.lang.String r3 = removeDoubleQuotes(r3)
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L44
            goto L56
        L44:
            java.lang.String r2 = r6.getBSSID()
            if (r2 == 0) goto L28
            java.lang.String r2 = r4.bssid
            java.lang.String r3 = r6.getBSSID()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L28
        L56:
            boolean r2 = r4.matches(r5)
            goto L97
        L5b:
            java.lang.String r2 = r6.getSSID()
            java.lang.String r2 = removeDoubleQuotes(r2)
            java.lang.String r3 = r4.ssid
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            goto L97
        L6a:
            boolean r2 = r6.isPasspointAp()
            if (r2 == 0) goto L28
            boolean r2 = r4.isPasspoint()
            if (r2 == 0) goto L28
            java.lang.String r2 = r6.getPasspointFqdn()
            android.net.wifi.WifiConfiguration r3 = r4.mConfig
            java.lang.String r3 = r3.FQDN
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L28
            java.lang.String r2 = r6.getPasspointProviderFriendlyName()
            android.net.wifi.WifiConfiguration r3 = r4.mConfig
            java.lang.String r3 = r3.providerFriendlyName
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L28
            goto L25
        L93:
            r6.isOsuAp()
            goto L28
        L97:
            if (r2 == 0) goto Ld9
            android.net.wifi.WifiInfo r2 = r4.mInfo
            if (r2 != 0) goto L9e
            r1 = r0
        L9e:
            boolean r2 = r4.isPasspoint()
            if (r2 != 0) goto Lab
            android.net.wifi.WifiConfiguration r2 = r4.mConfig
            if (r2 == r5) goto Lab
            r4.update(r5)
        Lab:
            int r5 = r4.mRssi
            int r2 = r6.getRssi()
            if (r5 == r2) goto Lc2
            int r5 = r6.getRssi()
            r2 = -127(0xffffffffffffff81, float:NaN)
            if (r5 == r2) goto Lc2
            int r5 = r6.getRssi()
            r4.mRssi = r5
            goto Ld4
        Lc2:
            android.net.NetworkInfo r5 = r4.mNetworkInfo
            if (r5 == 0) goto Ld3
            if (r7 == 0) goto Ld3
            android.net.NetworkInfo$DetailedState r5 = r5.getDetailedState()
            android.net.NetworkInfo$DetailedState r2 = r7.getDetailedState()
            if (r5 == r2) goto Ld3
            goto Ld4
        Ld3:
            r0 = r1
        Ld4:
            r4.mInfo = r6
            r4.mNetworkInfo = r7
            return r0
        Ld9:
            android.net.wifi.WifiInfo r5 = r4.mInfo
            if (r5 == 0) goto Le3
            r5 = 0
            r4.mInfo = r5
            r4.mNetworkInfo = r5
            return r0
        Le3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.wifi.AccessPoint.update(android.net.wifi.WifiConfiguration, android.net.wifi.WifiInfo, android.net.NetworkInfo):boolean");
    }

    public final void updateBestRssiInfo() {
        ScanResult scanResult;
        int i;
        int i2;
        int i3;
        if (isActive()) {
            return;
        }
        synchronized (this.mLock) {
            try {
                Iterator it = this.mScanResults.iterator();
                scanResult = null;
                i = Integer.MIN_VALUE;
                while (it.hasNext()) {
                    ScanResult scanResult2 = (ScanResult) it.next();
                    int i4 = scanResult2.level;
                    if (i4 > i) {
                        scanResult = scanResult2;
                        i = i4;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i == Integer.MIN_VALUE || (i3 = this.mRssi) == Integer.MIN_VALUE) {
            this.mRssi = i;
        } else {
            this.mRssi = (i3 + i) / 2;
        }
        if (scanResult != null) {
            this.ssid = scanResult.SSID;
            this.bssid = scanResult.BSSID;
            int security = getSecurity(this.mContext, scanResult);
            this.security = security;
            boolean z = false;
            if (security == 2 || security == 5) {
                boolean zContains = scanResult.capabilities.contains("WPA-PSK");
                boolean zContains2 = scanResult.capabilities.contains("RSN-PSK");
                boolean zContains3 = scanResult.capabilities.contains("RSN-SAE");
                if (zContains2 && zContains) {
                    i2 = 3;
                } else if (zContains2) {
                    i2 = 2;
                } else if (zContains) {
                    i2 = 1;
                } else {
                    if (!zContains3) {
                        ConstraintSet$$ExternalSyntheticOutline0.m(new StringBuilder("Received abnormal flag string: "), scanResult.capabilities, "SettingsLib.AccessPoint");
                    }
                    i2 = 0;
                }
                this.pskType = i2;
            }
            if (this.security == 3) {
                this.mEapType = scanResult.capabilities.contains("RSN-EAP") ? 2 : scanResult.capabilities.contains("WPA-EAP") ? 1 : 0;
            }
            if (scanResult.capabilities.contains("PSK") && scanResult.capabilities.contains("SAE")) {
                z = true;
            }
            this.mIsPskSaeTransitionMode = z;
            this.mIsOweTransitionMode = scanResult.capabilities.contains("OWE_TRANSITION");
        }
        if (isPasspoint()) {
            this.mConfig.SSID = Bundler$$ExternalSyntheticOutline0.m("\"", this.ssid, "\"");
        }
    }

    public final void updateKey() {
        String key;
        if (isPasspoint()) {
            WifiConfiguration wifiConfiguration = this.mConfig;
            if (wifiConfiguration.isPasspoint()) {
                key = FileProvider$$ExternalSyntheticOutline0.m("PASSPOINT:", wifiConfiguration.getKey());
            } else {
                key = getKey(getSecurity(wifiConfiguration), removeDoubleQuotes(wifiConfiguration.SSID), wifiConfiguration.BSSID);
            }
            this.mKey = key;
            return;
        }
        String str = this.mPasspointUniqueId;
        if (str != null && this.mConfig == null) {
            this.mKey = FileProvider$$ExternalSyntheticOutline0.m("PASSPOINT:", str);
            return;
        }
        OsuProvider osuProvider = this.mOsuProvider;
        if (osuProvider == null) {
            this.mKey = getKey(getSecurity(), getSsidStr(), getBssid());
        } else {
            this.mKey = "OSU:" + osuProvider.getFriendlyName() + ',' + osuProvider.getServerUri();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateSpeed() {
        /*
            r8 = this;
            int r0 = r8.mSpeed
            java.util.Map r1 = r8.mScoredNetworkCache
            boolean r1 = r1.isEmpty()
            java.lang.String r2 = "SettingsLib.AccessPoint"
            r3 = 0
            if (r1 == 0) goto L10
        Ld:
            r1 = r3
            goto L88
        L10:
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r2, r1)
            if (r1 == 0) goto L2a
            java.lang.String r1 = r8.getSsidStr()
            java.util.Map r4 = r8.mScoredNetworkCache
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r4}
            java.lang.String r4 = "Generating fallbackspeed for %s using cache: %s"
            java.lang.String r1 = java.lang.String.format(r4, r1)
            android.util.Log.d(r2, r1)
        L2a:
            java.util.Map r1 = r8.mScoredNetworkCache
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
            r4 = r3
            r5 = r4
        L36:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L52
            java.lang.Object r6 = r1.next()
            com.android.settingslib.wifi.TimestampedScoredNetwork r6 = (com.android.settingslib.wifi.TimestampedScoredNetwork) r6
            android.net.ScoredNetwork r6 = r6.getScore()
            int r7 = r8.mRssi
            int r6 = r6.calculateBadge(r7)
            if (r6 == 0) goto L36
            int r4 = r4 + 1
            int r5 = r5 + r6
            goto L36
        L52:
            if (r4 != 0) goto L56
            r5 = r3
            goto L57
        L56:
            int r5 = r5 / r4
        L57:
            boolean r1 = com.android.settingslib.wifi.WifiTracker.sVerboseLogging
            if (r1 == 0) goto L70
            java.lang.String r1 = r8.getSsidStr()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r4}
            java.lang.String r4 = "%s generated fallback speed is: %d"
            java.lang.String r1 = java.lang.String.format(r4, r1)
            android.util.Log.i(r2, r1)
        L70:
            r1 = 5
            if (r5 >= r1) goto L74
            goto Ld
        L74:
            r4 = 7
            if (r5 >= r4) goto L78
            goto L88
        L78:
            r1 = 15
            if (r5 >= r1) goto L7f
            r1 = 10
            goto L88
        L7f:
            r1 = 25
            if (r5 >= r1) goto L86
            r1 = 20
            goto L88
        L86:
            r1 = 30
        L88:
            r8.mSpeed = r1
            if (r0 == r1) goto L8d
            r3 = 1
        L8d:
            boolean r0 = com.android.settingslib.wifi.WifiTracker.sVerboseLogging
            if (r0 == 0) goto La6
            if (r3 == 0) goto La6
            java.lang.String r8 = r8.ssid
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r0}
            java.lang.String r0 = "%s: Set speed to %d"
            java.lang.String r8 = java.lang.String.format(r0, r8)
            android.util.Log.i(r2, r8)
        La6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.wifi.AccessPoint.updateSpeed():boolean");
    }

    public String getKey() {
        return this.mKey;
    }

    public String getSpeedLabel() {
        return getSpeedLabel(this.mSpeed, this.mContext);
    }

    public AccessPoint(Context context, WifiConfiguration wifiConfiguration) {
        this.mLock = new Object();
        this.mScanResults = new ArraySet();
        this.mExtraScanResults = new ArraySet();
        this.mScoredNetworkCache = new HashMap();
        this.networkId = -1;
        this.pskType = 0;
        this.mEapType = 0;
        this.mRssi = Integer.MIN_VALUE;
        this.mSpeed = 0;
        this.mIsScoredNetworkMetered = false;
        this.mPasspointConfigurationVersion = 0;
        this.mIsPskSaeTransitionMode = false;
        this.mIsOweTransitionMode = false;
        this.mContext = context;
        loadConfig(wifiConfiguration);
        updateKey();
    }

    public int getSecurity() {
        return this.security;
    }

    public static int getSecurity(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration.allowedKeyManagement.get(8)) {
            return 5;
        }
        if (wifiConfiguration.allowedKeyManagement.get(1)) {
            return 2;
        }
        if (wifiConfiguration.allowedKeyManagement.get(10)) {
            return 6;
        }
        if (wifiConfiguration.allowedKeyManagement.get(2) || wifiConfiguration.allowedKeyManagement.get(3)) {
            return 3;
        }
        if (wifiConfiguration.allowedKeyManagement.get(9)) {
            return 4;
        }
        if (wifiConfiguration.allowedKeyManagement.get(13)) {
            return 8;
        }
        if (wifiConfiguration.allowedKeyManagement.get(14)) {
            return 9;
        }
        int i = wifiConfiguration.wepTxKeyIndex;
        if (i < 0) {
            return 0;
        }
        String[] strArr = wifiConfiguration.wepKeys;
        return (i >= strArr.length || strArr[i] == null) ? 0 : 1;
    }

    public final boolean matches(WifiConfiguration wifiConfiguration) {
        WifiConfiguration wifiConfiguration2;
        if (wifiConfiguration.isPasspoint()) {
            return isPasspoint() && wifiConfiguration.getKey().equals(this.mConfig.getKey());
        }
        if (this.ssid.equals(removeDoubleQuotes(wifiConfiguration.SSID)) && ((wifiConfiguration2 = this.mConfig) == null || wifiConfiguration2.shared == wifiConfiguration.shared)) {
            int security = getSecurity(wifiConfiguration);
            if (this.mIsPskSaeTransitionMode && ((security == 5 && getWifiManager().isWpa3SaeSupported()) || security == 2)) {
                return true;
            }
            if ((this.mIsOweTransitionMode && ((security == 4 && getWifiManager().isEnhancedOpenSupported()) || security == 0)) || this.security == getSecurity(wifiConfiguration)) {
                return true;
            }
        }
        return false;
    }

    public final boolean update(WifiNetworkScoreCache wifiNetworkScoreCache, boolean z, long j) {
        boolean zUpdateSpeed;
        WifiInfo wifiInfo;
        if (z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (this.mLock) {
                try {
                    Iterator it = this.mScanResults.iterator();
                    while (it.hasNext()) {
                        ScanResult scanResult = (ScanResult) it.next();
                        ScoredNetwork scoredNetwork = wifiNetworkScoreCache.getScoredNetwork(scanResult);
                        if (scoredNetwork != null) {
                            TimestampedScoredNetwork timestampedScoredNetwork = (TimestampedScoredNetwork) this.mScoredNetworkCache.get(scanResult.BSSID);
                            if (timestampedScoredNetwork == null) {
                                Map map = this.mScoredNetworkCache;
                                String str = scanResult.BSSID;
                                TimestampedScoredNetwork timestampedScoredNetwork2 = new TimestampedScoredNetwork();
                                timestampedScoredNetwork2.mScore = scoredNetwork;
                                timestampedScoredNetwork2.mUpdatedTimestampMillis = jElapsedRealtime;
                                map.put(str, timestampedScoredNetwork2);
                            } else {
                                timestampedScoredNetwork.mScore = scoredNetwork;
                                timestampedScoredNetwork.mUpdatedTimestampMillis = jElapsedRealtime;
                            }
                        }
                    }
                } finally {
                }
            }
            long j2 = jElapsedRealtime - j;
            Iterator it2 = this.mScoredNetworkCache.values().iterator();
            AccessPoint$$ExternalSyntheticLambda1 accessPoint$$ExternalSyntheticLambda1 = new AccessPoint$$ExternalSyntheticLambda1();
            accessPoint$$ExternalSyntheticLambda1.f$0 = j2;
            accessPoint$$ExternalSyntheticLambda1.f$1 = it2;
            VarHandle.storeStoreFence();
            it2.forEachRemaining(accessPoint$$ExternalSyntheticLambda1);
            zUpdateSpeed = updateSpeed();
        } else {
            zUpdateSpeed = false;
        }
        boolean z2 = this.mIsScoredNetworkMetered;
        this.mIsScoredNetworkMetered = false;
        if (isActive() && (wifiInfo = this.mInfo) != null) {
            ScoredNetwork scoredNetwork2 = wifiNetworkScoreCache.getScoredNetwork(NetworkKey.createFromWifiInfo(wifiInfo));
            if (scoredNetwork2 != null) {
                this.mIsScoredNetworkMetered = scoredNetwork2.meteredHint | this.mIsScoredNetworkMetered;
            }
        } else {
            synchronized (this.mLock) {
                try {
                    Iterator it3 = this.mScanResults.iterator();
                    while (it3.hasNext()) {
                        ScoredNetwork scoredNetwork3 = wifiNetworkScoreCache.getScoredNetwork((ScanResult) it3.next());
                        if (scoredNetwork3 != null) {
                            this.mIsScoredNetworkMetered = scoredNetwork3.meteredHint | this.mIsScoredNetworkMetered;
                        }
                    }
                } finally {
                }
            }
        }
        return z2 != this.mIsScoredNetworkMetered || zUpdateSpeed;
    }

    public final void update(WifiConfiguration wifiConfiguration) {
        this.mConfig = wifiConfiguration;
        if (wifiConfiguration != null && !isPasspoint()) {
            this.ssid = removeDoubleQuotes(this.mConfig.SSID);
        }
        this.networkId = wifiConfiguration != null ? wifiConfiguration.networkId : -1;
        AccessPoint$$ExternalSyntheticLambda0 accessPoint$$ExternalSyntheticLambda0 = new AccessPoint$$ExternalSyntheticLambda0();
        accessPoint$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnMainThread(accessPoint$$ExternalSyntheticLambda0);
    }
}
