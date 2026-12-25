package com.android.wifitrackerlib;

import android.util.ArraySet;
import com.android.wifitrackerlib.StandardWifiEntry;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda47 implements Predicate {
    public /* synthetic */ Set f$0;
    public /* synthetic */ Map f$1;
    public /* synthetic */ Set f$2;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Set set = this.f$0;
        Map map = this.f$1;
        Set set2 = this.f$2;
        StandardWifiEntry standardWifiEntry = (StandardWifiEntry) obj;
        ((ArraySet) set).add(standardWifiEntry.getStandardWifiEntryKey());
        StandardWifiEntry.ScanResultKey scanResultKey = standardWifiEntry.getStandardWifiEntryKey().getScanResultKey();
        standardWifiEntry.updateScanResultInfo((List) map.get(scanResultKey));
        ((ArraySet) set2).remove(scanResultKey);
        return standardWifiEntry.getLevel() == -1;
    }
}
