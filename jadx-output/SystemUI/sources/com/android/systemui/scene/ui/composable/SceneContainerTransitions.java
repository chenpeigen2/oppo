package com.android.systemui.scene.ui.composable;

import android.content.res.Resources;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.TransitionDslKt;
import com.android.compose.animation.scene.reveal.ContainerRevealHaptics;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import com.android.systemui.qs.panels.ui.viewmodel.AnimateQsTilesViewModel;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneContainerTransitions implements SceneContainerTransitionsBuilder {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG_COLLAPSE = "Collapse";

    @Deprecated
    public static final String TAG_EXPAND = "Expand";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.scene.ui.composable.SceneContainerTransitionsBuilder
    public SceneTransitions build(VerticalExpandContainerSpec verticalExpandContainerSpec, ContainerRevealHaptics containerRevealHaptics, AnimateQsTilesViewModel animateQsTilesViewModel, ToBouncerTransitionViewModel toBouncerTransitionViewModel, Resources resources) {
        SceneContainerTransitions$$ExternalSyntheticLambda0 sceneContainerTransitions$$ExternalSyntheticLambda0 = new SceneContainerTransitions$$ExternalSyntheticLambda0();
        sceneContainerTransitions$$ExternalSyntheticLambda0.f$0 = resources;
        sceneContainerTransitions$$ExternalSyntheticLambda0.f$1 = toBouncerTransitionViewModel;
        sceneContainerTransitions$$ExternalSyntheticLambda0.f$2 = animateQsTilesViewModel;
        sceneContainerTransitions$$ExternalSyntheticLambda0.f$3 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda0.f$4 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        return TransitionDslKt.transitions(sceneContainerTransitions$$ExternalSyntheticLambda0);
    }
}
