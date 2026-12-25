package com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.util.Log;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusMobileIconInteractorImpl$oplusIsLteType$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusMobileIconInteractorImpl$oplusIsLteType$1 oplusMobileIconInteractorImpl$oplusIsLteType$1 = new OplusMobileIconInteractorImpl$oplusIsLteType$1(3, (Continuation) obj3);
        oplusMobileIconInteractorImpl$oplusIsLteType$1.L$0 = (NetworkTypeIconModel) obj;
        oplusMobileIconInteractorImpl$oplusIsLteType$1.L$1 = (SubscriptionModel) obj2;
        return oplusMobileIconInteractorImpl$oplusIsLteType$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NetworkTypeIconModel networkTypeIconModel = (NetworkTypeIconModel) this.L$0;
        SubscriptionModel subscriptionModel = (SubscriptionModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Integer numBoxInt = subscriptionModel != null ? Boxing.boxInt(subscriptionModel.getPhoneId()) : null;
            Log.d("SystemUi--Statusbar", "OplusMobileIconInteractorImpl-->".concat("oplusIsLteType:" + numBoxInt + ", name:" + networkTypeIconModel.getName()));
        }
        return Boxing.boxBoolean(ArraysKt___ArraysKt.contains(OplusMobileIconInteractorImpl.lteTelephonyIcons, Boxing.boxInt(networkTypeIconModel.getIconId())));
    }
}
