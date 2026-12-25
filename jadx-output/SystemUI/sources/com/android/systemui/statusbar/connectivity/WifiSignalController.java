package com.android.systemui.statusbar.connectivity;

import android.net.wifi.WifiManager;
import android.os.Handler;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.Preconditions;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.graph.SignalDrawable;
import com.android.settingslib.wifi.WifiStatusTracker;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.BitSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WifiSignalController extends SignalController {
    public Handler mBgHandler;
    public SignalIcon$MobileIconGroup mCarrierMergedWifiIconGroup;
    public boolean mHasMobileDataFeature;
    public SignalIcon$IconGroup mUnmergedWifiIconGroup;
    public WifiManager mWifiManager;
    public WifiSignalController$$ExternalSyntheticLambda0 mWifiStatusChecker;
    public WifiStatusTracker mWifiTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WifiTrafficStateCallback implements WifiManager.TrafficStateCallback {
        public /* synthetic */ WifiSignalController this$0;

        public final void onStateChanged(int i) {
            this.this$0.setActivity(i);
        }
    }

    private int getCurrentIconIdForCarrierWifi() {
        ConnectivityState connectivityState = this.mCurrentState;
        int i = ((WifiState) connectivityState).level;
        int maxSignalLevel = this.mWifiManager.getMaxSignalLevel() + 1;
        boolean z = !((WifiState) connectivityState).isDefaultConnectionValidated;
        if (((WifiState) connectivityState).connected) {
            return SignalDrawable.getState(i, maxSignalLevel, z);
        }
        if (((WifiState) connectivityState).enabled) {
            return SignalDrawable.getState(0, maxSignalLevel, true);
        }
        return 0;
    }

    private int getQsCurrentIconIdForCarrierWifi() {
        return getCurrentIconIdForCarrierWifi();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public final ConnectivityState cleanState() {
        return new WifiState(null, false, false, null, false, false, 0);
    }

    public final void copyWifiStates() {
        Handler handler = this.mBgHandler;
        handler.removeCallbacks(this.mWifiStatusChecker);
        Preconditions.checkState(handler.getLooper().isCurrentThread());
        WifiState wifiState = (WifiState) this.mCurrentState;
        WifiStatusTracker wifiStatusTracker = this.mWifiTracker;
        wifiState.enabled = wifiStatusTracker.enabled;
        wifiState.isTransient = wifiStatusTracker.state == 2;
        wifiState.isDefault = wifiStatusTracker.isDefaultNetwork;
        wifiState.connected = wifiStatusTracker.connected;
        wifiState.ssid = wifiStatusTracker.ssid;
        wifiState.rssi = wifiStatusTracker.rssi;
        wifiState.level = wifiStatusTracker.level;
        wifiState.statusLabel = wifiStatusTracker.statusLabel;
        boolean z = wifiStatusTracker.isCarrierMerged;
        wifiState.isCarrierMerged = z;
        wifiState.subId = wifiStatusTracker.subId;
        wifiState.iconGroup = z ? this.mCarrierMergedWifiIconGroup : this.mUnmergedWifiIconGroup;
    }

    public final void doInBackground(Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = this.mBgHandler;
        if (threadCurrentThread != handler.getLooper().getThread()) {
            handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cf  */
    @Override // com.android.systemui.statusbar.connectivity.SignalController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyListeners(com.android.systemui.statusbar.connectivity.SignalCallback r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.connectivity.WifiSignalController.notifyListeners(com.android.systemui.statusbar.connectivity.SignalCallback):void");
    }

    @VisibleForTesting
    public void setActivity(int i) {
        ConnectivityState connectivityState = this.mCurrentState;
        ((WifiState) connectivityState).activityIn = i == 3 || i == 1;
        ((WifiState) connectivityState).activityOut = i == 3 || i == 2;
        notifyListenersIfNecessary();
    }

    public final void updateConnectivity(BitSet bitSet, BitSet bitSet2) {
        WifiState wifiState = (WifiState) this.mCurrentState;
        wifiState.inetCondition = bitSet2.get(this.mTransportType) ? 1 : 0;
        boolean z = true;
        if (!bitSet2.get(0) && !bitSet2.get(1)) {
            z = false;
        }
        wifiState.isDefaultConnectionValidated = z;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, this.mTag, "updateConnectivity validatedTransports: " + bitSet2 + " mCurrentState.inetCondition:" + wifiState.inetCondition + " isDefaultConnectionValidated: " + wifiState.isDefaultConnectionValidated + " TRANSPORT_CELLULAR: " + bitSet2.get(0));
        }
        notifyListenersIfNecessary();
    }
}
