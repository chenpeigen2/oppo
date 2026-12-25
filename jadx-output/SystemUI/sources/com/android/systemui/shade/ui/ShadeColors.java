package com.android.systemui.shade.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import com.android.internal.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeColors {
    public static final ShadeColors INSTANCE = new ShadeColors();

    public static final int classicShadeNotificationScrimBg(Context context, boolean z, boolean z2) throws Resources.NotFoundException {
        int color = context.getResources().getColor(R.color.edge_effect_device_default_dark, context.getTheme());
        return !z2 ? color : ColorUtils.compositeColors(color, shadePanel(context, z, true));
    }

    public static final int notificationScrim(Context context, boolean z) {
        return z ? ColorUtils.setAlphaComponent(context.getColor(com.android.systemui.R.color.notification_scrim_base), 127) : context.getColor(com.android.systemui.R.color.notification_scrim_fallback);
    }

    public static final int shadePanel(Context context, boolean z, boolean z2) {
        return z ? z2 ? ColorUtils.compositeColors(ColorUtils.compositeColors(context.getResources().getColor(17171372, context.getTheme()), context.getResources().getColor(17171370, context.getTheme())), shadePanelScrimBehind(context)) : ColorUtils.compositeColors(context.getResources().getColor(17171372, context.getTheme()), context.getResources().getColor(17171370, context.getTheme())) : context.getColor(com.android.systemui.R.color.shade_panel_fallback);
    }

    public static final int shadePanelScrimBehind(Context context) {
        return context.getResources().getColor(17171374, context.getTheme());
    }
}
