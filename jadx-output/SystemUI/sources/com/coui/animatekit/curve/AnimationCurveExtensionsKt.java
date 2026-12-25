package com.coui.animatekit.curve;

import com.coui.animatekit.core.calculator.FlingValueCalculator;
import com.coui.animatekit.core.calculator.SpringBlendConfig;
import com.coui.animatekit.core.calculator.SpringValueCalculator;
import com.coui.animatekit.core.calculator.TimingValueCalculator;
import com.coui.animatekit.core.calculator.ValueCalculator;
import com.coui.animatekit.curve.IAnimCurve;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class AnimationCurveExtensionsKt {
    public static final ValueCalculator createCalculator(IAnimCurve iAnimCurve, float f, float f2, float f3, SpringBlendConfig springBlendConfig) {
        if (iAnimCurve instanceof IAnimCurve.Spring) {
            IAnimCurve.Spring spring = (IAnimCurve.Spring) iAnimCurve;
            return new SpringValueCalculator(f, f2, f3, spring.getResponse(), spring.getBounce(), spring.getMinimumVisibleChange(), springBlendConfig != null ? springBlendConfig.getBlendDurationNanos() : 0L, springBlendConfig != null ? springBlendConfig.getInitialResponse() : null);
        }
        if (iAnimCurve instanceof IAnimCurve.Timing) {
            IAnimCurve.Timing timing = (IAnimCurve.Timing) iAnimCurve;
            return new TimingValueCalculator(f, f2, timing.getDurationMs() * 1000000, timing.getInterpolator());
        }
        if (iAnimCurve instanceof IAnimCurve.Fling) {
            IAnimCurve.Fling fling = (IAnimCurve.Fling) iAnimCurve;
            return new FlingValueCalculator(f, f3, fling.getFriction(), fling.getMinimumVisibleChange());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
