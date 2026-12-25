package com.android.systemui.wallet.ui;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.util.Log;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WalletView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ WalletCardViewInfo f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws PendingIntent.CanceledException {
        WalletCardViewInfo walletCardViewInfo = this.f$0;
        int i = WalletView.$r8$clinit;
        try {
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            walletCardViewInfo.getPendingIntent().send(broadcastOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException unused) {
            Log.w("WalletView", "Error sending pending intent for wallet card.");
        }
    }
}
