package com.android.wifitrackerlib;

import com.android.wifitrackerlib.WifiPickerTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BaseWifiTracker$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BaseWifiTracker$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((WifiPickerTracker.WifiPickerTrackerCallback) obj).onWifiStateChanged();
                break;
            case 1:
                ((WifiPickerTracker.WifiPickerTrackerCallback) obj).onScanRequested();
                break;
            default:
                WifiPickerTracker wifiPickerTracker = (WifiPickerTracker) obj;
                wifiPickerTracker.initializeState();
                wifiPickerTracker.mIsInitialized = true;
                break;
        }
    }
}
