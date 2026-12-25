package com.android.systemui.keyguard.data.quickaffordance;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.util.Log;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.wallet.util.WalletCardUtilsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        Log.e("QuickAccessWalletKeyguardQuickAffordanceConfig", "Wallet card retrieval error, message: \"" + ((Object) getWalletCardsError.getMessage()) + "\"");
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, null, "QuickAccessWalletKeyguardQuickAffordanceConfig", "updated state");
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        boolean z = false;
        if (WalletCardUtilsKt.getPaymentCards(getWalletCardsResponse.getWalletCards()) != null && (!r3.isEmpty())) {
            z = true;
        }
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.valueOf(z), "QuickAccessWalletKeyguardQuickAffordanceConfig", "updated state");
    }
}
