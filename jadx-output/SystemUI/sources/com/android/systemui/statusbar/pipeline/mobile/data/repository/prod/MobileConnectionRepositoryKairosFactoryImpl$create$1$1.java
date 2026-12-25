package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableFactory;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosFactoryImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionRepositoryKairosFactoryImpl$create$1$1 implements KairosActivatableFactory {
    public /* synthetic */ int $subId;
    public /* synthetic */ MobileConnectionRepositoryKairosFactoryImpl this$0;

    @Override // com.android.systemui.KairosActivatableFactory
    public final KairosActivatable create(BuildScope buildScope) {
        MobileConnectionRepositoryKairosFactoryImpl mobileConnectionRepositoryKairosFactoryImpl = this.this$0;
        TableLogBufferFactory tableLogBufferFactory = mobileConnectionRepositoryKairosFactoryImpl.logFactory;
        MobileConnectionRepositoryKairosFactoryImpl.Companion companion = MobileConnectionRepositoryKairosFactoryImpl.Companion;
        int i = this.$subId;
        TableLogBuffer orCreate = tableLogBufferFactory.getOrCreate(companion.tableBufferLogName(i), 100);
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1 mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.this$0 = mobileConnectionRepositoryKairosFactoryImpl;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.$subId = i;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.$mobileLogger = orCreate;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = (MobileConnectionRepositoryKairosImpl) KairosActivatableKt.activated(buildScope, mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1);
        int i2 = this.$subId;
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairosFactoryImpl;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.f$1 = i2;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.f$2 = orCreate;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.f$3 = mobileConnectionRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        return new FullMobileConnectionRepositoryKairos(i2, orCreate, mobileConnectionRepositoryKairosImpl, mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0, mobileConnectionRepositoryKairosFactoryImpl.connectionsRepo.getCarrierMergedSelector().get(Integer.valueOf(i)));
    }
}
