package com.android.systemui.statusbar.policy;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlashlightControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlashlightControllerImpl f$0;

    public /* synthetic */ FlashlightControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FlashlightControllerImpl flashlightControllerImpl = this.f$0;
        switch (i) {
            case 0:
                FlashlightControllerImpl.$r8$lambda$Tg52KqU0V7WN8YyLdqR6Wubie2M(flashlightControllerImpl);
                break;
            case 1:
                flashlightControllerImpl.mMemoryFlashlightLevel = flashlightControllerImpl.mFlashlightMemoryLevelController.queryMemoryFlashlightLevel();
                break;
            case 2:
                FlashlightControllerImpl.$r8$lambda$Tg52KqU0V7WN8YyLdqR6Wubie2M(flashlightControllerImpl);
                break;
            default:
                AtomicInteger atomicInteger = FlashlightControllerImpl.mStrengthMaxLevel;
                flashlightControllerImpl.dispatchListeners(5, true);
                break;
        }
    }
}
