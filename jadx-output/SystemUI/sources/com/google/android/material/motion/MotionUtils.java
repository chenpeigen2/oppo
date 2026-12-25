package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import androidx.core.graphics.PathParser;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.slice.Slice$$ExternalSyntheticBUOutline0;
import com.google.android.material.resources.MaterialAttributes;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MotionUtils {
    public static float getLegacyControlPoint(String[] strArr, int i) throws NumberFormatException {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        Path$$ExternalSyntheticBUOutline0.m(Protection$$ExternalSyntheticOutline0.m(f, "Motion easing control point value must be between 0 and 1; instead got: "));
        return 0.0f;
    }

    public static boolean isLegacyEasingType(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static int resolveThemeDuration(int i, int i2, Context context) {
        TypedValue typedValueResolve = MaterialAttributes.resolve(i, context);
        return (typedValueResolve == null || typedValueResolve.type != 16) ? i2 : typedValueResolve.data;
    }

    public static TimeInterpolator resolveThemeInterpolator(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            Path$$ExternalSyntheticBUOutline0.m("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!isLegacyEasingType(strValueOf, "cubic-bezier") && !isLegacyEasingType(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!isLegacyEasingType(strValueOf, "cubic-bezier")) {
            if (isLegacyEasingType(strValueOf, "path")) {
                return new PathInterpolator(PathParser.createPathFromPathData(LayoutNode$$ExternalSyntheticOutline0.m(1, 5, strValueOf)));
            }
            Path$$ExternalSyntheticBUOutline0.m("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
        if (strArrSplit.length == 4) {
            return new PathInterpolator(getLegacyControlPoint(strArrSplit, 0), getLegacyControlPoint(strArrSplit, 1), getLegacyControlPoint(strArrSplit, 2), getLegacyControlPoint(strArrSplit, 3));
        }
        Slice$$ExternalSyntheticBUOutline0.m(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
        return null;
    }
}
