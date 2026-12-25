package com.android.keyguard;

import android.os.ParcelUuid;
import android.telephony.SubscriptionInfo;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda9 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ KeyguardUpdateMonitor$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                SubscriptionInfo subscriptionInfo = (SubscriptionInfo) obj;
                int i2 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                if (((ParcelUuid) obj2).equals(subscriptionInfo.getGroupUuid()) && subscriptionInfo.isOpportunistic()) {
                    break;
                }
                break;
            case 1:
                SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) obj;
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                if (((ParcelUuid) obj2).equals(subscriptionInfo2.getGroupUuid()) && subscriptionInfo2.isOpportunistic()) {
                    break;
                }
                break;
            default:
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) obj2;
                int i4 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                if (((WeakReference) obj).get() == keyguardUpdateMonitorCallback) {
                    break;
                }
                break;
        }
        return true;
    }
}
