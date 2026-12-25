package com.oplus.systemui.qs.base.tile;

import android.view.animation.AccelerateDecelerateInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSLottieHalfInterpolator extends AccelerateDecelerateInterpolator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QSLottieHalfInterpolator";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return f <= 0.5f ? super.getInterpolation(f * 2.0f) : super.getInterpolation(1.0f);
    }
}
