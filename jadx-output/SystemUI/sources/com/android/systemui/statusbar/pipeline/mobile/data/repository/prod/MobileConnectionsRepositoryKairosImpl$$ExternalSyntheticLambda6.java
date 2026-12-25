package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$0;
    public /* synthetic */ MobileMappingsProxy f$1;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$0;
                MobileMappingsProxy mobileMappingsProxy = this.f$1;
                State defaultDataSubRatConfig = mobileConnectionsRepositoryKairosImpl.getDefaultDataSubRatConfig();
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33(0);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33.f$0 = mobileMappingsProxy;
                VarHandle.storeStoreFence();
                State map = StateKt.map(defaultDataSubRatConfig, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33);
                NameTag nameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultMobileIconMapping");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(2);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4.f$0 = mobileConnectionsRepositoryKairosImpl;
                VarHandle.storeStoreFence();
                ((BuildScope) obj).observe(map, EmptyCoroutineContext.INSTANCE, nameTag, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4);
                return map;
            default:
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl2 = this.f$0;
                MobileMappingsProxy mobileMappingsProxy2 = this.f$1;
                State defaultDataSubRatConfig2 = mobileConnectionsRepositoryKairosImpl2.getDefaultDataSubRatConfig();
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda332 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33(1);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda332.f$0 = mobileMappingsProxy2;
                VarHandle.storeStoreFence();
                State map2 = StateKt.map(defaultDataSubRatConfig2, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda332);
                NameTag nameTag2 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultMobileIconGroup");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(5);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42.f$0 = mobileConnectionsRepositoryKairosImpl2;
                VarHandle.storeStoreFence();
                ((BuildScope) obj).observe(map2, EmptyCoroutineContext.INSTANCE, nameTag2, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42);
                return map2;
        }
    }
}
