package com.android.systemui.wallet.ui;

import android.content.res.Resources;
import android.service.quickaccesswallet.GetWalletCardsError;
import android.text.TextUtils;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WalletScreenController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ WalletScreenController f$0;
    public /* synthetic */ GetWalletCardsError f$1;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        WalletScreenController walletScreenController = this.f$0;
        GetWalletCardsError getWalletCardsError = this.f$1;
        if (walletScreenController.mIsDismissed) {
            return;
        }
        WalletView walletView = walletScreenController.mWalletView;
        CharSequence message = getWalletCardsError.getMessage();
        walletView.getClass();
        if (TextUtils.isEmpty(message)) {
            message = walletView.getResources().getText(R.string.wallet_error_generic);
        }
        walletView.mErrorView.setText(message);
        walletView.mErrorView.setVisibility(0);
        walletView.mCardCarouselContainer.setVisibility(8);
        walletView.mEmptyStateView.setVisibility(8);
    }
}
