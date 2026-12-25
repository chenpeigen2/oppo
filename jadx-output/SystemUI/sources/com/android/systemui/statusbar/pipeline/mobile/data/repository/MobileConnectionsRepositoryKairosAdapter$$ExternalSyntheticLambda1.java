package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return CollectionsKt___CollectionsKt.toList((Collection) obj2);
            default:
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) ((Map.Entry) obj2).getValue();
                MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0(2);
                mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                return mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0;
        }
    }
}
