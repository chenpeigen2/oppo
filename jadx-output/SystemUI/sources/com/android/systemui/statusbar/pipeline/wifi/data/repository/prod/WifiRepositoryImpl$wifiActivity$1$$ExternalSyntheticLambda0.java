package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiRepositoryImpl$wifiActivity$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WifiRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ WifiRepositoryImpl$wifiActivity$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                WifiRepositoryImpl wifiRepositoryImpl = this.f$0;
                wifiRepositoryImpl.wifiManager.unregisterTrafficStateCallback((WifiRepositoryImpl$wifiActivity$1$callback$1) this.f$1);
                break;
            default:
                WifiRepositoryImpl wifiRepositoryImpl2 = this.f$0;
                wifiRepositoryImpl2.wifiManager.unregisterScanResultsCallback((WifiRepositoryImpl$wifiScanResults$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
