package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullMobileConnectionRepositoryKairos f$0;

    public /* synthetic */ FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos = this.f$0;
        switch (i) {
            case 0:
                return FullMobileConnectionRepositoryKairos.m6802$r8$lambda$Sl7_TPHxjbZ36esgGry49n6M0(fullMobileConnectionRepositoryKairos, (FullMobileConnectionRepositoryKairos.DumpCache) obj2);
            default:
                return FullMobileConnectionRepositoryKairos.$r8$lambda$nJq9uGG2hNs__tS5IAqmw2pYUCc(fullMobileConnectionRepositoryKairos, (BuildScope) obj, ((Boolean) obj2).booleanValue());
        }
    }
}
