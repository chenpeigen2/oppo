package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionsRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl = this.f$0;
                mobileConnectionsRepositoryImpl.keyguardUpdateMonitor.removeCallback((MobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1) this.f$1);
                break;
            case 1:
                MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl2 = this.f$0;
                mobileConnectionsRepositoryImpl2.telephonyManager.unregisterTelephonyCallback((MobileConnectionsRepositoryImpl$activeMobileDataSubscriptionId$1$callback$1) this.f$1);
                break;
            default:
                MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl3 = this.f$0;
                mobileConnectionsRepositoryImpl3.subscriptionManager.removeOnSubscriptionsChangedListener((MobileConnectionsRepositoryImpl$mobileSubscriptionsChangeEvent$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
