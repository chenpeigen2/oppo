package com.android.systemui.qs.tiles;

import android.service.quickaccesswallet.WalletCard;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.wallet.controller.QuickAccessWalletController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickAccessWalletTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ QuickAccessWalletTile f$0;
    public /* synthetic */ ActivityTransitionAnimator.Controller f$1;

    @Override // java.lang.Runnable
    public final void run() {
        QuickAccessWalletTile quickAccessWalletTile = this.f$0;
        ActivityTransitionAnimator.Controller controller = this.f$1;
        ActivityStarter activityStarter = quickAccessWalletTile.mActivityStarter;
        WalletCard walletCard = quickAccessWalletTile.mSelectedCard;
        QuickAccessWalletController quickAccessWalletController = quickAccessWalletTile.mController;
        if (walletCard == null) {
            quickAccessWalletController.startQuickAccessUiIntent(activityStarter, controller, false);
        } else {
            quickAccessWalletController.getClass();
            activityStarter.postStartActivityDismissingKeyguard(walletCard.getPendingIntent(), controller);
        }
    }
}
