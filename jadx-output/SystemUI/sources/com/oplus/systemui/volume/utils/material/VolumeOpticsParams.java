package com.oplus.systemui.volume.utils.material;

import android.graphics.Color;
import com.oplus.posteffect.params.OpticsParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeOpticsParams {
    public static final VolumeOpticsParams INSTANCE = new VolumeOpticsParams();
    private static final Color OPTICS_COLOR;
    private static final OpticsParams PANEL_BAR_DARK;
    private static final OpticsParams PANEL_BAR_LIGHT;
    private static final OpticsParams PANEL_PROGRESS_DARK;
    private static final OpticsParams PANEL_PROGRESS_LIGHT;
    private static final OpticsParams SETTINGS_BUTTON_DARK;
    private static final OpticsParams SETTINGS_BUTTON_LIGHT;
    private static final OpticsParams SIDE_ACCESSORY_OPTICS;
    private static final OpticsParams SIDE_BAR_OPTICS;
    private static final OpticsParams SIDE_PROGRESS_OPTICS;

    static {
        Color colorValueOf = Color.valueOf(-1);
        OPTICS_COLOR = colorValueOf;
        SIDE_BAR_OPTICS = new OpticsParams(colorValueOf, 0.05f, 0.0f, 0.0f, 0.65f, 0.85f, 60.0f);
        SIDE_PROGRESS_OPTICS = new OpticsParams(colorValueOf, 0.1f, 0.0f, 0.0f, 0.65f, 0.85f, 60.0f);
        PANEL_BAR_LIGHT = new OpticsParams(colorValueOf, 0.05f, 0.0f, 0.0f, 0.65f, 0.85f, 60.0f);
        PANEL_BAR_DARK = new OpticsParams(colorValueOf, 0.01f, 0.0f, 0.0f, 0.65f, 0.85f, 60.0f);
        PANEL_PROGRESS_LIGHT = new OpticsParams(colorValueOf, 0.1f, 0.0f, 0.0f, 0.65f, 0.85f, 60.0f);
        PANEL_PROGRESS_DARK = new OpticsParams(colorValueOf, 0.1f, 0.0f, 0.0f, 0.65f, 0.85f, 80.0f);
        SETTINGS_BUTTON_LIGHT = new OpticsParams(colorValueOf, 0.05f, 0.0f, 0.0f, 0.65f, 0.65f, 25.0f);
        SETTINGS_BUTTON_DARK = new OpticsParams(colorValueOf, 0.01f, 0.0f, 0.0f, 0.65f, 0.65f, 25.0f);
        SIDE_ACCESSORY_OPTICS = new OpticsParams(colorValueOf, 0.05f, 0.0f, 0.0f, 0.65f, 0.65f, 28.0f);
    }

    public final OpticsParams barOptics(float f, boolean z) {
        return f < 1.0f ? SIDE_BAR_OPTICS : z ? PANEL_BAR_DARK : PANEL_BAR_LIGHT;
    }

    public final OpticsParams progressOptics(float f, boolean z) {
        return f < 1.0f ? SIDE_PROGRESS_OPTICS : z ? PANEL_PROGRESS_DARK : PANEL_PROGRESS_LIGHT;
    }

    public final OpticsParams settingsButtonOptics(boolean z) {
        return z ? SETTINGS_BUTTON_DARK : SETTINGS_BUTTON_LIGHT;
    }

    public final OpticsParams sideAccessoryOptics() {
        return SIDE_ACCESSORY_OPTICS;
    }
}
