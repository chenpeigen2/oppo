package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.wallet.controller.QuickAccessWalletController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusQuickAccessWalletKeyguardQuickAffordanceConfig f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((QuickAccessWalletController) this.f$0.walletController.get()).unregisterWalletChangeObservers(QuickAccessWalletController.WalletChangeEvent.WALLET_PREFERENCE_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE);
        return Unit.INSTANCE;
    }
}
