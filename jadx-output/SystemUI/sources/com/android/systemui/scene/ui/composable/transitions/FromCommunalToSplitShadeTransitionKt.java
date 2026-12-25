package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.TransitionBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromCommunalToSplitShadeTransitionKt {
    public static final void communalToSplitShadeTransition(TransitionBuilder transitionBuilder, double d) {
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.2f), null, new FromCommunalToSplitShadeTransitionKt$$ExternalSyntheticLambda0(), 5);
        ToSplitShadeTransitionKt.toSplitShadeTransition(transitionBuilder, d);
    }
}
