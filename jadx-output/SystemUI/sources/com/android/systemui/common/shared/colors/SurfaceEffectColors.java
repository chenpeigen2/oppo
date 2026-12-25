package com.android.systemui.common.shared.colors;

import android.R;
import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SurfaceEffectColors {
    public static final SurfaceEffectColors INSTANCE = new SurfaceEffectColors();

    public static final int surfaceEffect0(Context context) {
        return context.getResources().getColor(R.color.edge_effect_device_default_dark, context.getTheme());
    }

    public static final int surfaceEffect1(Context context) {
        return context.getResources().getColor(R.color.error_color_device_default_dark, context.getTheme());
    }

    public static final int surfaceEffect2(Context context) {
        return context.getResources().getColor(R.color.error_color_device_default_light, context.getTheme());
    }

    public static final int surfaceEffect3(Context context) {
        return context.getResources().getColor(R.color.error_color_material_dark, context.getTheme());
    }
}
