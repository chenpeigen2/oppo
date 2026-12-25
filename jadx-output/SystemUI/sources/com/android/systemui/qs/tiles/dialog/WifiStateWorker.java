package com.android.systemui.qs.tiles.dialog;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class WifiStateWorker extends BroadcastReceiver {
    public final DelayableExecutor mBackgroundExecutor;
    public final WifiManager mWifiManager;
    public int mWifiState = 1;

    public WifiStateWorker(BroadcastDispatcher broadcastDispatcher, DelayableExecutor delayableExecutor, WifiManager wifiManager) {
        this.mWifiManager = wifiManager;
        this.mBackgroundExecutor = delayableExecutor;
        broadcastDispatcher.registerReceiver(this, new IntentFilter("android.net.wifi.WIFI_STATE_CHANGED"));
        WifiStateWorker$$ExternalSyntheticLambda0 wifiStateWorker$$ExternalSyntheticLambda0 = new WifiStateWorker$$ExternalSyntheticLambda0();
        wifiStateWorker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(wifiStateWorker$$ExternalSyntheticLambda0);
    }

    public int getWifiState() {
        return this.mWifiState;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra;
        if (intent == null || !"android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction()) || (intExtra = intent.getIntExtra("wifi_state", 1)) == 4) {
            return;
        }
        this.mWifiState = intExtra;
    }

    public void setWifiEnabled(boolean z) {
        DelayableExecutor delayableExecutor = this.mBackgroundExecutor;
        WifiStateWorker$$ExternalSyntheticLambda1 wifiStateWorker$$ExternalSyntheticLambda1 = new WifiStateWorker$$ExternalSyntheticLambda1();
        wifiStateWorker$$ExternalSyntheticLambda1.f$0 = this;
        wifiStateWorker$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(wifiStateWorker$$ExternalSyntheticLambda1);
    }
}
