package com.android.systemui.bouncer.shared.constants;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PinBouncerConstants {
    public static final PinBouncerConstants INSTANCE = new PinBouncerConstants();
    public static final int pinShapes = Integer.valueOf(R.array.updated_bouncer_pin_shapes).intValue();
    public static final int pinDotAvd = Integer.valueOf(R.drawable.bouncer_shape_outline).intValue();
    public static final int pinDeleteAvd = Integer.valueOf(R.drawable.bouncer_shape_delete).intValue();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Animation {
        public static final Animation INSTANCE = new Animation();
        public static final Interpolator contractionColorInterpolator;
        public static final int contractionDuration;
        public static final Interpolator contractionRadiusInterpolator;
        public static final int contractionStartDelay;
        public static final Interpolator disableInterpolator;
        public static final Interpolator enableInterpolator;
        public static final int expansionColorDuration;
        public static final int expansionDuration;
        public static final Interpolator expansionInterpolator;

        static {
            Integer num = 33;
            int iIntValue = num.intValue();
            expansionDuration = iIntValue;
            expansionColorDuration = Integer.valueOf(iIntValue).intValue();
            Interpolator interpolator = Interpolators.LINEAR;
            interpolator.getClass();
            expansionInterpolator = interpolator;
            Interpolator interpolator2 = Interpolators.STANDARD;
            enableInterpolator = interpolator2;
            disableInterpolator = interpolator2;
            Integer num2 = 300;
            contractionDuration = num2.intValue();
            Integer num3 = 0;
            contractionStartDelay = num3.intValue();
            Interpolator interpolator3 = Interpolators.EMPHASIZED;
            interpolator2.getClass();
            contractionRadiusInterpolator = interpolator2;
            interpolator2.getClass();
            contractionColorInterpolator = interpolator2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Color {
        public static final Color INSTANCE = new Color();
        public static final int action;
        public static final int actionWithAutoConfirm;
        public static final int bgPressed;
        public static final int digit;
        public static final int digitPressed;

        static {
            Integer numValueOf = Integer.valueOf(android.R.color.primary_text_holo_light);
            digit = numValueOf.intValue();
            digitPressed = Integer.valueOf(android.R.color.primary_text_default_material_light).intValue();
            bgPressed = Integer.valueOf(android.R.color.profile_badge_2_dark).intValue();
            actionWithAutoConfirm = numValueOf.intValue();
            action = numValueOf.intValue();
        }
    }
}
