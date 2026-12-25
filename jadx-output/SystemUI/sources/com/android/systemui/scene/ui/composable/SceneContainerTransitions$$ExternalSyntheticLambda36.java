package com.android.systemui.scene.ui.composable;

import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToBouncerTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.ToBouncerTransitionKt;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerTransitions$$ExternalSyntheticLambda36 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ToBouncerTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ToBouncerTransitionViewModel toBouncerTransitionViewModel = this.f$0;
        TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
        switch (i) {
            case 0:
                ToBouncerTransitionKt.toBouncerTransition(transitionBuilder, toBouncerTransitionViewModel);
                break;
            case 1:
                FromLockscreenToBouncerTransitionKt.lockscreenToBouncerTransition(transitionBuilder, 1.0d, toBouncerTransitionViewModel);
                break;
            default:
                ToBouncerTransitionKt.toBouncerTransition(transitionBuilder, toBouncerTransitionViewModel);
                break;
        }
        return Unit.INSTANCE;
    }
}
