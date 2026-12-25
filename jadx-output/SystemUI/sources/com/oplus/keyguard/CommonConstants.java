package com.oplus.keyguard;

import com.oplus.keyguard.config.ClockStyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CommonConstants {
    public static final String ADD_ESCAPE_METHOD = "addEscape";
    public static final String BASE_UI_PLUGIN_CLASS_NAME = "com.oplus.keyguard.KeyguardBaseUIPlugin";
    public static final String CLOCK_STYLE_CONFIG = "clockStyleConfig";
    public static final String COLORING_TYPE = "coloringType";
    public static final String ESCAPE_STYLE_DATA = "escapeStyleData";
    public static final String INSTANT_ENGIN_PKG_NAME = "com.nearme.instant.platform";
    public static final String IS_UNESCAPE_METHOD = "isUnescape";
    public static final String IS_UNESCAPE_RESULT = "isUnescapeResult";
    public static final String KEYGUARD_STYLE_CLOCK_PKG_NAME_PREFIX = "com.oplus.keyguard.clock.";
    public static final String LAND_TIME_FONT_HEIGHT = "landTimeFontHeight";
    public static final String MATERIAL_RES_COLORING_TYPE = "materialResColoringType";
    public static final String MATERIAL_RES_TINTCOLOR = "materialResTintColor";
    public static final String MATERIAL_RES_TINT_COLOR_DEPTH_HSL = "materialResTintColorDepthHSL";
    public static final String NEW_STYLE_DATA = "newStyleData";
    public static final String PERSONALITY_CLOCKS_PKG_NAME = "com.oplus.keyguard.personality.clocks";
    public static final String PLUGIN_CLASS_NAME = "com.oplus.keyguard.OplusStyleClockPluginProvider";
    public static final String PORT_TIME_FONT_HEIGHT = "portTimeFontHeight";
    public static final String PRIMARY_COLOR = "primaryColor";
    public static final String PRIMARY_COLOR_DEPTH_HSL = "primaryColorDepthHSL";
    public static final String REMOVE_ESCAPE_METHOD = "removeEscape";
    public static final String STYLE_DATA = "styleData";
    public static final String SYSTEM_UI_PKG = "com.android.systemui";
    public static final String UNESCAPE_CONTENT = "\"styleWidgetsConfig\":";
    public static final String UNESCAPE_STYLE_DATA = "unescapeStyleData";
    public static final String WIDGETS_COMM_CLASS_NAME = "com.oplus.keyguard.style.widgets.comm.WidgetCommImpl";
    public static final String WIDGETS_PLUGIN_CLASS_NAME = "com.oplus.keyguard.style.widgets.container.KeyguardStyleWidgetsPlugin";
    public static final String WIDGETS_PLUGIN_PKG_NAME = "com.oplus.keyguard.style.widgets";
    public static final CommonConstants INSTANCE = new CommonConstants();
    private static final ClockStyle DEFAULT_CLOCK_STYLE = ClockStyle.CENTER_HORIZONTAL_SINGLE_CLOCK;

    public final ClockStyle getDEFAULT_CLOCK_STYLE() {
        return DEFAULT_CLOCK_STYLE;
    }
}
