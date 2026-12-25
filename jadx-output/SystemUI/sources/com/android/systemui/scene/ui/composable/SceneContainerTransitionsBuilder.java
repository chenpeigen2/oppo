package com.android.systemui.scene.ui.composable;

import android.content.res.Resources;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.reveal.ContainerRevealHaptics;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import com.android.systemui.qs.panels.ui.viewmodel.AnimateQsTilesViewModel;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SceneContainerTransitionsBuilder {
    SceneTransitions build(VerticalExpandContainerSpec verticalExpandContainerSpec, ContainerRevealHaptics containerRevealHaptics, AnimateQsTilesViewModel animateQsTilesViewModel, ToBouncerTransitionViewModel toBouncerTransitionViewModel, Resources resources);
}
