package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.wm.shell.transition.Transitions;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromQuickSettingsToAlwaysOnDisplayTransitionKt {
    public static final long DefaultDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(Transitions.TRANSIT_DESKTOP_MODE_TYPES, DurationUnit.MILLISECONDS);
    }

    public static final void quickSettingsToAlwaysOnDisplayTransition(TransitionBuilder transitionBuilder) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(DefaultDuration), 0, Easings.INSTANCE.getLinear(), 2));
        TransitionBuilder.sharedElement$default(transitionBuilder, Notifications$Elements.INSTANCE.getStackPlaceholder(), false, null, 4);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.15f), null, new FromQuickSettingsToAlwaysOnDisplayTransitionKt$$ExternalSyntheticLambda0(), 5);
        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
    }
}
