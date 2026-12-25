package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.net.ConnectivityManager;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl = (MobileConnectionRepositoryImpl) this.f$0;
                mobileConnectionRepositoryImpl.context.unregisterReceiver((MobileConnectionRepositoryImpl$networkName$1$receiver$1) this.f$1);
                break;
            case 1:
                MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl2 = (MobileConnectionRepositoryImpl) this.f$0;
                mobileConnectionRepositoryImpl2.telephonyManager.unregisterTelephonyCallback((MobileConnectionRepositoryImpl$callbackEvents$1$1$callback$1) this.f$1);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(mobileConnectionRepositoryImpl2.getSubId(), "unregisterTelephonyCallback subId:", " ", "MobileConnectionRepositoryImpl-->", "SystemUi--Statusbar");
                }
                break;
            default:
                ((ConnectivityManager) this.f$0).unregisterNetworkCallback((MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
