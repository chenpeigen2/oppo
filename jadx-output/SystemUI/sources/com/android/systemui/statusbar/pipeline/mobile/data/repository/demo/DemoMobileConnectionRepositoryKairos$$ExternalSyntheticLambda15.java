package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$0;

    public /* synthetic */ DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return DemoMobileConnectionRepositoryKairos.m6796$r8$lambda$bzJPo9d1pjJSs5vrldbjdbEQwo(demoMobileConnectionRepositoryKairos, buildScope);
            case 1:
                return DemoMobileConnectionRepositoryKairos.$r8$lambda$mIEmmfts9p4D5Jav7bbXdwtBuWA(demoMobileConnectionRepositoryKairos, buildScope);
            default:
                return DemoMobileConnectionRepositoryKairos.$r8$lambda$Ydus8nOL3HP7c4sKLncCK46JdJE(demoMobileConnectionRepositoryKairos, buildScope);
        }
    }
}
