package com.android.wifitrackerlib;

import com.android.wifitrackerlib.StandardWifiEntry;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda5 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Map f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Map map = this.f$0;
        switch (i) {
            case 0:
                return !map.keySet().contains(((KnownNetworkEntry) obj).getStandardWifiEntryKey().getScanResultKey());
            default:
                return map.containsKey((StandardWifiEntry.ScanResultKey) obj);
        }
    }
}
