package com.oplus.transition;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.oplus.flexibleactivity.FlexibleActivityTransitionHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FlexibleTransitionUtils {
    public static final String KEY_FLEXIBLE_ACTIVITY_IN_SUBSCENARIO = "flexible_activity_in_subscenario";
    public static final String KEY_FLEXIBLE_TASK_SCALE = "flexible_scale";
    public static final String KEY_FLEXIBLE_TASK_SCENARIO = "flexible_scenario";
    public static final String KEY_PS_CORNER_RADIUS = "ps_embedded_activity_corner_radius";
    public static final String KEY_PS_EMBEDDED_ACTIVITY_TRANSITION = "ps_embedded_activity_transition";
    public static final int LAUNCH_SCENARIO_SUB_DISPLAY = 3;

    public static float getFlexibleScale(Bundle bundle) {
        float f = bundle != null ? bundle.getFloat(KEY_FLEXIBLE_TASK_SCALE) : 0.0f;
        if (getFlexibleScenario(bundle) == 3) {
            return f;
        }
        return 0.0f;
    }

    public static int getFlexibleScenario(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt(KEY_FLEXIBLE_TASK_SCENARIO);
        }
        return -1;
    }

    public static boolean hasAlphaChange(Animation animation) {
        if (animation == null) {
            return false;
        }
        Transformation transformation = new Transformation();
        Transformation transformation2 = new Transformation();
        try {
            animation.getTransformation(0L, transformation);
            animation.getTransformation(animation.getStartOffset() + animation.getDuration(), transformation2);
            return transformation.getAlpha() != transformation2.getAlpha();
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean isActivityInSubscenario(Bundle bundle) {
        return bundle != null && bundle.getBoolean(KEY_FLEXIBLE_ACTIVITY_IN_SUBSCENARIO);
    }

    public static boolean isFlexibleActivity(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FlexibleActivityTransitionHandler.IS_FLEXIBLE);
    }

    public static boolean isFlexibleActivityTransition(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FlexibleTaskTransitionUtils.KEY_FLEXIBLE_ACTIVITY_TRANSITION);
    }

    public static boolean isPsEmbeddedActivityTransition(Bundle bundle) {
        return bundle != null && bundle.getBoolean(KEY_PS_EMBEDDED_ACTIVITY_TRANSITION);
    }
}
