package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.util.Log;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class MobileConnectionRepositoryImpl$displayInfoNetworkType$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ MobileConnectionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryImpl$displayInfoNetworkType$2(MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = mobileConnectionRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MobileConnectionRepositoryImpl$displayInfoNetworkType$2 mobileConnectionRepositoryImpl$displayInfoNetworkType$2 = new MobileConnectionRepositoryImpl$displayInfoNetworkType$2(this.this$0, (Continuation) obj3);
        mobileConnectionRepositoryImpl$displayInfoNetworkType$2.L$0 = (CallbackEvent.OnDisplayInfoChanged) obj;
        mobileConnectionRepositoryImpl$displayInfoNetworkType$2.L$1 = (SubscriptionModel) obj2;
        return mobileConnectionRepositoryImpl$displayInfoNetworkType$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged = (CallbackEvent.OnDisplayInfoChanged) this.L$0;
        SubscriptionModel subscriptionModel = (SubscriptionModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int networkType = 0;
        if (subscriptionModel != null) {
            MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl = this.this$0;
            int phoneId = subscriptionModel.getPhoneId();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "MobileConnectionRepositoryImpl-->".concat("displayInfoNetworkType subId:" + mobileConnectionRepositoryImpl.getSubId() + ",telephonyDisplayInfo:" + onDisplayInfoChanged.getTelephonyDisplayInfo()));
            }
            if (phoneId >= 0) {
                networkType = onDisplayInfoChanged.getTelephonyDisplayInfo().getNetworkType();
            }
        }
        return Boxing.boxInt(networkType);
    }
}
