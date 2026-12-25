package com.android.compose.animation;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.core.animation.Interpolator;
import com.android.app.animation.InterpolatorsAndroidX;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Easings {
    public static final Easings INSTANCE = new Easings();
    private static final Easing Standard = fromInterpolator(InterpolatorsAndroidX.STANDARD);
    private static final Easing StandardAccelerate = fromInterpolator(InterpolatorsAndroidX.STANDARD_ACCELERATE);
    private static final Easing StandardDecelerate = fromInterpolator(InterpolatorsAndroidX.STANDARD_DECELERATE);
    private static final Easing Emphasized = fromInterpolator(InterpolatorsAndroidX.EMPHASIZED);
    private static final Easing EmphasizedAccelerate = fromInterpolator(InterpolatorsAndroidX.EMPHASIZED_ACCELERATE);
    private static final Easing EmphasizedDecelerate = fromInterpolator(InterpolatorsAndroidX.EMPHASIZED_DECELERATE);
    private static final Easing Linear = fromInterpolator(InterpolatorsAndroidX.LINEAR);
    private static final CubicBezierEasing PredictiveBack = new CubicBezierEasing(0.1f, 0.1f, 0.0f, 1.0f);
    private static final Easing Legacy = fromInterpolator(InterpolatorsAndroidX.LEGACY);
    private static final Easing LegacyAccelerate = fromInterpolator(InterpolatorsAndroidX.LEGACY_ACCELERATE);
    private static final Easing LegacyDecelerate = fromInterpolator(InterpolatorsAndroidX.LEGACY_DECELERATE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.Easings$fromInterpolator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Easing {
        public /* synthetic */ Interpolator $source;

        @Override // androidx.compose.animation.core.Easing
        public final float transform(float f) {
            return this.$source.getInterpolation(f);
        }
    }

    public static AnonymousClass1 fromInterpolator(Interpolator interpolator) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$source = interpolator;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final Easing getEmphasized() {
        return Emphasized;
    }

    public final Easing getEmphasizedAccelerate() {
        return EmphasizedAccelerate;
    }

    public final Easing getEmphasizedDecelerate() {
        return EmphasizedDecelerate;
    }

    public final Easing getLegacy() {
        return Legacy;
    }

    public final Easing getLegacyAccelerate() {
        return LegacyAccelerate;
    }

    public final Easing getLegacyDecelerate() {
        return LegacyDecelerate;
    }

    public final Easing getLinear() {
        return Linear;
    }

    public final CubicBezierEasing getPredictiveBack() {
        return PredictiveBack;
    }

    public final Easing getStandard() {
        return Standard;
    }

    public final Easing getStandardAccelerate() {
        return StandardAccelerate;
    }

    public final Easing getStandardDecelerate() {
        return StandardDecelerate;
    }
}
