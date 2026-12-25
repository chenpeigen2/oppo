package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj2;
        DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) obj3;
        boolean z = defaultConnectionModel.getCarrierMerged().isDefault || defaultConnectionModel.getWifi().isDefault || ((Boolean) obj4).booleanValue();
        if ((wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged) && z) {
            return Integer.valueOf(((WifiNetworkModel.CarrierMerged) wifiNetworkModel).getSubscriptionId());
        }
        return null;
    }
}
