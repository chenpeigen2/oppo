package com.oplus.systemui.separate;

import android.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SimpleQSHeaderTySmoother {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SimpleQSHeaderTySmoother";
    public float delta;
    public float reboundStartDelta;
    public float reboundStartLayerTranslation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public final void onTrackingFrame(HeaderTyTrackingGesture headerTyTrackingGesture) {
        float f = this.delta;
        if (f == 0.0f || headerTyTrackingGesture == HeaderTyTrackingGesture.IDLE) {
            return;
        }
        if (f > 0.0f) {
            if (headerTyTrackingGesture != HeaderTyTrackingGesture.COLLAPSING) {
                return;
            }
        } else if (f >= 0.0f || headerTyTrackingGesture != HeaderTyTrackingGesture.EXPANDING) {
            return;
        }
        float fLerp = MathUtils.lerp(f, 0.0f, 0.1f);
        this.delta = fLerp;
        if (Math.abs(fLerp) < 1.0f) {
            this.delta = 0.0f;
        }
    }
}
