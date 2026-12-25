package com.android.wifitrackerlib;

import android.net.wifi.sharedconnectivity.app.HotspotNetworkConnectionStatus;
import android.net.wifi.sharedconnectivity.app.KnownNetworkConnectionStatus;
import android.os.Handler;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda16 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                KnownNetworkEntry knownNetworkEntry = (KnownNetworkEntry) obj;
                if (((KnownNetworkConnectionStatus) obj2).getStatus() != 2) {
                    knownNetworkEntry.getClass();
                    break;
                } else if (knownNetworkEntry.mConnectCallback != null) {
                    Handler handler = knownNetworkEntry.mCallbackHandler;
                    KnownNetworkEntry$$ExternalSyntheticLambda0 knownNetworkEntry$$ExternalSyntheticLambda0 = new KnownNetworkEntry$$ExternalSyntheticLambda0(0);
                    knownNetworkEntry$$ExternalSyntheticLambda0.f$0 = knownNetworkEntry;
                    VarHandle.storeStoreFence();
                    handler.post(knownNetworkEntry$$ExternalSyntheticLambda0);
                    break;
                }
                break;
            default:
                HotspotNetworkConnectionStatus hotspotNetworkConnectionStatus = (HotspotNetworkConnectionStatus) obj2;
                HotspotNetworkEntry hotspotNetworkEntry = (HotspotNetworkEntry) obj;
                if (!hotspotNetworkConnectionStatus.getExtras().getBoolean("connection_status_connected", false)) {
                    hotspotNetworkEntry.onConnectionStatusChanged(hotspotNetworkConnectionStatus.getStatus());
                    break;
                } else {
                    hotspotNetworkEntry.onConnectionStatusChanged(10);
                    break;
                }
        }
    }
}
