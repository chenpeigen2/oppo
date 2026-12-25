package com.android.systemui.wallet.ui;

import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WalletActivity$$ExternalSyntheticLambda2 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ WalletActivity f$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        WalletActivity walletActivity = this.f$0;
        walletActivity.mUiEventLogger.log(WalletUiEvent.QAW_SHOW_ALL);
        walletActivity.mActivityStarter.startActivity(walletActivity.mWalletClient.createWalletIntent(), true, null, true, walletActivity.mWalletClient.getUser());
        walletActivity.finish();
        return false;
    }
}
