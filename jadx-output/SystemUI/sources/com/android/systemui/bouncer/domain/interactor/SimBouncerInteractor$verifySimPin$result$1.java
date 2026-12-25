package com.android.systemui.bouncer.domain.interactor;

import android.telephony.TelephonyManager;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SimBouncerInteractor$verifySimPin$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $input;
    final /* synthetic */ int $subscriptionId;
    int label;
    final /* synthetic */ SimBouncerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimBouncerInteractor$verifySimPin$result$1(int i, SimBouncerInteractor simBouncerInteractor, String str, Continuation continuation) {
        super(2, continuation);
        this.$subscriptionId = i;
        this.this$0 = simBouncerInteractor;
        this.$input = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SimBouncerInteractor$verifySimPin$result$1(this.$subscriptionId, this.this$0, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SimBouncerInteractor$verifySimPin$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        TelephonyManager telephonyManagerCreateForSubscriptionId = this.this$0.telephonyManager.createForSubscriptionId(this.$subscriptionId);
        if (telephonyManagerCreateForSubscriptionId == null) {
            Log.w("BouncerSimInteractor", "Null telephonyManager, cannot validate SimPin");
            return null;
        }
        try {
            return telephonyManagerCreateForSubscriptionId.supplyIccLockPin(this.$input);
        } catch (IllegalStateException e) {
            Log.e("BouncerSimInteractor", "Error calling supplyIccLockPin", e);
            return null;
        }
    }
}
