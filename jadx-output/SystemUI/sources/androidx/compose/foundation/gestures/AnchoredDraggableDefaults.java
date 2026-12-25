package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.heytap.accessory.constant.AFConstants;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredDraggableDefaults {
    public static final AnchoredDraggableDefaults INSTANCE = new AnchoredDraggableDefaults();
    private static final AnimationSpec SnapAnimationSpec = AnimationSpecKt.tween$default(0, 0, null, 7);
    private static final Function1 PositionalThreshold = new AnchoredDraggableDefaults$$ExternalSyntheticLambda0();
    private static final DecayAnimationSpec DecayAnimationSpec = DecayAnimationSpecKt.exponentialDecay(1.0f, 0.1f);
    public static final int $stable = 8;

    public final <T> TargetedFlingBehavior flingBehavior(AnchoredDraggableState anchoredDraggableState, Function1 function1, AnimationSpec animationSpec, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            function1 = PositionalThreshold;
        }
        if ((i2 & 4) != 0) {
            animationSpec = SnapAnimationSpec;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-952742024, i, -1, "androidx.compose.foundation.gestures.AnchoredDraggableDefaults.flingBehavior (AnchoredDraggable.kt:1554)");
        }
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        boolean zChanged = ((((i & 14) ^ 6) > 4 && composer.changed(anchoredDraggableState)) || (i & 6) == 4) | composer.changed(density) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(function1)) || (i & 48) == 32) | composer.changed(animationSpec);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = AnchoredDraggableKt.anchoredDraggableFlingBehavior(anchoredDraggableState, density, function1, animationSpec);
            composer.updateRememberedValue(objRememberedValue);
        }
        TargetedFlingBehavior targetedFlingBehavior = (TargetedFlingBehavior) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return targetedFlingBehavior;
    }

    public final DecayAnimationSpec getDecayAnimationSpec() {
        return DecayAnimationSpec;
    }

    public final Function1 getPositionalThreshold() {
        return PositionalThreshold;
    }

    public final AnimationSpec getSnapAnimationSpec() {
        return SnapAnimationSpec;
    }
}
