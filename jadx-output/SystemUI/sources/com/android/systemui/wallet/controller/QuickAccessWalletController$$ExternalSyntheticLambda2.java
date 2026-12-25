package com.android.systemui.wallet.controller;

import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.wallet.controller.QuickAccessWalletController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class QuickAccessWalletController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ QuickAccessWalletClient.OnWalletCardsRetrievedCallback f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                QuickAccessWalletController quickAccessWalletController = (QuickAccessWalletController) this.f$0;
                QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback = this.f$1;
                quickAccessWalletController.reCreateWalletClient();
                quickAccessWalletController.updateWalletPreference();
                quickAccessWalletController.queryWalletCards(onWalletCardsRetrievedCallback, 1);
                break;
            default:
                QuickAccessWalletController.AnonymousClass1 anonymousClass1 = (QuickAccessWalletController.AnonymousClass1) this.f$0;
                QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback2 = this.f$1;
                anonymousClass1.this$0.reCreateWalletClient();
                anonymousClass1.this$0.updateWalletPreference();
                anonymousClass1.this$0.queryWalletCards(onWalletCardsRetrievedCallback2, 1);
                break;
        }
    }
}
