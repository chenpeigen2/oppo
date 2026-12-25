package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyDisplayInfo;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                return MobileConnectionRepositoryKairosImpl.$r8$lambda$aJSfeZorLMHmXufVC2hs54XAsd8((MobileConnectionRepositoryKairosImpl) obj3, (TelephonyDisplayInfo) obj2);
            case 1:
                return Boolean.valueOf(MobileConnectionRepositoryKairosImpl.m6810$r8$lambda$lMUlsFoUaK9sAB8Ek7lTiXyN_Y((MobileConnectionRepositoryKairosImpl) obj3, (TransactionScope) obj));
            default:
                SubscriptionModel subscriptionModel = (SubscriptionModel) obj2;
                return subscriptionModel != null ? new NetworkNameModel.SubscriptionDerived(subscriptionModel.getCarrierName()) : (NetworkNameModel) obj3;
        }
    }
}
