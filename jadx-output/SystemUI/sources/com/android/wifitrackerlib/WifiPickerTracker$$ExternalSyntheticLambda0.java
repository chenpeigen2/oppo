package com.android.wifitrackerlib;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.text.TextUtils;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WifiPickerTracker$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean zIsEmpty;
        boolean z;
        boolean z2;
        switch (this.$r8$classId) {
            case 0:
                zIsEmpty = TextUtils.isEmpty(((ScanResult) obj).SSID);
                break;
            case 1:
                zIsEmpty = ((WifiConfiguration) obj).isEphemeral();
                break;
            case 2:
                return ((WifiEntry) obj).getConnectedState() == 0;
            case 3:
                return ((HotspotNetworkEntry) obj).getConnectedState() == 0;
            case 4:
                StandardWifiEntry standardWifiEntry = (StandardWifiEntry) obj;
                if (standardWifiEntry.getConnectedState() != 0) {
                    return false;
                }
                synchronized (standardWifiEntry) {
                    z = standardWifiEntry.mIsUserShareable;
                }
                return z;
            case 5:
                return ((PasspointWifiEntry) obj).getConnectedState() == 0;
            case 6:
                OsuWifiEntry osuWifiEntry = (OsuWifiEntry) obj;
                if (osuWifiEntry.getConnectedState() != 0) {
                    return false;
                }
                synchronized (osuWifiEntry) {
                    z2 = osuWifiEntry.mIsAlreadyProvisioned;
                }
                return !z2;
            case 7:
                return ((WifiEntry) obj).getConnectedState() == 0;
            case 8:
                zIsEmpty = TextUtils.isEmpty(((ScanResult) obj).SSID);
                break;
            case 9:
                return ((StandardWifiEntry) obj).getLevel() == -1;
            case 10:
                return ((OsuWifiEntry) ((Map.Entry) obj).getValue()).getLevel() == -1;
            case 11:
                zIsEmpty = TextUtils.isEmpty(((ScanResult) obj).SSID);
                break;
            default:
                return ((KnownNetworkEntry) obj).getLevel() == -1;
        }
        return !zIsEmpty;
    }
}
