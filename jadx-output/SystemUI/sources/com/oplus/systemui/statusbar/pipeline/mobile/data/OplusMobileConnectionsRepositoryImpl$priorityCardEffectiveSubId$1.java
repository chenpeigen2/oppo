package com.oplus.systemui.statusbar.pipeline.mobile.data;

import android.telephony.SubscriptionManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1(OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusMobileConnectionsRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        OplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1 oplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1 = new OplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1(this.this$0, (Continuation) obj4);
        oplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1.L$0 = (Integer) obj;
        oplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1.I$0 = iIntValue;
        return oplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Integer num = (Integer) this.L$0;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getClass();
        if (i >= 3 && num != null && (iIntValue = num.intValue()) >= 0) {
            int subscriptionId = SubscriptionManager.getSubscriptionId(iIntValue);
            Integer numValueOf = Integer.valueOf(subscriptionId);
            if (subscriptionId != -1) {
                return numValueOf;
            }
        }
        return null;
    }
}
