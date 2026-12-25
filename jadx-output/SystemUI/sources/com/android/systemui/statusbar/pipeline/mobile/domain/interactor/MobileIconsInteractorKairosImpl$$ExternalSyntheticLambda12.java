package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.KairosActivatableKt;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconsInteractorKairosImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return MobileIconsInteractorKairosImpl.$r8$lambda$7Fil_uNKjiz5mIrpL1DTxvZCdvo(this.f$0, (ConnectivityRepository) this.f$1, (BuildScope) obj);
            default:
                MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl = this.f$0;
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) this.f$1;
                MobileIconsInteractorKairosImpl$mobileConnection$1 mobileIconsInteractorKairosImpl$mobileConnection$1 = new MobileIconsInteractorKairosImpl$mobileConnection$1();
                mobileIconsInteractorKairosImpl$mobileConnection$1.this$0 = mobileIconsInteractorKairosImpl;
                mobileIconsInteractorKairosImpl$mobileConnection$1.$repo = mobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                return (MobileIconInteractorKairos) KairosActivatableKt.activated((BuildScope) obj, mobileIconsInteractorKairosImpl$mobileConnection$1);
        }
    }
}
