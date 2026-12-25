package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconInteractorKairos f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subscriptionId;
        String str;
        int i = this.$r8$classId;
        MobileIconInteractorKairos mobileIconInteractorKairos = this.f$0;
        switch (i) {
            case 0:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").activity";
                break;
            case 1:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isDataConnected";
                break;
            case 2:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isInService";
                break;
            case 3:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isEmergencyOnly";
                break;
            case 4:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isDataEnabled";
                break;
            case 5:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").alwaysShowDataRatIcon";
                break;
            case 6:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").signalLevelIcon";
                break;
            case 7:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").networkTypeIconGroup";
                break;
            case 8:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").showSliceAttribution";
                break;
            case 9:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isNonTerrestrial";
                break;
            case 10:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").networkName";
                break;
            case 11:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").carrierName";
                break;
            case 12:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isSingleCarrier";
                break;
            case 13:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isRoaming";
                break;
            case 14:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isForceHidden";
                break;
            case 15:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").isAllowedDuringAirplaneMode";
                break;
            case 16:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").carrierNetworkChangeActive";
                break;
            default:
                subscriptionId = mobileIconInteractorKairos.getSubscriptionId();
                str = ").mobileIsDefault";
                break;
        }
        return ActionsConstraints$$ExternalSyntheticOutline0.m(subscriptionId, "MobileIconInteractorKairosAdapter(subId=", str);
    }
}
