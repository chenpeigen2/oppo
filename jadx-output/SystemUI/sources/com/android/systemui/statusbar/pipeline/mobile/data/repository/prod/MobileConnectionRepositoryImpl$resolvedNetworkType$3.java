package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyDisplayInfo;
import android.util.Log;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class MobileConnectionRepositoryImpl$resolvedNetworkType$3 extends SuspendLambda implements Function6 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ MobileConnectionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryImpl$resolvedNetworkType$3(MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl, Continuation continuation) {
        super(6, continuation);
        this.this$0 = mobileConnectionRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int iIntValue = ((Number) obj4).intValue();
        ((Boolean) obj5).booleanValue();
        MobileConnectionRepositoryImpl$resolvedNetworkType$3 mobileConnectionRepositoryImpl$resolvedNetworkType$3 = new MobileConnectionRepositoryImpl$resolvedNetworkType$3(this.this$0, (Continuation) obj6);
        mobileConnectionRepositoryImpl$resolvedNetworkType$3.L$0 = (CallbackEvent.OnDisplayInfoChanged) obj;
        mobileConnectionRepositoryImpl$resolvedNetworkType$3.L$1 = (CallbackEvent.OnServiceStateChanged) obj2;
        mobileConnectionRepositoryImpl$resolvedNetworkType$3.L$2 = (SubscriptionModel) obj3;
        mobileConnectionRepositoryImpl$resolvedNetworkType$3.I$0 = iIntValue;
        return mobileConnectionRepositoryImpl$resolvedNetworkType$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged = (CallbackEvent.OnDisplayInfoChanged) this.L$0;
        CallbackEvent.OnServiceStateChanged onServiceStateChanged = (CallbackEvent.OnServiceStateChanged) this.L$1;
        SubscriptionModel subscriptionModel = (SubscriptionModel) this.L$2;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (subscriptionModel != null) {
            MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl = this.this$0;
            int phoneId = subscriptionModel.getPhoneId();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                int subId = mobileConnectionRepositoryImpl.getSubId();
                TelephonyDisplayInfo telephonyDisplayInfo = onDisplayInfoChanged.getTelephonyDisplayInfo();
                int voiceRegState = onServiceStateChanged.getServiceState().getVoiceRegState();
                int dataRegState = onServiceStateChanged.getServiceState().getDataRegState();
                StringBuilder sb = new StringBuilder("subId:");
                sb.append(subId);
                sb.append("  telephonyDisplayInfo:");
                sb.append(telephonyDisplayInfo);
                sb.append(" serviceState voice:");
                Log.d("SystemUi--Statusbar", NotificationPanelViewController$$ExternalSyntheticOutline0.m(voiceRegState, dataRegState, " data:", "MobileConnectionRepositoryImpl-->", sb));
            }
            Object overrideNetworkType = phoneId < 0 ? ResolvedNetworkType.UnknownNetworkType.INSTANCE : new ResolvedNetworkType.OverrideNetworkType(OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().getIconKeyEx(phoneId, onDisplayInfoChanged.getTelephonyDisplayInfo(), onServiceStateChanged.getServiceState(), i));
            if (overrideNetworkType != null) {
                return overrideNetworkType;
            }
        }
        return ResolvedNetworkType.UnknownNetworkType.INSTANCE;
    }
}
