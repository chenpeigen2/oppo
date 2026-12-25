package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.reveal.ContainerRevealHaptics;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromDreamToQuickSettingsShadeTransitionKt {
    public static final void dreamToQuickSettingsShadeTransition(TransitionBuilder transitionBuilder, double d, VerticalExpandContainerSpec verticalExpandContainerSpec, ContainerRevealHaptics containerRevealHaptics) {
        ToQuickSettingsShadeTransitionKt.toQuickSettingsShadeTransition(transitionBuilder, d, verticalExpandContainerSpec, containerRevealHaptics);
    }
}
