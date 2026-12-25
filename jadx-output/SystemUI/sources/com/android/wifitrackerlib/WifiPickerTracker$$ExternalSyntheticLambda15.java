package com.android.wifitrackerlib;

import android.net.wifi.ScanResult;
import com.android.wifitrackerlib.StandardWifiEntry;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda15 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StandardWifiEntry.ScanResultKey f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        StandardWifiEntry.ScanResultKey scanResultKey = this.f$0;
        switch (i) {
            case 0:
                return ((KnownNetworkEntry) obj).getStandardWifiEntryKey().getScanResultKey().equals(scanResultKey);
            default:
                return scanResultKey.equals(new StandardWifiEntry.ScanResultKey((ScanResult) obj));
        }
    }
}
