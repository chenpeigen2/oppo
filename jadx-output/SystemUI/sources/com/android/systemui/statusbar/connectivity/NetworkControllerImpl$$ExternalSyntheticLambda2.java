package com.android.systemui.statusbar.connectivity;

import android.util.Log;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NetworkControllerImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                NetworkControllerImpl networkControllerImpl = (NetworkControllerImpl) obj;
                if (networkControllerImpl.mLastServiceState == null) {
                    networkControllerImpl.mLastServiceState = networkControllerImpl.mPhone.getServiceState();
                    if (networkControllerImpl.mMobileSignalControllers.size() == 0) {
                        networkControllerImpl.recalculateEmergency();
                        break;
                    }
                }
                break;
            case 1:
                boolean z = NetworkControllerImpl.DEBUG;
                ((NetworkControllerImpl) obj).updateConnectivity();
                break;
            case 2:
                ((NetworkControllerImpl) obj).handleConfigurationChanged();
                break;
            case 3:
                ((NetworkControllerImpl) obj).recalculateEmergency();
                break;
            case 4:
                NetworkControllerImpl networkControllerImpl2 = (NetworkControllerImpl) obj;
                if (NetworkControllerImpl.DEBUG) {
                    Log.d("NetworkController", ": mClearForceValidated");
                }
                networkControllerImpl2.mForceCellularValidated = false;
                networkControllerImpl2.updateConnectivity();
                break;
            case 5:
                boolean z2 = NetworkControllerImpl.DEBUG;
                ((NetworkControllerImpl) obj).registerListeners();
                break;
            default:
                WifiSignalController wifiSignalController = (WifiSignalController) obj;
                wifiSignalController.getClass();
                WifiSignalController$$ExternalSyntheticLambda0 wifiSignalController$$ExternalSyntheticLambda0 = new WifiSignalController$$ExternalSyntheticLambda0(2);
                wifiSignalController$$ExternalSyntheticLambda0.f$0 = wifiSignalController;
                VarHandle.storeStoreFence();
                wifiSignalController.doInBackground(wifiSignalController$$ExternalSyntheticLambda0);
                break;
        }
    }
}
