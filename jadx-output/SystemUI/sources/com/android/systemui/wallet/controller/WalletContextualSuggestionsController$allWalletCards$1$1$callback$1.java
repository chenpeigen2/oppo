package com.android.systemui.wallet.controller;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WalletContextualSuggestionsController$allWalletCards$1$1$callback$1 implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, CollectionsKt__CollectionsKt.emptyList(), "WalletSuggestions", "updated state");
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, getWalletCardsResponse.getWalletCards(), "WalletSuggestions", "updated state");
    }
}
