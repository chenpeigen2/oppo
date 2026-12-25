package com.coui.animatekit.curve;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.coui.animatekit.curve.IAnimCurve;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Curves {
    public static final Curves INSTANCE = new Curves();

    public static final IAnimCurve.Timing easeIn(long j) {
        return new IAnimCurve.Timing(j, new AccelerateInterpolator());
    }

    public static final IAnimCurve.Timing easeOut(long j) {
        return new IAnimCurve.Timing(j, new DecelerateInterpolator());
    }

    public static final IAnimCurve.Fling fling(float f, float f2) {
        return new IAnimCurve.Fling(f, f2);
    }

    public static final IAnimCurve.Timing linear(long j) {
        return new IAnimCurve.Timing(j, new LinearInterpolator());
    }

    public static final IAnimCurve.Spring responsiveSpring(float f, float f2, long j) {
        return spring(f, f2, j);
    }

    public static final IAnimCurve.Spring spring(float f, float f2, long j) {
        return new IAnimCurve.Spring(f, f2, 0.01f, j < 0 ? 0L : j);
    }
}
