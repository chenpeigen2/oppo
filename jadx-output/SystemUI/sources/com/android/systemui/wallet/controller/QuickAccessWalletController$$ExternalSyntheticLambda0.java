package com.android.systemui.wallet.controller;

import android.app.role.OnRoleHoldersChangedListener;
import android.os.UserHandle;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class QuickAccessWalletController$$ExternalSyntheticLambda0 implements OnRoleHoldersChangedListener {
    public /* synthetic */ QuickAccessWalletController f$0;
    public /* synthetic */ QuickAccessWalletClient.OnWalletCardsRetrievedCallback f$1;

    public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
        QuickAccessWalletController quickAccessWalletController = this.f$0;
        QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback = this.f$1;
        if (str.equals("android.app.role.WALLET")) {
            Executor executor = quickAccessWalletController.mExecutor;
            QuickAccessWalletController$$ExternalSyntheticLambda2 quickAccessWalletController$$ExternalSyntheticLambda2 = new QuickAccessWalletController$$ExternalSyntheticLambda2(0);
            quickAccessWalletController$$ExternalSyntheticLambda2.f$0 = quickAccessWalletController;
            quickAccessWalletController$$ExternalSyntheticLambda2.f$1 = onWalletCardsRetrievedCallback;
            VarHandle.storeStoreFence();
            executor.execute(quickAccessWalletController$$ExternalSyntheticLambda2);
        }
    }
}
