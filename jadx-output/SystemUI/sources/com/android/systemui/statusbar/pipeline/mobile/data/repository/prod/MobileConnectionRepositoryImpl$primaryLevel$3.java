package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class MobileConnectionRepositoryImpl$primaryLevel$3 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MobileConnectionRepositoryImpl$primaryLevel$3 mobileConnectionRepositoryImpl$primaryLevel$3 = new MobileConnectionRepositoryImpl$primaryLevel$3(4, (Continuation) obj4);
        mobileConnectionRepositoryImpl$primaryLevel$3.L$0 = (CallbackEvent.OnSignalStrengthChanged) obj;
        mobileConnectionRepositoryImpl$primaryLevel$3.L$1 = (CallbackEvent.OnServiceStateChanged) obj2;
        mobileConnectionRepositoryImpl$primaryLevel$3.L$2 = (SubscriptionModel) obj3;
        return mobileConnectionRepositoryImpl$primaryLevel$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged = (CallbackEvent.OnSignalStrengthChanged) this.L$0;
        CallbackEvent.OnServiceStateChanged onServiceStateChanged = (CallbackEvent.OnServiceStateChanged) this.L$1;
        SubscriptionModel subscriptionModel = (SubscriptionModel) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(subscriptionModel != null ? OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().getLevel(onServiceStateChanged.getServiceState(), onSignalStrengthChanged.getSignalStrength(), subscriptionModel.getPhoneId()) : onSignalStrengthChanged.getSignalStrength().getLevel());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
