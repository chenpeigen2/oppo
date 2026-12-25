package com.android.systemui.statusbar.connectivity;

import com.android.settingslib.wifi.WifiTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AccessPointControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WifiTracker f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WifiTracker wifiTracker = this.f$0;
        switch (i) {
            case 0:
                wifiTracker.onStart();
                break;
            default:
                wifiTracker.onStop();
                break;
        }
    }
}
