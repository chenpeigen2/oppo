package com.oplus.systemui.volume.utils.material;

import android.graphics.Color;
import com.oplus.posteffect.params.InnerShadowParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeInnerShadowParams {
    public static final VolumeInnerShadowParams INSTANCE = new VolumeInnerShadowParams();
    private static final InnerShadowParams PANEL_BAR_DARK;
    private static final InnerShadowParams PANEL_BAR_LIGHT;
    private static final InnerShadowParams PANEL_PROGRESS_DARK;
    private static final InnerShadowParams PANEL_PROGRESS_LIGHT;
    private static final InnerShadowParams SETTINGS_BUTTON_DARK;
    private static final InnerShadowParams SETTINGS_BUTTON_LIGHT;
    private static final Color SHADOW_COLOR;
    private static final InnerShadowParams SIDE_ACCESSORY_SHADOW;
    private static final InnerShadowParams SIDE_BAR_SHADOW;
    private static final InnerShadowParams SIDE_PROGRESS_SHADOW;

    static {
        Color colorValueOf = Color.valueOf(Color.parseColor("#FFFFFFFF"));
        SHADOW_COLOR = colorValueOf;
        SIDE_BAR_SHADOW = new InnerShadowParams(colorValueOf, 0.15f, 0.0f, 0.0f, 40.0f, 0.0f, 65.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
        SIDE_PROGRESS_SHADOW = new InnerShadowParams(colorValueOf, 0.28f, 0.0f, 0.0f, 52.0f, 0.0f, 80.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
        PANEL_BAR_LIGHT = new InnerShadowParams(colorValueOf, 0.15f, 0.0f, 0.0f, 40.0f, 0.0f, 65.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
        PANEL_BAR_DARK = new InnerShadowParams(colorValueOf, 0.07f, 0.0f, 0.0f, 40.0f, 0.0f, 65.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
        PANEL_PROGRESS_LIGHT = new InnerShadowParams(colorValueOf, 0.15f, 0.0f, 0.0f, 40.0f, 0.0f, 80.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
        PANEL_PROGRESS_DARK = new InnerShadowParams(colorValueOf, 0.15f, 0.0f, 0.0f, 40.0f, 0.0f, 80.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
        SETTINGS_BUTTON_LIGHT = new InnerShadowParams(colorValueOf, 0.15f, 0.0f, 0.0f, 40.0f, 0.0f, 36.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
        SETTINGS_BUTTON_DARK = new InnerShadowParams(colorValueOf, 0.07f, 0.0f, 0.0f, 40.0f, 0.0f, 36.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
        SIDE_ACCESSORY_SHADOW = new InnerShadowParams(colorValueOf, 0.15f, 0.0f, 0.0f, 24.0f, 0.0f, 20.0f, 1.3f, 1.3f, 20.0f, 0.5f, 6.0f, 20.0f, 0.3f);
    }

    public final InnerShadowParams barInnerShadow(float f, boolean z) {
        return f < 1.0f ? SIDE_BAR_SHADOW : z ? PANEL_BAR_DARK : PANEL_BAR_LIGHT;
    }

    public final InnerShadowParams progressInnerShadow(float f, boolean z) {
        return f < 1.0f ? SIDE_PROGRESS_SHADOW : z ? PANEL_PROGRESS_DARK : PANEL_PROGRESS_LIGHT;
    }

    public final InnerShadowParams settingsButtonInnerShadow(boolean z) {
        return z ? SETTINGS_BUTTON_DARK : SETTINGS_BUTTON_LIGHT;
    }

    public final InnerShadowParams sideAccessoryInnerShadow() {
        return SIDE_ACCESSORY_SHADOW;
    }
}
