package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$isAnySimSecure$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$0;
                mobileConnectionsRepositoryKairosImpl.keyguardUpdateMonitor.removeCallback((MobileConnectionsRepositoryKairosImpl$isAnySimSecure$1$1$callback$1) this.f$1);
                break;
            case 1:
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl2 = this.f$0;
                mobileConnectionsRepositoryKairosImpl2.subscriptionManager.removeOnSubscriptionsChangedListener((MobileConnectionsRepositoryKairosImpl$mobileSubscriptionsChangeEvent$1$1$callback$1) this.f$1);
                break;
            default:
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl3 = this.f$0;
                mobileConnectionsRepositoryKairosImpl3.telephonyManager.unregisterTelephonyCallback((MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
