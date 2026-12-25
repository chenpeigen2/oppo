package com.android.wifitrackerlib;

import android.net.wifi.sharedconnectivity.app.HotspotNetworkConnectionStatus;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda17 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean z;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((HotspotNetworkEntry) obj).getHotspotNetworkEntryKey().getDeviceId() == ((HotspotNetworkConnectionStatus) obj2).getHotspotNetwork().getDeviceId();
            default:
                List list = (List) obj2;
                StandardWifiEntry standardWifiEntry = (StandardWifiEntry) obj;
                synchronized (standardWifiEntry) {
                    z = standardWifiEntry.mIsUserShareable;
                }
                if (z) {
                    return true;
                }
                return list.contains(standardWifiEntry);
        }
    }
}
