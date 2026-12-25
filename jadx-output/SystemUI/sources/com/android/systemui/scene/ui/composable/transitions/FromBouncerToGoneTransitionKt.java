package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.bouncer.ui.composable.Bouncer$Elements;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromBouncerToGoneTransitionKt {
    public static final void bouncerToGoneTransition(TransitionBuilder transitionBuilder) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(500, 0, null, 6));
        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, true);
        transitionBuilder.fade(Bouncer$Elements.INSTANCE.getRoot());
    }
}
