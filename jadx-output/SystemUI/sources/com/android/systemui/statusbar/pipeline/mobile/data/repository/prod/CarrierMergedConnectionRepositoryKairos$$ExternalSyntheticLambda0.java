package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((BuildScope) obj).toState(((CarrierMergedConnectionRepositoryKairos) obj2).wifiRepository.isWifiEnabled(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.isWifiEnabled"));
            case 1:
                return ((BuildScope) obj).toState(((CarrierMergedConnectionRepositoryKairos) obj2).wifiRepository.getWifiActivity(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.dataActivityDirection"));
            case 2:
                return ((BuildScope) obj).toState(((CarrierMergedConnectionRepositoryKairos) obj2).wifiRepository.isWifiDefault(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.isWifiDefault"));
            case 3:
                return ((BuildScope) obj).toState(((CarrierMergedConnectionRepositoryKairos) obj2).wifiRepository.getWifiNetwork(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.wifiNetwork"));
            default:
                return ((BuildScope) obj).toState(((SystemUiCarrierConfig) obj2).getShouldInflateSignalStrength(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.inflateSignalStrength"));
        }
    }
}
