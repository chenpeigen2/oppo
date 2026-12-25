package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.statusbar.quickactions.ui.compose.QuickActions$Elements;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToQuickActionsTransitionKt {
    public static final long DefaultDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
    }

    public static final void toQuickActionsTransition(TransitionBuilder transitionBuilder, double d) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(Duration.m11096timesUwyO8pc(DefaultDuration, d)), 0, null, 6));
        transitionBuilder.fade(QuickActions$Elements.INSTANCE.getPanel());
    }
}
