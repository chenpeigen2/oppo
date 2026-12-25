package com.android.systemui.statusbar.connectivity;

import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CallbackHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CallbackHandler f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                CallbackHandler callbackHandler = this.f$0;
                WifiIndicators wifiIndicators = (WifiIndicators) this.f$1;
                ArrayList arrayList = callbackHandler.mSignalCallbacks;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((SignalCallback) obj).setWifiIndicators(wifiIndicators);
                }
                break;
            default:
                CallbackHandler callbackHandler2 = this.f$0;
                MobileDataIndicators mobileDataIndicators = (MobileDataIndicators) this.f$1;
                ArrayList arrayList2 = callbackHandler2.mSignalCallbacks;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ((SignalCallback) obj2).setMobileDataIndicators(mobileDataIndicators);
                }
                break;
        }
    }
}
