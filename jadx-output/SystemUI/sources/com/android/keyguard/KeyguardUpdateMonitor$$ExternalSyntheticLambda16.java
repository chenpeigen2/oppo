package com.android.keyguard;

import android.os.ParcelUuid;
import android.telephony.SubscriptionInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda16 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ParcelUuid f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ KeyguardUpdateMonitor$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ParcelUuid parcelUuid = this.f$0;
                int i = this.f$1;
                SubscriptionInfo subscriptionInfo = (SubscriptionInfo) obj;
                int i2 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                if (parcelUuid.equals(subscriptionInfo.getGroupUuid()) && subscriptionInfo.getSubscriptionId() != i) {
                    break;
                }
                break;
            default:
                ParcelUuid parcelUuid2 = this.f$0;
                int i3 = this.f$1;
                SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) obj;
                int i4 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                if (parcelUuid2.equals(subscriptionInfo2.getGroupUuid()) && subscriptionInfo2.getSubscriptionId() != i3) {
                    break;
                }
                break;
        }
        return true;
    }
}
