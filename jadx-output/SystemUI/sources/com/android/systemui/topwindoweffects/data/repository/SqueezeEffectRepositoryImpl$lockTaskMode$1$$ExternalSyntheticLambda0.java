package com.android.systemui.topwindoweffects.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SqueezeEffectRepositoryImpl$lockTaskMode$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SqueezeEffectRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SqueezeEffectRepositoryImpl$lockTaskMode$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl = this.f$0;
                squeezeEffectRepositoryImpl.taskStackChangeListeners.unregisterTaskStackListener((SqueezeEffectRepositoryImpl$lockTaskMode$1$listener$1) this.f$1);
                break;
            default:
                SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl2 = this.f$0;
                squeezeEffectRepositoryImpl2.inputManager.unregisterKeyGestureEventListener((SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
