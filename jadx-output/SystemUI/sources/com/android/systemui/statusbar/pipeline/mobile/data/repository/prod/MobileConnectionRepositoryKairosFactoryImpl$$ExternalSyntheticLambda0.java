package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.KairosActivatableKt;
import com.android.systemui.kairos.BuildScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MobileConnectionRepositoryKairosFactoryImpl f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MobileConnectionRepositoryKairosFactoryImpl mobileConnectionRepositoryKairosFactoryImpl = this.f$0;
        int i = this.f$1;
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1 mobileConnectionRepositoryKairosFactoryImpl$create$1$1 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1.this$0 = mobileConnectionRepositoryKairosFactoryImpl;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1.$subId = i;
        VarHandle.storeStoreFence();
        return (FullMobileConnectionRepositoryKairos) KairosActivatableKt.activated((BuildScope) obj, mobileConnectionRepositoryKairosFactoryImpl$create$1$1);
    }
}
