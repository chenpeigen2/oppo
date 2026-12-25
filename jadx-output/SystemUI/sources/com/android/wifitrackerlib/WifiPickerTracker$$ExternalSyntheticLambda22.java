package com.android.wifitrackerlib;

import android.util.ArraySet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda22 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Set f$0;

    public /* synthetic */ WifiPickerTracker$$ExternalSyntheticLambda22(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Set set = this.f$0;
        switch (i) {
            case 0:
                WifiEntry wifiEntry = (WifiEntry) obj;
                if (wifiEntry instanceof StandardWifiEntry) {
                    return ((ArraySet) set).contains(((StandardWifiEntry) wifiEntry).getStandardWifiEntryKey().getScanResultKey());
                }
                return false;
            case 1:
                KnownNetworkEntry knownNetworkEntry = (KnownNetworkEntry) obj;
                if (knownNetworkEntry.getConnectedState() == 0) {
                    return !((ArraySet) set).contains(knownNetworkEntry.getStandardWifiEntryKey().getScanResultKey());
                }
                return false;
            case 2:
                return !((ArraySet) set).contains(Long.valueOf(((HotspotNetworkEntry) obj).getHotspotNetworkEntryKey().getDeviceId()));
            default:
                Map.Entry entry = (Map.Entry) obj;
                return ((PasspointWifiEntry) entry.getValue()).getLevel() == -1 || (!set.contains(entry.getKey()) && ((PasspointWifiEntry) entry.getValue()).getConnectedState() == 0);
        }
    }
}
