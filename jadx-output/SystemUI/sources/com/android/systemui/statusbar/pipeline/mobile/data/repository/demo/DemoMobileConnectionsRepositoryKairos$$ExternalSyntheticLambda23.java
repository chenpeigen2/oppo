package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.KairosActivatableKt;
import com.android.systemui.kairos.BuildScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23 implements Function1 {
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos = this.f$0;
        int i = this.f$1;
        DemoMobileConnectionsRepositoryKairos$newRepo$1 demoMobileConnectionsRepositoryKairos$newRepo$1 = new DemoMobileConnectionsRepositoryKairos$newRepo$1();
        demoMobileConnectionsRepositoryKairos$newRepo$1.$subId = i;
        demoMobileConnectionsRepositoryKairos$newRepo$1.this$0 = demoMobileConnectionsRepositoryKairos;
        VarHandle.storeStoreFence();
        return (DemoMobileConnectionRepositoryKairos) KairosActivatableKt.activated((BuildScope) obj, demoMobileConnectionsRepositoryKairos$newRepo$1);
    }
}
