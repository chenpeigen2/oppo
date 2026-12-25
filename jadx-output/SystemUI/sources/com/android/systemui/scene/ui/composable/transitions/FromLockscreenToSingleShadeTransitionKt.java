package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.TransitionBuilder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromLockscreenToSingleShadeTransitionKt {
    public static final void lockscreenToSingleShadeTransition(TransitionBuilder transitionBuilder, Float f, float f2, double d, boolean z) {
        if (f != null) {
            FromLockscreenToSingleShadeTransitionKt$lockscreenToSingleShadeTransition$1$1 fromLockscreenToSingleShadeTransitionKt$lockscreenToSingleShadeTransition$1$1 = new FromLockscreenToSingleShadeTransitionKt$lockscreenToSingleShadeTransition$1$1();
            fromLockscreenToSingleShadeTransitionKt$lockscreenToSingleShadeTransition$1$1.$transitionDistancePx = f;
            VarHandle.storeStoreFence();
            transitionBuilder.setDistance(fromLockscreenToSingleShadeTransitionKt$lockscreenToSingleShadeTransition$1$1);
        }
        FromLockscreenFadeOutTransitionKt.lockscreenFadeOutTransition(transitionBuilder, d);
        ToSingleShadeTransitionKt.toSingleShadeTransition(transitionBuilder, f2, d, z);
    }
}
