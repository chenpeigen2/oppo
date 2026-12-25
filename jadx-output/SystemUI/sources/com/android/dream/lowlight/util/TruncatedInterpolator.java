package com.android.dream.lowlight.util;

import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TruncatedInterpolator implements Interpolator {
    private final Interpolator baseInterpolator;
    public final float scaleFactor;

    public TruncatedInterpolator(Interpolator interpolator, float f, float f2) {
        this.baseInterpolator = interpolator;
        this.scaleFactor = f2 / f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.baseInterpolator.getInterpolation(f * this.scaleFactor);
    }
}
