package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableFactory;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1 implements KairosActivatableFactory {
    public /* synthetic */ TableLogBuffer $mobileLogger;
    public /* synthetic */ int $subId;
    public /* synthetic */ MobileConnectionRepositoryKairosFactoryImpl this$0;

    @Override // com.android.systemui.KairosActivatableFactory
    public final KairosActivatable create(BuildScope buildScope) {
        MobileConnectionRepositoryKairosFactoryImpl mobileConnectionRepositoryKairosFactoryImpl = this.this$0;
        MobileConnectionRepositoryKairosImpl.Factory factory = mobileConnectionRepositoryKairosFactoryImpl.mobileRepoFactory;
        int i = this.$subId;
        TableLogBuffer tableLogBuffer = this.$mobileLogger;
        State subscriptionsById = mobileConnectionRepositoryKairosFactoryImpl.connectionsRepo.getSubscriptionsById();
        int i2 = this.$subId;
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0.f$0 = i2;
        VarHandle.storeStoreFence();
        return factory.create(i, tableLogBuffer, StateKt.map(subscriptionsById, mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0), mobileConnectionRepositoryKairosFactoryImpl.defaultNetworkName, mobileConnectionRepositoryKairosFactoryImpl.networkNameSeparator, mobileConnectionRepositoryKairosFactoryImpl.carrierConfigRepo.getOrCreateConfigForSubId(Integer.valueOf(i2)), mobileConnectionRepositoryKairosFactoryImpl.telephonyManager.createForSubscriptionId(i2));
    }
}
