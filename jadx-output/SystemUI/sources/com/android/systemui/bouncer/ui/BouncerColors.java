package com.android.systemui.bouncer.ui;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.common.shared.colors.SurfaceEffectColors;
import com.android.systemui.shade.ui.ShadeColors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BouncerColors {
    public static final BouncerColors INSTANCE = new BouncerColors();

    public static final int pinActionBg(Context context) {
        return context.getColor(R.color.pin_bouncer_action_button_bg);
    }

    public static final int pinDigitBg(Context context) {
        return SurfaceEffectColors.surfaceEffect1(context);
    }

    public static final int surfaceColor(Context context, boolean z) {
        return z ? ShadeColors.shadePanel(context, z, true) : context.getColor(R.color.bouncer_fallback_bg);
    }
}
