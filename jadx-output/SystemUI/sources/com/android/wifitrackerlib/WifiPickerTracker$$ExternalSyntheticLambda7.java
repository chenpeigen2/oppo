package com.android.wifitrackerlib;

import android.net.wifi.hotspot2.PasspointConfiguration;
import android.net.wifi.sharedconnectivity.app.HotspotNetwork;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.wifitrackerlib.HotspotNetworkEntry;
import com.android.wifitrackerlib.StandardWifiEntry;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda7 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Map f$1;

    public /* synthetic */ WifiPickerTracker$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Set set = (Set) this.f$0;
                Map map = this.f$1;
                KnownNetworkEntry knownNetworkEntry = (KnownNetworkEntry) obj;
                StandardWifiEntry.ScanResultKey scanResultKey = knownNetworkEntry.getStandardWifiEntryKey().getScanResultKey();
                set.remove(scanResultKey);
                knownNetworkEntry.updateScanResultInfo((List) map.get(scanResultKey));
                return;
            case 1:
                Set set2 = (Set) this.f$0;
                Map map2 = this.f$1;
                HotspotNetworkEntry hotspotNetworkEntry = (HotspotNetworkEntry) obj;
                Long lValueOf = Long.valueOf(hotspotNetworkEntry.getHotspotNetworkEntryKey().getDeviceId());
                ((ArraySet) set2).remove(lValueOf);
                HotspotNetwork hotspotNetwork = (HotspotNetwork) map2.get(lValueOf);
                synchronized (hotspotNetworkEntry) {
                    hotspotNetworkEntry.mHotspotNetworkData = hotspotNetwork;
                    hotspotNetworkEntry.mKey = new HotspotNetworkEntry.HotspotNetworkEntryKey(hotspotNetwork);
                    hotspotNetworkEntry.notifyOnUpdated();
                }
                return;
            default:
                WifiPickerTracker wifiPickerTracker = (WifiPickerTracker) this.f$0;
                OsuWifiEntry osuWifiEntry = (OsuWifiEntry) obj;
                PasspointConfiguration passpointConfiguration = (PasspointConfiguration) this.f$1.get(osuWifiEntry.getOsuProvider());
                if (passpointConfiguration == null) {
                    osuWifiEntry.setAlreadyProvisioned(false);
                    return;
                }
                osuWifiEntry.setAlreadyProvisioned(true);
                PasspointWifiEntry passpointWifiEntry = (PasspointWifiEntry) ((ArrayMap) wifiPickerTracker.mPasspointWifiEntryCache).get(PasspointWifiEntry.uniqueIdToPasspointWifiEntryKey(passpointConfiguration.getUniqueId()));
                if (passpointWifiEntry == null) {
                    return;
                }
                passpointWifiEntry.setOsuWifiEntry(osuWifiEntry);
                return;
        }
    }
}
