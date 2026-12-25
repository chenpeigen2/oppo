package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                return MobileIconsInteractorKairosImpl.$r8$lambda$1gU2dZG2likHjVNCyjxXhsMXRMo((MobileIconsInteractorKairosImpl) obj3, (Collection) obj2);
            case 1:
                Map.Entry entry = (Map.Entry) obj2;
                ((Number) entry.getKey()).intValue();
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) entry.getValue();
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12(1);
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12.f$0 = (MobileIconsInteractorKairosImpl) obj3;
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12.f$1 = mobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                return mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12;
            default:
                int iIntValue = ((Number) ((Map.Entry) obj2).getKey()).intValue();
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda28 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda28 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda28();
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda28.f$0 = iIntValue;
                VarHandle.storeStoreFence();
                return StateKt.map((State) obj3, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda28);
        }
    }
}
