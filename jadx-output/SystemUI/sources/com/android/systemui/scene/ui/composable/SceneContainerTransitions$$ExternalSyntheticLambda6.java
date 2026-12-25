package com.android.systemui.scene.ui.composable;

import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToSingleShadeTransitionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerTransitions$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                float f = this.f$0;
                FromLockscreenToSingleShadeTransitionKt.lockscreenToSingleShadeTransition((TransitionBuilder) obj, Float.valueOf(f), this.f$1, 1.0d, true);
                break;
            default:
                float f2 = this.f$0;
                FromLockscreenToSingleShadeTransitionKt.lockscreenToSingleShadeTransition((TransitionBuilder) obj, Float.valueOf(f2), this.f$1, 0.9d, true);
                break;
        }
        return Unit.INSTANCE;
    }
}
