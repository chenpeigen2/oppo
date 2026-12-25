package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class MobileConnectionsRepositoryImpl$carrierMergedSubId$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        MobileConnectionsRepositoryImpl$carrierMergedSubId$1 mobileConnectionsRepositoryImpl$carrierMergedSubId$1 = new MobileConnectionsRepositoryImpl$carrierMergedSubId$1(4, (Continuation) obj4);
        mobileConnectionsRepositoryImpl$carrierMergedSubId$1.L$0 = (WifiNetworkModel) obj;
        mobileConnectionsRepositoryImpl$carrierMergedSubId$1.L$1 = (DefaultConnectionModel) obj2;
        mobileConnectionsRepositoryImpl$carrierMergedSubId$1.Z$0 = zBooleanValue;
        return mobileConnectionsRepositoryImpl$carrierMergedSubId$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) this.L$0;
        DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) this.L$1;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z2 = defaultConnectionModel.getCarrierMerged().isDefault || defaultConnectionModel.getWifi().isDefault || z;
        if ((wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged) && z2) {
            return Boxing.boxInt(((WifiNetworkModel.CarrierMerged) wifiNetworkModel).getSubscriptionId());
        }
        return null;
    }
}
