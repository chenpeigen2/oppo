package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.util.Either;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$0;

    public /* synthetic */ DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$0;
        TransactionScope transactionScope = (TransactionScope) obj;
        switch (i) {
            case 0:
                return Either.First.m5868boximpl(Either.First.m5869constructorimpl(transactionScope.sample(demoMobileConnectionRepositoryKairos.lastMobileEvent)));
            default:
                return DemoMobileConnectionRepositoryKairos.$r8$lambda$ZBSfmbCMj0pyC5Z4MeB66qGl9x4(demoMobileConnectionRepositoryKairos, transactionScope, (Either) obj2);
        }
    }
}
