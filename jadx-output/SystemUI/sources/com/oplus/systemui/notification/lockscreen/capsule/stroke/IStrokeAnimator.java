package com.oplus.systemui.notification.lockscreen.capsule.stroke;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IStrokeAnimator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Interpolator BEZIER_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

        public final Interpolator getBEZIER_INTERPOLATOR() {
            return BEZIER_INTERPOLATOR;
        }
    }

    float getProgress();

    float getStartAngle();

    void setProgress(float f);

    void setStartAngle(float f);
}
