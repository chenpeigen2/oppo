package com.android.systemui.statusbar.connectivity;

import android.telephony.SubscriptionInfo;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ NetworkControllerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NetworkControllerImpl networkControllerImpl = this.f$0;
        int i = this.f$1;
        int i2 = networkControllerImpl.mActiveMobileDataSubscription;
        if (networkControllerImpl.mValidatedTransports.get(0)) {
            SubscriptionInfo activeSubscriptionInfo = networkControllerImpl.mSubscriptionManager.getActiveSubscriptionInfo(i2);
            SubscriptionInfo activeSubscriptionInfo2 = networkControllerImpl.mSubscriptionManager.getActiveSubscriptionInfo(i);
            if (activeSubscriptionInfo != null && activeSubscriptionInfo2 != null && activeSubscriptionInfo.getGroupUuid() != null && activeSubscriptionInfo.getGroupUuid().equals(activeSubscriptionInfo2.getGroupUuid())) {
                if (NetworkControllerImpl.DEBUG) {
                    Log.d("NetworkController", ": mForceCellularValidated to true.");
                }
                networkControllerImpl.mForceCellularValidated = true;
                networkControllerImpl.mReceiverHandler.removeCallbacks(networkControllerImpl.mClearForceValidated);
                networkControllerImpl.mReceiverHandler.postDelayed(networkControllerImpl.mClearForceValidated, 2000L);
            }
        }
        networkControllerImpl.mActiveMobileDataSubscription = i;
        networkControllerImpl.doUpdateMobileControllers();
    }
}
