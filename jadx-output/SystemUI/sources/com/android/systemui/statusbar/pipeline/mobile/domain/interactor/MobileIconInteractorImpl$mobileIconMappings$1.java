package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MobileIconInteractorImpl$mobileIconMappings$1 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ MobileIconInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileIconInteractorImpl$mobileIconMappings$1(MobileIconInteractorImpl mobileIconInteractorImpl, Continuation continuation) {
        super(6, continuation);
        this.this$0 = mobileIconInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        ((Boolean) obj3).booleanValue();
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        MobileIconInteractorImpl$mobileIconMappings$1 mobileIconInteractorImpl$mobileIconMappings$1 = new MobileIconInteractorImpl$mobileIconMappings$1(this.this$0, (Continuation) obj6);
        mobileIconInteractorImpl$mobileIconMappings$1.L$0 = (Map) obj;
        mobileIconInteractorImpl$mobileIconMappings$1.L$1 = (SubscriptionModel) obj4;
        mobileIconInteractorImpl$mobileIconMappings$1.Z$0 = zBooleanValue;
        return mobileIconInteractorImpl$mobileIconMappings$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<String, ? extends SignalIcon$MobileIconGroup> map = (Map) this.L$0;
        SubscriptionModel subscriptionModel = (SubscriptionModel) this.L$1;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int phoneId = subscriptionModel != null ? subscriptionModel.getPhoneId() : -1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("MobileIconInteractor-->", "SystemUi--Statusbar", FloatList$$ExternalSyntheticOutline0.m("mobileIconMappings phoneId:", phoneId, map.size(), " mapsize: ", ", oplusFeatureChange:"), z);
        }
        if (phoneId >= 0 && map.size() > 0) {
            return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().mapCustomizeIconSets(map, phoneId, ((Boolean) this.this$0.isRoaming().getValue()).booleanValue());
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "MobileIconInteractor-->mobileIconMappings cust default");
        }
        return map;
    }
}
