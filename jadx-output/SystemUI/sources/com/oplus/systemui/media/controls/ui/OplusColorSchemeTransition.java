package com.oplus.systemui.media.controls.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.animation.ColorSchemeTransition;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.surfaceeffects.view.ripple.MultiRippleController;
import com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusColorSchemeTransition extends ColorSchemeTransition {
    private final ColorStateList bgColorList;
    public final int oplusMediaIconTint;
    public final int oplusMediaPanelBgColor;
    public final int oplusTextPrimary;
    public final int oplusTextSecondary;
    public final int seamlessButtonBgColor;
    private final ColorStateList textColorList;

    public OplusColorSchemeTransition(Context context, MediaViewHolder mediaViewHolder, MultiRippleController multiRippleController, TurbulenceNoiseController turbulenceNoiseController) throws Resources.NotFoundException {
        super(context, mediaViewHolder, multiRippleController, turbulenceNoiseController);
        int color = context.getResources().getColor(R.color.media_panel_bg_blur);
        this.oplusMediaPanelBgColor = color;
        this.oplusMediaIconTint = context.getResources().getColor(R.color.media_panel_text_primary);
        int color2 = context.getResources().getColor(R.color.coui_color_primary_neutral);
        this.oplusTextPrimary = color2;
        this.oplusTextSecondary = context.getResources().getColor(R.color.coui_color_secondary_neutral);
        this.seamlessButtonBgColor = context.getColor(R.color.coui_button_sub_disable);
        this.bgColorList = ColorStateList.valueOf(color);
        this.textColorList = ColorStateList.valueOf(color2);
    }

    public final ColorStateList getBgColorList() {
        return this.bgColorList;
    }

    public final int getOplusMediaIconTint() {
        return this.oplusMediaIconTint;
    }

    public final int getOplusMediaPanelBgColor() {
        return this.oplusMediaPanelBgColor;
    }

    public final int getOplusTextPrimary() {
        return this.oplusTextPrimary;
    }

    public final int getOplusTextSecondary() {
        return this.oplusTextSecondary;
    }

    public final int getSeamlessButtonBgColor() {
        return this.seamlessButtonBgColor;
    }

    public final ColorStateList getTextColorList() {
        return this.textColorList;
    }
}
