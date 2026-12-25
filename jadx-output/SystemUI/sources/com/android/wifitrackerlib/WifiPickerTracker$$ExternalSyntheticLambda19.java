package com.android.wifitrackerlib;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda19 implements Runnable {
    public /* synthetic */ WifiPickerTracker f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiPickerTracker wifiPickerTracker = this.f$0;
        wifiPickerTracker.mListener.onWifiEntriesChanged(this.f$1);
    }
}
