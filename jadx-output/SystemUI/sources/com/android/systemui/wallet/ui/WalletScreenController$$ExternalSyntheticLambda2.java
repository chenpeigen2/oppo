package com.android.systemui.wallet.ui;

import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.util.Log;
import com.android.systemui.wallet.ui.WalletScreenController;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WalletScreenController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ WalletScreenController f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ GetWalletCardsResponse f$2;

    @Override // java.lang.Runnable
    public final void run() {
        WalletScreenController walletScreenController = this.f$0;
        List list = this.f$1;
        GetWalletCardsResponse getWalletCardsResponse = this.f$2;
        if (walletScreenController.mIsDismissed) {
            return;
        }
        if (list.isEmpty()) {
            walletScreenController.showEmptyStateView();
        } else {
            int selectedIndex = getWalletCardsResponse.getSelectedIndex();
            if (selectedIndex >= list.size()) {
                Log.w("WalletScreenCtrl", "Invalid selected card index, showing empty state.");
                walletScreenController.showEmptyStateView();
            } else {
                walletScreenController.mWalletView.showCardCarousel(list, selectedIndex, true ^ walletScreenController.mKeyguardStateController.isUnlocked(), walletScreenController.mKeyguardUpdateMonitor.isUdfpsEnrolled() && walletScreenController.mKeyguardUpdateMonitor.isFingerprintDetectionRunning());
            }
        }
        walletScreenController.mUiEventLogger.log(WalletUiEvent.QAW_IMPRESSION);
        walletScreenController.mWalletView.setMinimumHeight(0);
        WalletView walletView = walletScreenController.mWalletView;
        WalletScreenController.AnonymousClass1 anonymousClass1 = new WalletScreenController.AnonymousClass1();
        anonymousClass1.this$0 = walletScreenController;
        VarHandle.storeStoreFence();
        walletView.addOnLayoutChangeListener(anonymousClass1);
    }
}
