package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.TransitionBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromLockscreenToGoneTransitionKt {
    public static final void aodToGoneTransition(TransitionBuilder transitionBuilder) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(500, 0, null, 6));
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.2f), null, new FromLockscreenToGoneTransitionKt$$ExternalSyntheticLambda0(2), 5);
    }

    public static final void lockscreenToGoneTransition(TransitionBuilder transitionBuilder) {
        lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.3f), Easings.INSTANCE.getPredictiveBack(), new FromLockscreenToGoneTransitionKt$$ExternalSyntheticLambda0(0), 1);
    }

    public static final void lockscreenToGoneWithAnimationOverLockscreenTransition(TransitionBuilder transitionBuilder) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(500, 0, null, 6));
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.3f), Easings.INSTANCE.getPredictiveBack(), new FromLockscreenToGoneTransitionKt$$ExternalSyntheticLambda0(1), 1);
    }
}
