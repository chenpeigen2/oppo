package com.oplus.systemui.keyguard.data.quickaffordance.utils;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAffordanceStatusSync$mWalletCardRetriever$1 implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
    public /* synthetic */ OplusAffordanceStatusSync this$0;

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        OplusAffordanceStatusSync oplusAffordanceStatusSync = this.this$0;
        oplusAffordanceStatusSync.mHasCard = false;
        OplusAffordanceStatusSync.access$updateWallet(oplusAffordanceStatusSync);
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        this.this$0.mHasCard = !getWalletCardsResponse.getWalletCards().isEmpty();
        OplusAffordanceStatusSync.access$updateWallet(this.this$0);
    }
}
