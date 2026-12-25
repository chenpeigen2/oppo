package com.oplus.systemui.keyguard.data.quickaffordance;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1 implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusQuickAccessWalletKeyguardQuickAffordanceConfig this$0;

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        Log.e("OplusQuickAccessWalletKeyguardQuickAffordanceConfig", "Wallet card retrieval error, message: \"" + ((Object) getWalletCardsError.getMessage()) + "\"");
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE, "OplusQuickAccessWalletKeyguardQuickAffordanceConfig", "updated state");
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        boolean z = false;
        if (getWalletCardsResponse.getWalletCards() != null && (!r5.isEmpty())) {
            z = true;
        }
        ChannelExt channelExt = ChannelExt.INSTANCE;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        boolean z2 = ((QuickAccessWalletController) this.this$0.walletController.get()).mWalletEnabled;
        ((QuickAccessWalletController) this.this$0.walletController.get()).getWalletClient().getTileIcon();
        channelExt.trySendWithFailureLogging(producerScope, (z2 && z) ? new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_pay_new, new ContentDescription.Resource(R.string.accessibility_wallet_button))) : KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE, "OplusQuickAccessWalletKeyguardQuickAffordanceConfig", "updated state");
    }
}
