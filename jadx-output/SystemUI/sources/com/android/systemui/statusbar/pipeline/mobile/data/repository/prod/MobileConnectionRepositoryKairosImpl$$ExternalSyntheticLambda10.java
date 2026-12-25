package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemUiCarrierConfig f$0;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SystemUiCarrierConfig systemUiCarrierConfig = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return buildScope.toState(systemUiCarrierConfig.getShouldInflateSignalStrength(), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.inflateSignalStrength"));
            default:
                return buildScope.toState(systemUiCarrierConfig.getAllowNetworkSliceIndicator(), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.allowNetworkSliceIndicator"));
        }
    }
}
