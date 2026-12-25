package com.android.systemui.keyguard.data.quickaffordance;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.wallet.util.WalletCardUtilsKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickAccessWalletKeyguardQuickAffordanceConfig$queryCards$2$1$callback$1 implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        this.$continuation.resumeWith(Result.m10817constructorimpl(CollectionsKt__CollectionsKt.emptyList()));
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        this.$continuation.resumeWith(Result.m10817constructorimpl(WalletCardUtilsKt.getPaymentCards(getWalletCardsResponse.getWalletCards())));
    }
}
