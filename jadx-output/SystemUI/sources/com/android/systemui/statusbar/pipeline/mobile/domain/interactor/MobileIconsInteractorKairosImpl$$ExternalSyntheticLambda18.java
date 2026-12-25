package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda18 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SubscriptionModel subscriptionModel = (SubscriptionModel) obj;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(subscriptionModel.getProfileClass() != 1);
            case 1:
                return Boolean.valueOf(!subscriptionModel.isExclusivelyNonTerrestrial);
            default:
                return Integer.valueOf(subscriptionModel.getSubscriptionId());
        }
    }
}
