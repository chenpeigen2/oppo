package com.android.systemui.wallet.ui;

import android.service.quickaccesswallet.WalletCard;
import android.view.View;
import com.android.systemui.wallet.ui.WalletCardCarousel;
import com.android.systemui.wallet.ui.WalletScreenController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WalletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ WalletCardCarousel.WalletCardCarouselAdapter f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ WalletCardViewInfo f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WalletCard walletCard;
        WalletCardCarousel.WalletCardCarouselAdapter walletCardCarouselAdapter = this.f$0;
        int i = this.f$1;
        WalletCardViewInfo walletCardViewInfo = this.f$2;
        WalletCardCarousel walletCardCarousel = WalletCardCarousel.this;
        int i2 = walletCardCarousel.mCenteredAdapterPosition;
        WalletCardCarousel.OnSelectionListener onSelectionListener = walletCardCarousel.mSelectionListener;
        if (i != i2) {
            WalletScreenController walletScreenController = (WalletScreenController) onSelectionListener;
            if (walletScreenController.mFalsingManager.isFalseTap(1)) {
                return;
            }
            walletScreenController.mCardCarousel.smoothScrollToPosition(i);
            return;
        }
        WalletScreenController walletScreenController2 = (WalletScreenController) onSelectionListener;
        if (walletScreenController2.mFalsingManager.isFalseTap(1) || !(walletCardViewInfo instanceof WalletScreenController.QAWalletCardViewInfo) || (walletCard = ((WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo).mWalletCard) == null || walletCard.getPendingIntent() == null) {
            return;
        }
        if (!walletScreenController2.mKeyguardStateController.isUnlocked()) {
            walletScreenController2.mUiEventLogger.log(WalletUiEvent.QAW_UNLOCK_FROM_CARD_CLICK);
        }
        walletScreenController2.mUiEventLogger.log(WalletUiEvent.QAW_CLICK_CARD);
        walletScreenController2.mActivityStarter.startPendingIntentDismissingKeyguard(walletCardViewInfo.getPendingIntent());
    }
}
