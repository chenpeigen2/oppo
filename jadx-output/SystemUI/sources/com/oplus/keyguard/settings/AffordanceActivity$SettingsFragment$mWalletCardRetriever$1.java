package com.oplus.keyguard.settings;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.oplus.keyguard.settings.AffordanceActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceActivity$SettingsFragment$mWalletCardRetriever$1 implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
    public /* synthetic */ AffordanceActivity.SettingsFragment this$0;

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        AffordanceActivity.SettingsFragment settingsFragment = this.this$0;
        settingsFragment.mHasCard = false;
        settingsFragment.updatePreference("wallet");
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        this.this$0.mHasCard = !getWalletCardsResponse.getWalletCards().isEmpty();
        this.this$0.updatePreference("wallet");
    }
}
