package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.kairos.StateKt;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$0;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$0;
        switch (i) {
            case 0:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$kXaa8Z0nLL84lGDXG4G3asmEWyY(mobileConnectionsRepositoryKairosImpl);
            case 1:
                return ((Boolean) obj2).booleanValue() ? StateKt.stateOf(Boolean.TRUE) : StateKt.flatMap(mobileConnectionsRepositoryKairosImpl.getMobileConnectionsBySubId(), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(8));
            case 2:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$86j247zOpWiZKtYr2fytj2Cw5y4(mobileConnectionsRepositoryKairosImpl, (Map) obj2);
            case 3:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$N6gOM20LQROp01OfdwKvbw12ZBI(mobileConnectionsRepositoryKairosImpl, (Map.Entry) obj2);
            case 4:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$VGiVf_caG_NnWxUoXa_8gsNSPWQ(mobileConnectionsRepositoryKairosImpl, (Map) obj2);
            default:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$os2NwSCVzrpMqgZro6h0YukNFBI(mobileConnectionsRepositoryKairosImpl, (SignalIcon$MobileIconGroup) obj2);
        }
    }
}
