package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MotionSchemeKt {
    public static final <T> FiniteAnimationSpec fromToken(MotionScheme motionScheme, MotionSchemeKeyTokens motionSchemeKeyTokens) {
        int iOrdinal = motionSchemeKeyTokens.ordinal();
        if (iOrdinal == 0) {
            return motionScheme.defaultSpatialSpec();
        }
        if (iOrdinal == 1) {
            return motionScheme.fastSpatialSpec();
        }
        if (iOrdinal == 2) {
            return motionScheme.slowSpatialSpec();
        }
        if (iOrdinal == 3) {
            return motionScheme.defaultEffectsSpec();
        }
        if (iOrdinal == 4) {
            return motionScheme.fastEffectsSpec();
        }
        if (iOrdinal == 5) {
            return motionScheme.slowEffectsSpec();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <T> FiniteAnimationSpec value(MotionSchemeKeyTokens motionSchemeKeyTokens, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-19828261, i, -1, "androidx.compose.material3.value (MotionScheme.kt:289)");
        }
        FiniteAnimationSpec finiteAnimationSpecFromToken = fromToken(MaterialTheme.INSTANCE.getMotionScheme(composer, 6), motionSchemeKeyTokens);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return finiteAnimationSpecFromToken;
    }
}
