package com.android.wifitrackerlib;

import android.net.wifi.WifiInfo;
import android.util.Log;
import com.android.wifitrackerlib.BaseWifiTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BaseWifiTracker$Scanner$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BaseWifiTracker.Scanner.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BaseWifiTracker.Scanner.AnonymousClass1 anonymousClass1 = this.f$0;
        int i = this.f$1;
        if (anonymousClass1.this$1.mIsWifiEnabled) {
            Log.e(anonymousClass1.this$1.this$0.mTag, "Failed to scan! Reason: " + i + ", ");
            WifiInfo connectionInfo = anonymousClass1.this$1.this$0.mWifiManager.getConnectionInfo();
            if (connectionInfo != null) {
                switch (BaseWifiTracker.AnonymousClass8.$SwitchMap$android$net$wifi$SupplicantState[connectionInfo.getSupplicantState().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        Log.d(anonymousClass1.this$1.this$0.mTag, "Skipping scan retry, connection in progress.");
                        break;
                }
            }
            anonymousClass1.this$1.scanLoop();
        }
    }
}
