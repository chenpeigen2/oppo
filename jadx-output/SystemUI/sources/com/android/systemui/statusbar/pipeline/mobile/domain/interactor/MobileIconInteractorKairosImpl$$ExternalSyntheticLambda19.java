package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconInteractorKairosImpl$$ExternalSyntheticLambda19 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconInteractorKairosImpl f$0;

    public /* synthetic */ MobileIconInteractorKairosImpl$$ExternalSyntheticLambda19(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subscriptionId;
        String str;
        int i = this.$r8$classId;
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = this.f$0;
        switch (i) {
            case 0:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = ").networkTypeIconGroup";
                break;
            case 1:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = ").signalLevelIcon";
                break;
            default:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = ").isDataConnected";
                break;
        }
        return ActionsConstraints$$ExternalSyntheticOutline0.m(subscriptionId, "MobileIconInteractorKairosImpl(subId=", str);
    }
}
