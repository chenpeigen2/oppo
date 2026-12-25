package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.TransitionBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromLockscreenToQuickSettingsSceneTransitionKt {
    public static final void lockscreenToQuickSettingsSceneTransition(TransitionBuilder transitionBuilder, double d) {
        FromLockscreenFadeOutTransitionKt.lockscreenFadeOutTransition(transitionBuilder, d);
        ToQuickSettingsTransitionKt.toQuickSettingsSceneTransition(transitionBuilder, d);
    }
}
