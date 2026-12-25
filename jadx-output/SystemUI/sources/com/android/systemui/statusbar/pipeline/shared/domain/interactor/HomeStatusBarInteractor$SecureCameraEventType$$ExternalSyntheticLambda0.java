package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarInteractor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class HomeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Enum f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Enum r1 = this.f$0;
        switch (i) {
            case 0:
                HomeStatusBarInteractor.SecureCameraEventType secureCameraEventType = HomeStatusBarInteractor.SecureCameraEventType.SecureCameraActive;
                return ((HomeStatusBarInteractor.SecureCameraEventType) r1).name();
            default:
                HomeStatusBarInteractor.LockscreenCameraEventType lockscreenCameraEventType = HomeStatusBarInteractor.LockscreenCameraEventType.LockscreenCameraActive;
                return ((HomeStatusBarInteractor.LockscreenCameraEventType) r1).name();
        }
    }
}
