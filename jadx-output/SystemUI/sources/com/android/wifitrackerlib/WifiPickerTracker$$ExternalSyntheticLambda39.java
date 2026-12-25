package com.android.wifitrackerlib;

import android.util.ArraySet;
import com.android.wifitrackerlib.StandardWifiEntry;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda39 implements Consumer {
    public /* synthetic */ Set f$0;
    public /* synthetic */ Map f$1;
    public /* synthetic */ Set f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Set set = this.f$0;
        Map map = this.f$1;
        Set set2 = this.f$2;
        StandardWifiEntry standardWifiEntry = (StandardWifiEntry) obj;
        StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey = standardWifiEntry.getStandardWifiEntryKey();
        ((ArraySet) set).add(standardWifiEntryKey);
        standardWifiEntry.updateScanResultInfo((List) map.get(standardWifiEntryKey.getScanResultKey()));
        standardWifiEntry.setUserShareable(set2.contains(standardWifiEntryKey));
    }
}
