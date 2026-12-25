package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullMobileConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subId;
        String str;
        int i = this.$r8$classId;
        FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos = this.f$0;
        switch (i) {
            case 0:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").operatorAlphaShort";
                break;
            case 1:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").dataActivityDirection";
                break;
            case 2:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").isNonTerrestrial";
                break;
            case 3:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").dataConnectionState";
                break;
            case 4:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").isGsm";
                break;
            case 5:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").isRoaming";
                break;
            case 6:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").isCarrierMerged";
                break;
            case 7:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").dumpCache";
                break;
            case 8:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").primaryLevel";
                break;
            case 9:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").carrierNetworkChangeActive";
                break;
            case 10:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").isInService";
                break;
            case 11:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").resolvedNetworkType";
                break;
            case 12:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").carrierName";
                break;
            case 13:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").satelliteLevel";
                break;
            case 14:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").dataEnabled";
                break;
            case 15:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").inflateSignalStrength";
                break;
            case 16:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").cdmaLevel";
                break;
            case 17:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").activeRepo";
                break;
            case 18:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").allowNetworkSliceIndicator";
                break;
            case 19:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").networkName";
                break;
            default:
                subId = fullMobileConnectionRepositoryKairos.getSubId();
                str = ").isEmergencyOnly";
                break;
        }
        return ActionsConstraints$$ExternalSyntheticOutline0.m(subId, "FullMobileConnectionRepositoryKairos(subId=", str);
    }
}
