package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subId;
        String str;
        int i = this.$r8$classId;
        MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = this.f$0;
        switch (i) {
            case 0:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").carrierId";
                break;
            case 1:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").networkName";
                break;
            case 2:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").inflateSignalStrength";
                break;
            case 3:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").carrierName";
                break;
            case 4:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").isAllowedDuringAirplaneMode";
                break;
            case 5:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").hasPrioritizedNetworkCapabilities";
                break;
            case 6:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").allowNetworkSliceIndicator";
                break;
            case 7:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").isEmergencyOnly";
                break;
            case 8:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").isRoaming";
                break;
            case 9:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").operatorAlphaShort";
                break;
            case 10:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").isInService";
                break;
            case 11:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").primaryLevel";
                break;
            case 12:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").isNonTerrestrial";
                break;
            case 13:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").isGsm";
                break;
            case 14:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").cdmaLevel";
                break;
            case 15:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").satelliteLevel";
                break;
            case 16:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").dataConnectionState";
                break;
            case 17:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").dataActivityDirection";
                break;
            case 18:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").carrierNetworkChangeActive";
                break;
            case 19:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").resolvedNetworkType";
                break;
            case 20:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").numberOfLevels";
                break;
            case 21:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").dataEnabled";
                break;
            default:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = ").cdmaRoaming";
                break;
        }
        return ActionsConstraints$$ExternalSyntheticOutline0.m(subId, "MobileConnectionRepositoryKairosAdapter(subId=", str);
    }
}
