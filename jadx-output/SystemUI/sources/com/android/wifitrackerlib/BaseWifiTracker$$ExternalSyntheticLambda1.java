package com.android.wifitrackerlib;

import android.content.Intent;
import android.net.wifi.WifiScanner;
import androidx.core.util.Preconditions;
import androidx.lifecycle.Lifecycle;
import com.android.wifitrackerlib.BaseWifiTracker;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BaseWifiTracker$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Lifecycle) this.f$1).addObserver(((WifiPickerTracker) this.f$0).mLifecycleObserver);
                break;
            case 1:
                ((Lifecycle) this.f$1).removeObserver(((WifiPickerTracker) this.f$0).mLifecycleObserver);
                break;
            default:
                BaseWifiTracker.Scanner.AnonymousClass1 anonymousClass1 = (BaseWifiTracker.Scanner.AnonymousClass1) this.f$0;
                WifiScanner.ScanData[] scanDataArr = (WifiScanner.ScanData[]) this.f$1;
                if (anonymousClass1.this$1.shouldScan()) {
                    anonymousClass1.this$1.this$0.isVerboseLoggingEnabled();
                    ArrayList arrayList = new ArrayList();
                    if (scanDataArr != null) {
                        for (WifiScanner.ScanData scanData : scanDataArr) {
                            arrayList.addAll(List.of((Object[]) scanData.getResults()));
                        }
                    }
                    anonymousClass1.this$1.this$0.mScanResultUpdater.onScanResultsAvailable(arrayList, true);
                    WifiPickerTracker wifiPickerTracker = anonymousClass1.this$1.this$0;
                    Intent intentPutExtra = new Intent("android.net.wifi.SCAN_RESULTS").putExtra("resultsUpdated", true);
                    Preconditions.checkNotNull(intentPutExtra, "Intent cannot be null!");
                    boolean booleanExtra = intentPutExtra.getBooleanExtra("resultsUpdated", true);
                    wifiPickerTracker.conditionallyUpdateScanResults(booleanExtra, booleanExtra);
                    wifiPickerTracker.updateWifiEntries(1);
                    anonymousClass1.this$1.scanLoop();
                    break;
                }
                break;
        }
    }
}
