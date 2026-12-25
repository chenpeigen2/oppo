package com.oplus.systemui.keyguard.data.quickaffordance;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.service.quickaccesswallet.WalletCard;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQuickAccessWalletKeyguardQuickAffordanceConfig$queryCards$2$callback$1 implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        this.$continuation.resumeWith(Result.m10817constructorimpl(CollectionsKt__CollectionsKt.emptyList()));
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        List<WalletCard> walletCards = getWalletCardsResponse.getWalletCards();
        if (walletCards == null) {
            walletCards = CollectionsKt__CollectionsKt.emptyList();
        }
        cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(walletCards));
    }
}
