package com.google.android.material.resources;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MaterialAttributes {
    public static TypedValue resolve(int i, Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean resolveBoolean(Context context, int i, boolean z) {
        TypedValue typedValueResolve = resolve(i, context);
        return (typedValueResolve == null || typedValueResolve.type != 18) ? z : typedValueResolve.data != 0;
    }

    public static TypedValue resolveTypedValueOrThrow(int i, View view) {
        Context context = view.getContext();
        String canonicalName = view.getClass().getCanonicalName();
        TypedValue typedValueResolve = resolve(i, context);
        if (typedValueResolve != null) {
            return typedValueResolve;
        }
        JsonUtil$$ExternalSyntheticBUOutline0.m("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{canonicalName, context.getResources().getResourceName(i)});
        return null;
    }
}
