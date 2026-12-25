package com.oplus.charge.viewmodel;

import android.content.Context;
import android.provider.Settings;
import com.oplus.charge.util.ChargeLogUtil;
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
final class OplusChargeAnimImpl$singleChargeSpeedUp$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusChargeAnimImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusChargeAnimImpl$singleChargeSpeedUp$1(OplusChargeAnimImpl oplusChargeAnimImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusChargeAnimImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusChargeAnimImpl$singleChargeSpeedUp$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusChargeAnimImpl$singleChargeSpeedUp$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Context context = this.this$0.getContext();
        if (context != null) {
            ChargeLogUtil.i(OplusChargeAnimImpl.TAG, "singleChargeSpeedUp write single_speed_charge_state");
            Settings.System.putIntForUser(context.getContentResolver(), "single_speed_charge_state", 1, 0);
        }
        return Unit.INSTANCE;
    }
}
