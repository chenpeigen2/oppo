package com.android.keyguard;

import android.telephony.SubscriptionInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda15 implements Predicate {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f$0;
        int i2 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
        return ((SubscriptionInfo) obj).getSubscriptionId() == i;
    }
}
