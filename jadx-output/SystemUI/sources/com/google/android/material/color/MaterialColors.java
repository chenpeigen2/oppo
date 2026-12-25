package com.google.android.material.color;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.resources.MaterialAttributes;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MaterialColors {
    public static int compositeARGBWithAlpha(int i, int i2) {
        return ColorUtils.setAlphaComponent(i, (Color.alpha(i) * i2) / 255);
    }

    public static int getColor(Context context, int i, String str) {
        TypedValue typedValueResolve = MaterialAttributes.resolve(i, context);
        if (typedValueResolve != null) {
            return resolveColor(context, typedValueResolve);
        }
        JsonUtil$$ExternalSyntheticBUOutline0.m("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i)});
        return 0;
    }

    public static ColorStateList getColorStateListOrNull(int i, Context context) {
        TypedValue typedValueResolve = MaterialAttributes.resolve(i, context);
        if (typedValueResolve == null) {
            return null;
        }
        int i2 = typedValueResolve.resourceId;
        if (i2 != 0) {
            return ResourcesCompat.getColorStateList(context.getTheme(), context.getResources(), i2);
        }
        int i3 = typedValueResolve.data;
        if (i3 != 0) {
            return ColorStateList.valueOf(i3);
        }
        return null;
    }

    public static boolean isColorLight(int i) {
        return i != 0 && ColorUtils.calculateLuminance(i) > 0.5d;
    }

    public static int layer(float f, int i, int i2) {
        return ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    public static int resolveColor(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? context.getColor(i) : typedValue.data;
    }

    public static int getColor(int i, View view) {
        return resolveColor(view.getContext(), MaterialAttributes.resolveTypedValueOrThrow(i, view));
    }

    public static int getColor(int i, int i2, Context context) {
        TypedValue typedValueResolve = MaterialAttributes.resolve(i, context);
        Integer numValueOf = typedValueResolve != null ? Integer.valueOf(resolveColor(context, typedValueResolve)) : null;
        return numValueOf != null ? numValueOf.intValue() : i2;
    }
}
