package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullMobileConnectionRepositoryKairos f$0;

    public /* synthetic */ FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return FullMobileConnectionRepositoryKairos.$r8$lambda$_4rliMGMSFE1o0xC_14s8ql_hug(fullMobileConnectionRepositoryKairos, buildScope);
            default:
                return FullMobileConnectionRepositoryKairos.$r8$lambda$pvE2Lu7T5KC3OFdG8b7ff91WbIM(fullMobileConnectionRepositoryKairos, buildScope);
        }
    }
}
