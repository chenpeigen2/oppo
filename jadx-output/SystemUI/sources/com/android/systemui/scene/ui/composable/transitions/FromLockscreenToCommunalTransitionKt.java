package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.communal.ui.compose.Communal$Elements;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.scene.shared.model.Scenes;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromLockscreenToCommunalTransitionKt {
    public static final void lockscreenToCommunalSystemTransition(TransitionBuilder transitionBuilder) {
        lockscreenToCommunalTransition(transitionBuilder);
        TransitionBuilder.timestampRange$default(transitionBuilder, 200, null, EasingKt.getLinearOutSlowInEasing(), new FromLockscreenToCommunalTransitionKt$$ExternalSyntheticLambda0(3), 2);
    }

    public static final void lockscreenToCommunalTransition(TransitionBuilder transitionBuilder) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
        TransitionBuilder.sharedElement$default(transitionBuilder, LockscreenElementKeys.INSTANCE.getStatusBar(), false, Scenes.Lockscreen, 2);
        TransitionBuilder.timestampRange$default(transitionBuilder, null, 800, EasingKt.getFastOutSlowInEasing(), new FromLockscreenToCommunalTransitionKt$$ExternalSyntheticLambda0(0), 1);
        TransitionBuilder.timestampRange$default(transitionBuilder, null, 200, EasingKt.getFastOutLinearInEasing(), new FromLockscreenToCommunalTransitionKt$$ExternalSyntheticLambda0(1), 1);
        TransitionBuilder.timestampRange$default(transitionBuilder, 200, null, EasingKt.getLinearOutSlowInEasing(), new FromLockscreenToCommunalTransitionKt$$ExternalSyntheticLambda0(2), 2);
    }

    public static final void lockscreenToCommunalUserTransition(TransitionBuilder transitionBuilder) {
        lockscreenToCommunalTransition(transitionBuilder);
        transitionBuilder.translate(Communal$Elements.INSTANCE.getGrid(), Edge.End, true);
    }
}
