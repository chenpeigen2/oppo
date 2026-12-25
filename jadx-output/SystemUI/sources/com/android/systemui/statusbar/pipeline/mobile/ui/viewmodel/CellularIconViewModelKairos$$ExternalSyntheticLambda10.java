package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CellularIconViewModelKairos$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CellularIconViewModelKairos f$0;

    public /* synthetic */ CellularIconViewModelKairos$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subscriptionId;
        String str;
        int i = this.$r8$classId;
        CellularIconViewModelKairos cellularIconViewModelKairos = this.f$0;
        switch (i) {
            case 0:
                subscriptionId = cellularIconViewModelKairos.getSubscriptionId();
                str = ").roaming";
                break;
            case 1:
                subscriptionId = cellularIconViewModelKairos.getSubscriptionId();
                str = ").isAirplaneMode";
                break;
            default:
                subscriptionId = cellularIconViewModelKairos.getSubscriptionId();
                str = ").filteredSubscriptions";
                break;
        }
        return ActionsConstraints$$ExternalSyntheticOutline0.m(subscriptionId, "CellularIconViewModelKairos(subId=", str);
    }
}
