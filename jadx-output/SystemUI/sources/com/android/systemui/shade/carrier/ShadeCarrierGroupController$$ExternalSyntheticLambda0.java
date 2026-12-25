package com.android.systemui.shade.carrier;

import com.android.keyguard.CarrierTextManager;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ShadeCarrierGroupController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ShadeCarrierGroupController shadeCarrierGroupController = this.f$0;
        boolean z = this.f$1;
        CarrierTextManager carrierTextManager = shadeCarrierGroupController.mCarrierTextManager;
        ShadeCarrierGroupController.AnonymousClass1 anonymousClass1 = shadeCarrierGroupController.mSignalCallback;
        NetworkController networkController = shadeCarrierGroupController.mNetworkController;
        if (!z) {
            ((NetworkControllerImpl) networkController).removeCallback(anonymousClass1);
            carrierTextManager.setListening(null);
        } else {
            NetworkControllerImpl networkControllerImpl = (NetworkControllerImpl) networkController;
            if (networkControllerImpl.mPhone.getPhoneType() != 0) {
                networkControllerImpl.addCallback(anonymousClass1);
            }
            carrierTextManager.setListening(shadeCarrierGroupController.mCallback);
        }
    }
}
