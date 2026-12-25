package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FlashlightSwipeGeometryHelper {
    public static final Companion Companion = new Companion();
    private static volatile FlashlightSwipeGeometryHelper instance = new FlashlightSwipeGeometryHelper();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final float computeCoeScaleFactor(Context context, float f, float f2, float f3) {
            return get().computeCoeScaleFactor(context, f, f2, f3);
        }

        public final float computeHorizontalFullSwipeDistancePx(Context context, float f) {
            return get().computeHorizontalFullSwipeDistancePx(context, f);
        }

        public final float computeUDensity(Context context, float f, float f2, float f3) {
            return get().computeUDensity(context, f, f2, f3);
        }

        public final float computeVerticalFullSwipeDistancePx(Context context, float f, float f2, float f3) {
            return get().computeVerticalFullSwipeDistancePx(context, f, f2, f3);
        }

        public final FlashlightSwipeGeometryHelper get() {
            return FlashlightSwipeGeometryHelper.instance;
        }

        public final void install(FlashlightSwipeGeometryHelper flashlightSwipeGeometryHelper) {
            FlashlightSwipeGeometryHelper.instance = flashlightSwipeGeometryHelper;
        }

        public final float resolveEffectScaleFactor(Context context, float f) {
            return get().resolveEffectScaleFactor(context, f);
        }
    }

    public final float computeCoeScaleFactor(Context context, float f, float f2, float f3) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return 0.0f;
        }
        return resolveEffectScaleFactor(context, f3) * (f / f2);
    }

    public final float computeHorizontalFullSwipeDistancePx(Context context, float f) {
        return resolveEffectScaleFactor(context, f) * 100.0f * f;
    }

    public final float computeUDensity(Context context, float f, float f2, float f3) {
        return computeCoeScaleFactor(context, f2, f3, f) * f;
    }

    public final float computeVerticalFullSwipeDistancePx(Context context, float f, float f2, float f3) {
        return computeUDensity(context, f3, f, f2) * 266.0f;
    }

    public float resolveEffectScaleFactor(Context context, float f) {
        return 1.0f;
    }
}
