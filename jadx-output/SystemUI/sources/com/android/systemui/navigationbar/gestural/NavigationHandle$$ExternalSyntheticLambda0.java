package com.android.systemui.navigationbar.gestural;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.navigationbar.gestural.NavigationHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NavigationHandle$$ExternalSyntheticLambda0 implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        NavigationHandle.AnonymousClass1 anonymousClass1 = NavigationHandle.PULSE_ANIMATION_PROGRESS;
        return f <= 0.9f ? Interpolators.clampToProgress(f, 0.0f, 0.9f, Interpolators.LEGACY) : 1.0f - Interpolators.clampToProgress(f, 0.9f, 1.0f, Interpolators.LINEAR);
    }
}
