package com.android.keyguard;

import android.telephony.SubscriptionInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda6 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) obj;
        switch (this.$r8$classId) {
            case 0:
                int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                return subscriptionInfo.getGroupUuid() != null;
            case 1:
                int i2 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                return (subscriptionInfo.getProfileClass() == 1 || subscriptionInfo.getSubscriptionType() == 1) ? false : true;
            case 2:
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                return !subscriptionInfo.isOpportunistic();
            default:
                return subscriptionInfo.isOpportunistic();
        }
    }
}
