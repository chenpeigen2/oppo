package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsChipInteractorImpl$_sensorsState$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AvControlsChipInteractorImpl f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AvControlsChipInteractorImpl avControlsChipInteractorImpl = this.f$0;
                ((IndividualSensorPrivacyControllerImpl) avControlsChipInteractorImpl.sensorPrivacyController).removeCallback((AvControlsChipInteractorImpl$_sensorsState$1$callback$1) this.f$1);
                break;
            default:
                AvControlsChipInteractorImpl avControlsChipInteractorImpl2 = this.f$0;
                avControlsChipInteractorImpl2.appOpsManager.stopWatchingActive((AvControlsChipInteractorImpl$_sensorAccessList$1$listener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
