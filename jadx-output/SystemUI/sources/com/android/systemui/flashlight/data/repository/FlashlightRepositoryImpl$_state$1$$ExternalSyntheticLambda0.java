package com.android.systemui.flashlight.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlashlightRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ FlashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                FlashlightRepositoryImpl flashlightRepositoryImpl = this.f$0;
                flashlightRepositoryImpl.cameraManager.unregisterTorchCallback((FlashlightRepositoryImpl$_state$1$callbackFromSystem$1) this.f$1);
                break;
            default:
                FlashlightRepositoryImpl flashlightRepositoryImpl2 = this.f$0;
                flashlightRepositoryImpl2.cameraManager.unregisterTorchCallback((FlashlightRepositoryImpl$reconnectFlow$1$callbackFromSystem$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
