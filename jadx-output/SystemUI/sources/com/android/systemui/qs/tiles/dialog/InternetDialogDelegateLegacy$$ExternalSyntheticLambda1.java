package com.android.systemui.qs.tiles.dialog;

import android.os.Handler;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        if (!z) {
            i = internetDialogDelegateLegacy.mDefaultDataSubId;
        }
        String mobileNetworkSummary = internetDialogDelegateLegacy.mInternetDetailsContentController.getMobileNetworkSummary(i);
        Handler handler = internetDialogDelegateLegacy.mHandler;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda19 internetDialogDelegateLegacy$$ExternalSyntheticLambda19 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda19(1);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda19.f$0 = internetDialogDelegateLegacy;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda19.f$1 = mobileNetworkSummary;
        VarHandle.storeStoreFence();
        handler.post(internetDialogDelegateLegacy$$ExternalSyntheticLambda19);
    }
}
