package com.android.systemui.qs;

import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Handler;
import com.android.settingslib.wifi.AccessPoint;
import com.android.settingslib.wifi.WifiTracker;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusAccessPointControllerEx {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ScanForAccessPointsCallback {
        void onScanResult(List<AccessPoint> list);
    }

    public void clear() {
    }

    public boolean connect(AccessPoint accessPoint, WifiManager.ActionListener actionListener, WifiTracker wifiTracker) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<AccessPoint> filterUnsavedAPs(List<? extends AccessPoint> list) {
        return list;
    }

    public int getIcon(AccessPoint accessPoint) {
        return 0;
    }

    public Intent getWifiConnectIntent(AccessPoint accessPoint, Intent intent) {
        return null;
    }

    public boolean is24GHzWifi(AccessPoint accessPoint) {
        return false;
    }

    public boolean is5GHzWifi(AccessPoint accessPoint) {
        return false;
    }

    public boolean is6GHzWifi(AccessPoint accessPoint) {
        return false;
    }

    public void isDeviceSupportWiFi7(boolean z) {
    }

    public boolean scanForAccessPoints(Handler handler, WifiPickerTracker wifiPickerTracker, WifiTracker wifiTracker, Function1 function1, ScanForAccessPointsCallback scanForAccessPointsCallback) {
        return false;
    }

    public void setConnectApWifiVersion(int i) {
    }

    public void updateAccessPointState(AccessPoint accessPoint) {
    }

    public void updateAccessPointState(WifiEntry wifiEntry) {
    }

    public boolean is24GHzWifi(WifiEntry wifiEntry) {
        return false;
    }

    public boolean is5GHzWifi(WifiEntry wifiEntry) {
        return false;
    }
}
