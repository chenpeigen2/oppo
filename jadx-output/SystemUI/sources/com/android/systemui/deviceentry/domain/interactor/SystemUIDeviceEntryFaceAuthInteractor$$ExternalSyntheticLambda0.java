package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor f$0;

    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.f$0;
        switch (i) {
            case 0:
                return ((PrimaryBouncerInteractor) systemUIDeviceEntryFaceAuthInteractor.primaryBouncerInteractor.get()).isShowing();
            case 1:
                return ((PrimaryBouncerInteractor) systemUIDeviceEntryFaceAuthInteractor.primaryBouncerInteractor.get()).isShowingSoon();
            case 2:
                return systemUIDeviceEntryFaceAuthInteractor.getRepository().getDetectionStatus();
            case 3:
                return systemUIDeviceEntryFaceAuthInteractor.getRepository().isLockedOut();
            case 4:
                return systemUIDeviceEntryFaceAuthInteractor.getRepository().isCurrentUserAuthenticated();
            case 5:
                return systemUIDeviceEntryFaceAuthInteractor.getRepository().isBypassEnabled();
            default:
                Flow flowMo5710getAuthenticationStatus = systemUIDeviceEntryFaceAuthInteractor.mo5710getAuthenticationStatus();
                SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1(1);
                systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1.$this_unsafeTransform$inlined = flowMo5710getAuthenticationStatus;
                VarHandle.storeStoreFence();
                return systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1;
        }
    }
}
