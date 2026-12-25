package com.oplus.systemui.qs.tiles;

import android.net.NetworkRequest;
import com.oplus.systemui.statusbar.util.WifiUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusWifiTile$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusWifiTile f$0;

    public /* synthetic */ OplusWifiTile$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchMethodException, SecurityException {
        int i = this.$r8$classId;
        OplusWifiTile oplusWifiTile = this.f$0;
        switch (i) {
            case 0:
                NetworkRequest networkRequest = OplusWifiTile.REQUEST;
                WifiUtils.setWifiLowLatencyEnabled(oplusWifiTile.mContext, false);
                break;
            case 1:
                NetworkRequest networkRequest2 = OplusWifiTile.REQUEST;
                WifiUtils.setWifiLowLatencyEnabled(oplusWifiTile.mContext, true);
                break;
            case 2:
                NetworkRequest networkRequest3 = OplusWifiTile.REQUEST;
                oplusWifiTile.mController.setWifiEnabled(false);
                break;
            default:
                oplusWifiTile.mOplusWifiControllerExt.isDeviceSupportWiFi7(WifiUtils.isWifiStandardSupported(oplusWifiTile.mContext, 8));
                oplusWifiTile.mWifi7HasLoad = true;
                break;
        }
    }
}
