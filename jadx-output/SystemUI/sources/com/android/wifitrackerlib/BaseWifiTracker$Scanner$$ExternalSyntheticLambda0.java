package com.android.wifitrackerlib;

import android.util.Log;
import com.android.wifitrackerlib.BaseWifiTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BaseWifiTracker$Scanner$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseWifiTracker.Scanner f$0;

    public /* synthetic */ BaseWifiTracker$Scanner$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BaseWifiTracker.Scanner scanner = this.f$0;
        switch (i) {
            case 0:
                Log.i(scanner.this$0.mTag, "Scanning stopped");
                scanner.removeCallbacksAndMessages(null);
                break;
            case 1:
                scanner.possiblyStartScanning();
                break;
            default:
                scanner.scanLoop();
                break;
        }
    }
}
