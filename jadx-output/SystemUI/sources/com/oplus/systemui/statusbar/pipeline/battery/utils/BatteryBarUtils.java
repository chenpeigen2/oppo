package com.oplus.systemui.statusbar.pipeline.battery.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.VectorDrawable;
import android.util.Log;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BatteryBarUtils {
    public static final BatteryBarUtils INSTANCE = new BatteryBarUtils();
    private static final String TAG = "BatteryBarUtils";

    public static final Pair<Float, Float> getDrawableOriginSize(Context context, int i) throws Resources.NotFoundException {
        Float fValueOf = Float.valueOf(0.0f);
        try {
            return context.getResources().getDrawable(i) != null ? new Pair<>(Float.valueOf(r2.getIntrinsicWidth()), Float.valueOf(r2.getIntrinsicHeight())) : new Pair<>(fValueOf, fValueOf);
        } catch (Resources.NotFoundException e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "BatteryBarUtils-->".concat("getDrawableOriginSize failed! " + e));
            }
            return new Pair<>(fValueOf, fValueOf);
        }
    }

    public static final Pair<Float, Float> getThirdThemePicPadding(Context context, int i) throws Resources.NotFoundException {
        Pair<Float, Float> drawableOriginSize = getDrawableOriginSize(context, i);
        float dimension = context.getResources().getDimension(R.dimen.status_bar_battery_horizontal_width);
        float dimension2 = context.getResources().getDimension(R.dimen.status_bar_battery_horizontal_height);
        float fMax = Math.max(dimension - drawableOriginSize.getFirst().floatValue(), 0.0f);
        float fMax2 = Math.max(dimension2 - drawableOriginSize.getSecond().floatValue(), 0.0f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Float first = drawableOriginSize.getFirst();
            Float second = drawableOriginSize.getSecond();
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("batteryWidth: ", dimension, ", batteryHeight: ", dimension2, " ,DrawableOriginSize width: ");
            sbM.append(first);
            sbM.append(" ,height: ");
            sbM.append(second);
            sbM.append(",widthPadding: ");
            Log.d("SystemUi--Statusbar", KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, fMax, ", heightPadding:", fMax2, "BatteryBarUtils-->"));
        }
        return new Pair<>(Float.valueOf(fMax / 2.0f), Float.valueOf(fMax2 / 2.0f));
    }

    public static final boolean hasThirdPictureO14(Context context) {
        return ((context.getResources().getDrawable(R.drawable.stat_battery_pb) instanceof VectorDrawable) || (context.getResources().getDrawable(R.drawable.stat_battery) instanceof VectorDrawable)) ? false : true;
    }

    public static final boolean percentageInHasThirdPicture(Context context) {
        return ((context.getResources().getDrawable(R.drawable.stat_battery_horizontal_frame) instanceof VectorDrawable) && (context.getResources().getDrawable(R.drawable.stat_battery_horizontal_progress_bg) instanceof VectorDrawable) && (context.getResources().getDrawable(R.drawable.stat_battery_horizontal_bg) instanceof VectorDrawable)) ? false : true;
    }

    public static final boolean percentageOutHasThirdPicture(Context context) {
        return ((context.getResources().getDrawable(R.drawable.stat_battery_horizontal_percent_out_no_padding_bg) instanceof VectorDrawable) || (context.getResources().getDrawable(R.drawable.stat_battery_horizontal_percent_out_no_padding_progress) instanceof VectorDrawable)) ? false : true;
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public static final boolean useHorizontalStyleOf14(Context context, boolean z) {
        return z && context.getResources().getInteger(R.integer.stat_battery_theme_mode) > 0 && hasThirdPictureO14(context);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public static final boolean useHorizontalStyleOf15(Context context, boolean z, boolean z2, int i) {
        if (z2 && i >= 15) {
            return true;
        }
        if (z && percentageInHasThirdPicture(context)) {
            return true;
        }
        return !z && percentageOutHasThirdPicture(context);
    }
}
