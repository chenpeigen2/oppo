package com.android.systemui.deviceentry.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return FlowKt.merge(FlowKt.filterNotNull(this.f$0.faceAuthenticationStatusOverride), FlowKt.filterNotNull(((DeviceEntryFaceAuthStatusInteractor) this.f$1).getAuthenticationStatus()));
            default:
                this.f$0.unregisterListener((SystemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1) this.f$1);
                return Unit.INSTANCE;
        }
    }
}
