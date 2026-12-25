package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromLockscreenToBouncerTransitionKt {
    public static final void lockscreenToBouncerTransition(TransitionBuilder transitionBuilder, double d, ToBouncerTransitionViewModel toBouncerTransitionViewModel) {
        FromLockscreenFadeOutTransitionKt.lockscreenFadeOutTransition(transitionBuilder, d);
        ToBouncerTransitionKt.toBouncerTransition(transitionBuilder, toBouncerTransitionViewModel);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.3f), Easings.INSTANCE.getPredictiveBack(), new FromLockscreenToBouncerTransitionKt$$ExternalSyntheticLambda0(), 1);
    }
}
