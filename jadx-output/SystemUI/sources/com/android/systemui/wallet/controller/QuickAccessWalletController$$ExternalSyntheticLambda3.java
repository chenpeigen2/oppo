package com.android.systemui.wallet.controller;

import android.app.PendingIntent;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class QuickAccessWalletController$$ExternalSyntheticLambda3 implements QuickAccessWalletClient.GesturePendingIntentCallback {
    public /* synthetic */ QuickAccessWalletController f$0;
    public /* synthetic */ ActivityStarter f$1;

    public final void onGesturePendingIntentRetrieved(PendingIntent pendingIntent) {
        QuickAccessWalletController quickAccessWalletController = this.f$0;
        ActivityStarter activityStarter = this.f$1;
        if (pendingIntent != null) {
            activityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, null, null);
        } else {
            quickAccessWalletController.startQuickAccessUiIntent(activityStarter, null, true);
        }
    }
}
