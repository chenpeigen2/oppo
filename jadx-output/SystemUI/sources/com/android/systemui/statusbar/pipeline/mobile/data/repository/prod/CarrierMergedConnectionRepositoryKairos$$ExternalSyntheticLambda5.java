package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.jvm.functions.Function4;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5 implements Function4 {
    public /* synthetic */ CarrierMergedConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        CarrierMergedConnectionRepositoryKairos carrierMergedConnectionRepositoryKairos = this.f$0;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj4;
        if (!zBooleanValue || !zBooleanValue2 || !(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged)) {
            return null;
        }
        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) wifiNetworkModel;
        if (carrierMerged.getSubscriptionId() == carrierMergedConnectionRepositoryKairos.getSubId()) {
            return carrierMerged;
        }
        Log.w("CarrierMergedConnectionRepository", StringsKt__IndentKt.trimMargin(MutableVectorKt$$ExternalSyntheticOutline0.m("Connection repo subId=", carrierMergedConnectionRepositoryKairos.getSubId(), carrierMerged.getSubscriptionId(), " does not equal wifi repo\n                            | subId=", "; not showing carrier merged"), "|"));
        return null;
    }
}
