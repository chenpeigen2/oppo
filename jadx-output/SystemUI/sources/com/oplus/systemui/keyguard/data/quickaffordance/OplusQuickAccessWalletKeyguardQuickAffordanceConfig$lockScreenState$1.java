package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusQuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusQuickAccessWalletKeyguardQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusQuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1(OplusQuickAccessWalletKeyguardQuickAffordanceConfig oplusQuickAccessWalletKeyguardQuickAffordanceConfig, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusQuickAccessWalletKeyguardQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusQuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1 oplusQuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1 = new OplusQuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1(this.this$0, (Continuation) obj3);
        oplusQuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1.L$0 = (KeyguardQuickAffordanceConfig.LockScreenState) obj2;
        return oplusQuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KeyguardQuickAffordanceConfig.LockScreenState lockScreenState = (KeyguardQuickAffordanceConfig.LockScreenState) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (!this.this$0.isStartButtonShow() || this.this$0.isInBrickMode()) ? KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE : lockScreenState;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
