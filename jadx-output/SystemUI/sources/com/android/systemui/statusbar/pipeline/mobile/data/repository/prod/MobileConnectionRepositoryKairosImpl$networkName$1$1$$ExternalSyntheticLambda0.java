package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.net.ConnectivityManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = (MobileConnectionRepositoryKairosImpl) this.f$0;
                mobileConnectionRepositoryKairosImpl.context.unregisterReceiver((MobileConnectionRepositoryKairosImpl$networkName$1$1$receiver$1) this.f$1);
                break;
            case 1:
                MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl2 = (MobileConnectionRepositoryKairosImpl) this.f$0;
                mobileConnectionRepositoryKairosImpl2.telephonyManager.unregisterTelephonyCallback((MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1) this.f$1);
                break;
            default:
                ((ConnectivityManager) this.f$0).unregisterNetworkCallback((MobileConnectionRepositoryKairosImpl$hasPrioritizedNetworkCapabilities$1$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
