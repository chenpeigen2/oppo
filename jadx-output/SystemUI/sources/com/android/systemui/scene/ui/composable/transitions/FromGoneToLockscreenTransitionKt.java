package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromGoneToLockscreenTransitionKt {
    public static final void goneToAodEnterFromTop(TransitionBuilder transitionBuilder) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(Transitions.TRANSIT_DESKTOP_MODE_TYPES, 0, Easings.INSTANCE.getLinear(), 2));
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.62f), null, null, new FromGoneToLockscreenTransitionKt$$ExternalSyntheticLambda0(), 6);
    }
}
