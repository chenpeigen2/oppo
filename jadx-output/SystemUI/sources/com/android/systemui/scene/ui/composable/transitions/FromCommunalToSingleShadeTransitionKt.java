package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.EasingKt;
import com.android.compose.animation.scene.TransitionBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromCommunalToSingleShadeTransitionKt {
    public static final void communalToSingleShadeTransition(TransitionBuilder transitionBuilder, float f) {
        ToSingleShadeTransitionKt.toSingleShadeTransition$default(transitionBuilder, f, 0.0d, 6);
        TransitionBuilder.timestampRange$default(transitionBuilder, null, null, EasingKt.getFastOutSlowInEasing(), new FromCommunalToSingleShadeTransitionKt$$ExternalSyntheticLambda0(), 3);
    }
}
