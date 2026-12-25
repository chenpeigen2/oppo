package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowManagerLockscreenVisibilityInteractor f$0;

    public /* synthetic */ WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor = this.f$0;
        switch (i) {
            case 0:
                return ((DeviceEntryInteractor) windowManagerLockscreenVisibilityInteractor.deviceEntryInteractor.get()).isDeviceEntered();
            default:
                return WindowManagerLockscreenVisibilityInteractor.$r8$lambda$b_uFWc2sGfzwkut6aFPz8Huyl_M(windowManagerLockscreenVisibilityInteractor);
        }
    }
}
