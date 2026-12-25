package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.net.wifi.WifiManager;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModelKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WifiRepositoryImpl$wifiActivity$1$callback$1 implements WifiManager.TrafficStateCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ WifiRepositoryImpl this$0;

    public final void onStateChanged(int i) {
        WifiRepositoryImpl.access$logActivity(this.this$0, i);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(DataActivityModelKt.toWifiDataActivityModel(i));
    }
}
