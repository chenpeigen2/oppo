package com.android.mechanics.spec.builder;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MotionScheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MotionBuilderContextKt {
    public static final ComposeMotionBuilderContext motionBuilderContext(CompositionLocalConsumerModifierNode compositionLocalConsumerModifierNode) {
        return new ComposeMotionBuilderContext((MotionScheme) CompositionLocalConsumerModifierNodeKt.currentValueOf(compositionLocalConsumerModifierNode, MaterialTheme.INSTANCE.getLocalMotionScheme()), (Density) CompositionLocalConsumerModifierNodeKt.currentValueOf(compositionLocalConsumerModifierNode, CompositionLocalsKt.getLocalDensity()));
    }

    public static final MotionBuilderContext rememberMotionBuilderContext(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-632029448, i, -1, "com.android.mechanics.spec.builder.rememberMotionBuilderContext (MotionBuilderContext.kt:83)");
        }
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        MotionScheme motionScheme = MaterialTheme.INSTANCE.getMotionScheme(composer, 0);
        boolean zChanged = composer.changed(density) | composer.changed(motionScheme);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new ComposeMotionBuilderContext(motionScheme, density);
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposeMotionBuilderContext composeMotionBuilderContext = (ComposeMotionBuilderContext) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return composeMotionBuilderContext;
    }
}
