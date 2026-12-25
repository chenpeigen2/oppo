package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.wallet.controller.QuickAccessWalletController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusQuickAccessWalletKeyguardQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1(OplusQuickAccessWalletKeyguardQuickAffordanceConfig oplusQuickAccessWalletKeyguardQuickAffordanceConfig, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusQuickAccessWalletKeyguardQuickAffordanceConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1 oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1 = new OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1(this.this$0, continuation);
        oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1.L$0 = obj;
        return oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusQuickAccessWalletKeyguardQuickAffordanceConfig oplusQuickAccessWalletKeyguardQuickAffordanceConfig = this.this$0;
            OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1 oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1 = new OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1();
            oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1.this$0 = oplusQuickAccessWalletKeyguardQuickAffordanceConfig;
            VarHandle.storeStoreFence();
            ((QuickAccessWalletController) oplusQuickAccessWalletKeyguardQuickAffordanceConfig.walletController.get()).setupWalletChangeObservers(oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1, QuickAccessWalletController.WalletChangeEvent.WALLET_PREFERENCE_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE);
            ((QuickAccessWalletController) this.this$0.walletController.get()).updateWalletPreference();
            ((QuickAccessWalletController) this.this$0.walletController.get()).queryWalletCards(oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1, 1);
            OplusQuickAccessWalletKeyguardQuickAffordanceConfig oplusQuickAccessWalletKeyguardQuickAffordanceConfig2 = this.this$0;
            OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$$ExternalSyntheticLambda0 oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$$ExternalSyntheticLambda0 = new OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$$ExternalSyntheticLambda0();
            oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$$ExternalSyntheticLambda0.f$0 = oplusQuickAccessWalletKeyguardQuickAffordanceConfig2;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
