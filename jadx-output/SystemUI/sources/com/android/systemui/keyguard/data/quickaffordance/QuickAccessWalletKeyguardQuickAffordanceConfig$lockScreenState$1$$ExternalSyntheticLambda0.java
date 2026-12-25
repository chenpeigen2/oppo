package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.wallet.controller.QuickAccessWalletController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QuickAccessWalletKeyguardQuickAffordanceConfig f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.walletController.unregisterWalletChangeObservers(QuickAccessWalletController.WalletChangeEvent.WALLET_PREFERENCE_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_WALLET_APP_CHANGE);
        return Unit.INSTANCE;
    }
}
