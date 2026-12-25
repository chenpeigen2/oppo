package com.android.systemui.statusbar.connectivity;

import android.telephony.TelephonyCallback;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda6 implements TelephonyCallback.ActiveDataSubscriptionIdListener {
    public /* synthetic */ NetworkControllerImpl f$0;

    @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
    public final void onActiveDataSubscriptionIdChanged(int i) {
        NetworkControllerImpl networkControllerImpl = this.f$0;
        Executor executor = networkControllerImpl.mBgExecutor;
        NetworkControllerImpl$$ExternalSyntheticLambda13 networkControllerImpl$$ExternalSyntheticLambda13 = new NetworkControllerImpl$$ExternalSyntheticLambda13();
        networkControllerImpl$$ExternalSyntheticLambda13.f$0 = networkControllerImpl;
        networkControllerImpl$$ExternalSyntheticLambda13.f$1 = i;
        VarHandle.storeStoreFence();
        executor.execute(networkControllerImpl$$ExternalSyntheticLambda13);
    }
}
