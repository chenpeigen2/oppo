package com.android.mechanics.spring;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MaterialSpringParametersKt {
    public static final long SpringParameters(FiniteAnimationSpec finiteAnimationSpec) {
        if (finiteAnimationSpec instanceof SpringSpec) {
            return SpringParameters((SpringSpec) finiteAnimationSpec);
        }
        Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) finiteAnimationSpec, "animationSpec is expected to be a SpringSpec, but is ");
        return 0L;
    }

    public static final long defaultEffectSpring(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1989854696, i, -1, "com.android.mechanics.spring.defaultEffectSpring (MaterialSpringParameters.kt:46)");
        }
        long jSpringParameters = SpringParameters(MaterialTheme.INSTANCE.getMotionScheme(composer, 0).defaultEffectsSpec());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jSpringParameters;
    }

    public static final long defaultSpatialSpring(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1199070725, i, -1, "com.android.mechanics.spring.defaultSpatialSpring (MaterialSpringParameters.kt:41)");
        }
        long jSpringParameters = SpringParameters(MaterialTheme.INSTANCE.getMotionScheme(composer, 0).defaultSpatialSpec());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jSpringParameters;
    }

    public static final long SpringParameters(SpringSpec springSpec) {
        return SpringParametersKt.SpringParameters(springSpec.getStiffness(), springSpec.getDampingRatio());
    }
}
