package com.android.systemui.wallet.ui;

import android.util.Log;
import android.view.View;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WalletActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WalletActivity f$0;

    public /* synthetic */ WalletActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        WalletActivity walletActivity = this.f$0;
        switch (i) {
            case 0:
                if (walletActivity.mWalletClient.createWalletIntent() != null) {
                    if (!walletActivity.mFalsingManager.isFalseTap(1)) {
                        boolean zIsUnlocked = walletActivity.mKeyguardStateController.isUnlocked();
                        UiEventLogger uiEventLogger = walletActivity.mUiEventLogger;
                        if (!zIsUnlocked) {
                            uiEventLogger.log(WalletUiEvent.QAW_UNLOCK_FROM_SHOW_ALL_BUTTON);
                            KeyguardDismissUtil keyguardDismissUtil = walletActivity.mKeyguardDismissUtil;
                            WalletActivity$$ExternalSyntheticLambda2 walletActivity$$ExternalSyntheticLambda2 = new WalletActivity$$ExternalSyntheticLambda2();
                            walletActivity$$ExternalSyntheticLambda2.f$0 = walletActivity;
                            VarHandle.storeStoreFence();
                            keyguardDismissUtil.executeWhenUnlocked(walletActivity$$ExternalSyntheticLambda2, false, true);
                            break;
                        } else {
                            uiEventLogger.log(WalletUiEvent.QAW_SHOW_ALL);
                            walletActivity.mActivityStarter.startActivity(walletActivity.mWalletClient.createWalletIntent(), true, null, true, walletActivity.mWalletClient.getUser());
                            walletActivity.finish();
                            break;
                        }
                    }
                } else {
                    Log.w("WalletActivity", "Unable to create wallet app intent.");
                    break;
                }
                break;
            default:
                int i2 = WalletActivity.$r8$clinit;
                Log.d("WalletActivity", "Wallet action button is clicked.");
                if (!walletActivity.mFalsingManager.isFalseTap(1)) {
                    walletActivity.mUiEventLogger.log(WalletUiEvent.QAW_UNLOCK_FROM_UNLOCK_BUTTON);
                    walletActivity.mKeyguardDismissUtil.executeWhenUnlocked(new WalletActivity$$ExternalSyntheticLambda3(), false, false);
                    break;
                } else {
                    Log.d("WalletActivity", "False tap detected on wallet action button.");
                    break;
                }
        }
    }
}
