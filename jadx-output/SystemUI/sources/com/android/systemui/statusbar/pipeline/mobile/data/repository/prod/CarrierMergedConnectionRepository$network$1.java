package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class CarrierMergedConnectionRepository$network$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ CarrierMergedConnectionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarrierMergedConnectionRepository$network$1(CarrierMergedConnectionRepository carrierMergedConnectionRepository, Continuation continuation) {
        super(4, continuation);
        this.this$0 = carrierMergedConnectionRepository;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        CarrierMergedConnectionRepository$network$1 carrierMergedConnectionRepository$network$1 = new CarrierMergedConnectionRepository$network$1(this.this$0, (Continuation) obj4);
        carrierMergedConnectionRepository$network$1.Z$0 = zBooleanValue;
        carrierMergedConnectionRepository$network$1.Z$1 = zBooleanValue2;
        carrierMergedConnectionRepository$network$1.L$0 = (WifiNetworkModel) obj3;
        return carrierMergedConnectionRepository$network$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!z || !z2 || !(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged)) {
            return null;
        }
        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) wifiNetworkModel;
        if (carrierMerged.getSubscriptionId() == this.this$0.getSubId()) {
            return carrierMerged;
        }
        Log.w("CarrierMergedConnectionRepository", MutableVectorKt$$ExternalSyntheticOutline0.m("Connection repo subId=", this.this$0.getSubId(), carrierMerged.getSubscriptionId(), " does not equal wifi repo subId=", "; not showing carrier merged"));
        return null;
    }
}
