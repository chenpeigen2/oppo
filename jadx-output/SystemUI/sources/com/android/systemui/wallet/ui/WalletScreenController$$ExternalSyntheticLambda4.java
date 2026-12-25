package com.android.systemui.wallet.ui;

import android.content.Intent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WalletScreenController$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public /* synthetic */ WalletScreenController f$0;
    public /* synthetic */ Intent f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WalletScreenController walletScreenController = this.f$0;
        walletScreenController.mActivityStarter.startActivity(this.f$1, true);
    }
}
