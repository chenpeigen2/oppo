package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.core.Easing;
import androidx.core.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DwellEffectNode$Companion$convertInterpolatorToEasing$1 implements Easing {
    public /* synthetic */ Interpolator $interpolator;

    @Override // androidx.compose.animation.core.Easing
    public final float transform(float f) {
        return this.$interpolator.getInterpolation(f);
    }
}
