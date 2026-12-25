package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.scene.shared.model.Scenes;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromLockscreenToDreamTransitionKt {
    public static final void lockscreenToDreamTransition(TransitionBuilder transitionBuilder) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(1000, 0, null, 6));
        transitionBuilder.fade(Scenes.Lockscreen.getRootElementKey());
    }
}
