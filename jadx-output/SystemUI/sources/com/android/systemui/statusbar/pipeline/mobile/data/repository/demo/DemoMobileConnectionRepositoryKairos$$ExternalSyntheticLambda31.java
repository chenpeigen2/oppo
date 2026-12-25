package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subId;
        String str;
        int i = this.$r8$classId;
        DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$0;
        switch (i) {
            case 0:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").dataConnectionState";
                break;
            case 1:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").inflateSignalStrength::logDiffs";
                break;
            case 2:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").dataConnectionState::logDiffs";
                break;
            case 3:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").carrierNetworkChangeActive";
                break;
            case 4:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").lastMobileEvent";
                break;
            case 5:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").isNonTerrestrial";
                break;
            case 6:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").isNonTerrestrial::logDiffs";
                break;
            case 7:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").satelliteLevel";
                break;
            case 8:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").lastEvent";
                break;
            case 9:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").resolvedNetworkType";
                break;
            case 10:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").defaultNumberOfLevels";
                break;
            case 11:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").isInService";
                break;
            case 12:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").dataActivityDirection";
                break;
            case 13:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").primaryLevel";
                break;
            case 14:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").carrierId";
                break;
            case 15:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").isRoaming";
                break;
            case 16:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").cdmaLevel";
                break;
            default:
                subId = demoMobileConnectionRepositoryKairos.getSubId();
                str = ").operatorAlphaShort";
                break;
        }
        return ActionsConstraints$$ExternalSyntheticOutline0.m(subId, "DemoMobileConnectionRepositoryKairos(subId=", str);
    }
}
