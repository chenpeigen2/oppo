package com.android.systemui.keyguard.ui.viewmodel;

import androidx.core.animation.Interpolator;
import androidx.core.animation.LinearInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AuthRippleScrimViewModel$Companion$dwellPulseExpandInterpolator$1 implements Interpolator {
    public LinearOutSlowInInterpolator easeOutInterpolator;
    public LinearInterpolator linearInterpolator;

    @Override // androidx.core.animation.Interpolator
    public final float getInterpolation(float f) {
        if (f <= 0.05f) {
            this.linearInterpolator.getClass();
            return (f / 0.05f) * 0.8f;
        }
        return (this.easeOutInterpolator.getInterpolation((f - 0.05f) / 0.95f) * 0.19999999f) + 0.8f;
    }
}
