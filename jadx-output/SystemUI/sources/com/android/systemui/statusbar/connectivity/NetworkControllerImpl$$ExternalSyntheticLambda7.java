package com.android.systemui.statusbar.connectivity;

import android.os.Handler;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NetworkControllerImpl f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ NetworkControllerImpl$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NetworkControllerImpl networkControllerImpl = this.f$0;
                networkControllerImpl.mUserSetup = this.f$1;
                for (int i = 0; i < networkControllerImpl.mMobileSignalControllers.size(); i++) {
                    networkControllerImpl.mMobileSignalControllers.valueAt(i).setUserSetupComplete(networkControllerImpl.mUserSetup);
                }
                break;
            default:
                NetworkControllerImpl networkControllerImpl2 = this.f$0;
                boolean z = this.f$1;
                boolean wifiEnabled = networkControllerImpl2.mWifiManager.setWifiEnabled(z);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_STATUSBAR, "NetworkController", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("setWifiEnabled :", ",finish result = ", z, wifiEnabled));
                }
                WifiSignalController wifiSignalController = networkControllerImpl2.mWifiSignalController;
                Handler handler = wifiSignalController.mBgHandler;
                WifiSignalController$$ExternalSyntheticLambda0 wifiSignalController$$ExternalSyntheticLambda0 = wifiSignalController.mWifiStatusChecker;
                if (!handler.hasCallbacks(wifiSignalController$$ExternalSyntheticLambda0)) {
                    handler.postDelayed(wifiSignalController$$ExternalSyntheticLambda0, 5000L);
                    break;
                }
                break;
        }
    }
}
