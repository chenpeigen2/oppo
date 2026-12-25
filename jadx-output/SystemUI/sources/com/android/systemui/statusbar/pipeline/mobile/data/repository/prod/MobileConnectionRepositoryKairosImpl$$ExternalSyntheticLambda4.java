package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl f$0;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = this.f$0;
        switch (i) {
            case 0:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(9)), 0, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.satelliteLevel"));
            case 1:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(18)), null, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.serviceState"));
            case 2:
                return MobileConnectionRepositoryKairosImpl.m6807$r8$lambda$NIFX1F96GVcNI9sdsM2DxvYHEY(mobileConnectionRepositoryKairosImpl);
            case 3:
                return MobileConnectionRepositoryKairosImpl.$r8$lambda$2L44xoWFov0tZzREPBNiHapf22k(mobileConnectionRepositoryKairosImpl, (BuildScope) obj);
            case 4:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(19)), Boolean.valueOf(mobileConnectionRepositoryKairosImpl.telephonyManager.isDataConnectionAllowed()), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.dataEnabled"));
            case 5:
                return StateKt.map(((BuildScope) obj).foldState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(14)), SetsKt__SetsKt.emptySet(), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.isInEcmMode"), new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda31(1)), new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(16));
            case 6:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(10)), null, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.displayInfo"));
            case 7:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(21)), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.carrierRoamingNtnActive"));
            case 8:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(20)), null, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.signalStrength"));
            case 9:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(11)), DataConnectionState.Disconnected, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.dataConnectionState"));
            case 10:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(12)), new DataActivityModel(false, false), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.dataActivityDirection"));
            case 11:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(17)), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.carrierNetworkChangeActive"));
            default:
                return ((BuildScope) obj).holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(13)), null, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.telephonyDisplayInfo"));
        }
    }
}
