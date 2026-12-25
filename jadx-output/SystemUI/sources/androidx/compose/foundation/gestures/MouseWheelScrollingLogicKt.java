package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MouseWheelScrollingLogicKt {
    public static final float AnimationThreshold = Dp.m4514constructorimpl(6.0f);
    public static final float AnimationSpeed = Dp.m4514constructorimpl(1.0f);

    public static final boolean access$isLowScrollingDelta(float f) {
        return Float.isNaN(f) || Math.abs(f) < 0.5f;
    }
}
