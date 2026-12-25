package com.android.systemui.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DimensionKt {
    public static final float dpToPx(Number number, DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(1, number.floatValue(), displayMetrics);
    }

    public static final float dpToPx(Number number, Resources resources) {
        return dpToPx(number, resources.getDisplayMetrics());
    }

    public static final float dpToPx(Number number, Context context) {
        return dpToPx(number, context.getResources());
    }
}
