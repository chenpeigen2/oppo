package com.coui.appcompat.contextutil;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.R;
import com.support.appcompat.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class COUIContextUtil {
    public COUIContextUtil(Context context) {
    }

    public static int getAttrColor(Context context, int i) {
        if (i == R.attr.couiColorFocus || i == R.attr.couiColorDisable) {
            return ColorUtils.setAlphaComponent(getAttrColor(R.attr.couiColorContainerTheme, 0, context), Color.alpha(getAttrColor(i, 0, context)));
        }
        if (i != R.attr.couiColorFocusOutline) {
            return getAttrColor(i, 0, context);
        }
        return ColorUtils.setAlphaComponent(getAttrColor(R.attr.couiColorLabelTheme, 0, context), Color.alpha(getAttrColor(i, 0, context)));
    }

    public static int getAttrDimens(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static float getAttrDimensFloat(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        return dimension;
    }

    public static float getAttrFloat(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        float f = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        return f;
    }

    public static float getFloat(int i, Context context) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        try {
            context.getResources().getValue(i, typedValue, true);
            return typedValue.getFloat();
        } catch (Resources.NotFoundException | NumberFormatException e) {
            Log.e("COUIContextUtil", "getFloat: failed error=" + e);
            return 0.0f;
        }
    }

    public static boolean isCOUIDarkTheme(Context context) {
        if (context == null) {
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    public void setContext(Context context) {
    }

    public static int getAttrColor(int i, int i2, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }
}
