package com.google.android.setupcompat.partnerconfig;

import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.onehanded.OneHandedConstant;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CONFIG_STATUS_BAR_BACKGROUND' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PartnerConfig {
    public static final /* synthetic */ PartnerConfig[] $VALUES;
    public static final PartnerConfig CONFIG_ACCOUNT_AVATAR_MARGIN_END;
    public static final PartnerConfig CONFIG_ACCOUNT_AVATAR_SIZE;
    public static final PartnerConfig CONFIG_ACCOUNT_CONTAINER_MARGIN_BOTTOM;
    public static final PartnerConfig CONFIG_ACCOUNT_CONTAINER_MARGIN_TOP;
    public static final PartnerConfig CONFIG_ACCOUNT_NAME_FONT_FAMILY;
    public static final PartnerConfig CONFIG_ACCOUNT_NAME_TEXT_SIZE;
    public static final PartnerConfig CONFIG_ASSISTIVE_OPTIONS_ACTIVITY_NAME;
    public static final PartnerConfig CONFIG_ASSISTIVE_OPTIONS_PACKAGE_NAME;
    public static final PartnerConfig CONFIG_CARD_VIEW_INTRINSIC_HEIGHT;
    public static final PartnerConfig CONFIG_CARD_VIEW_INTRINSIC_WIDTH;
    public static final PartnerConfig CONFIG_CONTENT_PADDING_TOP;
    public static final PartnerConfig CONFIG_DESCRIPTION_FONT_FAMILY;
    public static final PartnerConfig CONFIG_DESCRIPTION_FONT_WEIGHT;
    public static final PartnerConfig CONFIG_DESCRIPTION_LINK_FONT_FAMILY;
    public static final PartnerConfig CONFIG_DESCRIPTION_LINK_TEXT_COLOR;
    public static final PartnerConfig CONFIG_DESCRIPTION_TEXT_COLOR;
    public static final PartnerConfig CONFIG_DESCRIPTION_TEXT_MARGIN_BOTTOM;
    public static final PartnerConfig CONFIG_DESCRIPTION_TEXT_MARGIN_TOP;
    public static final PartnerConfig CONFIG_DESCRIPTION_TEXT_SIZE;
    public static final PartnerConfig CONFIG_FOOTER_BAR_BG_COLOR;
    public static final PartnerConfig CONFIG_FOOTER_BAR_HIDE_WHEN_IME_SHOWN;
    public static final PartnerConfig CONFIG_FOOTER_BAR_MIN_HEIGHT;
    public static final PartnerConfig CONFIG_FOOTER_BAR_MORE_TO_SCROLL_BG_COLOR;
    public static final PartnerConfig CONFIG_FOOTER_BAR_PADDING_END;
    public static final PartnerConfig CONFIG_FOOTER_BAR_PADDING_START;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ALIGNED_END;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_DISABLED_ALPHA;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_DISABLED_BG_COLOR;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_FONT_FAMILY;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_FONT_WEIGHT;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ICON_ADD_ANOTHER;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ICON_CANCEL;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ICON_CLEAR;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ICON_DONE;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ICON_NEXT;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ICON_OPT_IN;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ICON_SKIP;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_ICON_STOP;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_MIDDLE_SPACE;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_MIN_HEIGHT;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_PADDING_BOTTOM;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_PADDING_TOP;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_RADIUS;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_STACK_MIDDLE_SPACE;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_TEXT_SIZE;
    public static final PartnerConfig CONFIG_FOOTER_BUTTON_TEXT_STYLE;
    public static final PartnerConfig CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR;
    public static final PartnerConfig CONFIG_FOOTER_PRIMARY_BUTTON_DISABLED_TEXT_COLOR;
    public static final PartnerConfig CONFIG_FOOTER_PRIMARY_BUTTON_MARGIN_START;
    public static final PartnerConfig CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR;
    public static final PartnerConfig CONFIG_FOOTER_SECONDARY_BUTTON_BG_COLOR;
    public static final PartnerConfig CONFIG_FOOTER_SECONDARY_BUTTON_DISABLED_TEXT_COLOR;
    public static final PartnerConfig CONFIG_FOOTER_SECONDARY_BUTTON_MARGIN_START;
    public static final PartnerConfig CONFIG_FOOTER_SECONDARY_BUTTON_TEXT_COLOR;
    public static final PartnerConfig CONFIG_HEADER_AREA_BACKGROUND_COLOR;
    public static final PartnerConfig CONFIG_HEADER_AUTO_SIZE_ENABLED;
    public static final PartnerConfig CONFIG_HEADER_AUTO_SIZE_LINE_SPACING_EXTRA;
    public static final PartnerConfig CONFIG_HEADER_AUTO_SIZE_MAX_LINE_OF_MAX_SIZE;
    public static final PartnerConfig CONFIG_HEADER_AUTO_SIZE_MAX_TEXT_SIZE;
    public static final PartnerConfig CONFIG_HEADER_AUTO_SIZE_MIN_TEXT_SIZE;
    public static final PartnerConfig CONFIG_HEADER_CONTAINER_MARGIN_BOTTOM;
    public static final PartnerConfig CONFIG_HEADER_FONT_FAMILY;
    public static final PartnerConfig CONFIG_HEADER_FONT_VARIATION_SETTINGS;
    public static final PartnerConfig CONFIG_HEADER_FONT_WEIGHT;
    public static final PartnerConfig CONFIG_HEADER_PROGRESS_BAR_COMMON_STYLE;
    public static final PartnerConfig CONFIG_HEADER_TEXT_COLOR;
    public static final PartnerConfig CONFIG_HEADER_TEXT_MARGIN_BOTTOM;
    public static final PartnerConfig CONFIG_HEADER_TEXT_MARGIN_TOP;
    public static final PartnerConfig CONFIG_HEADER_TEXT_SIZE;
    public static final PartnerConfig CONFIG_ICON_COLOR;
    public static final PartnerConfig CONFIG_ICON_MARGIN_TOP;
    public static final PartnerConfig CONFIG_ICON_SIZE;
    public static final PartnerConfig CONFIG_ILLUSTRATION_MAX_HEIGHT;
    public static final PartnerConfig CONFIG_ILLUSTRATION_MAX_WIDTH;
    public static final PartnerConfig CONFIG_ITEMS_BACKGROUND_COLOR;
    public static final PartnerConfig CONFIG_ITEMS_DIVIDER_SHOWN;
    public static final PartnerConfig CONFIG_ITEMS_GROUP_CORNER_RADIUS;
    public static final PartnerConfig CONFIG_ITEMS_MIN_HEIGHT;
    public static final PartnerConfig CONFIG_ITEMS_PADDING_BOTTOM;
    public static final PartnerConfig CONFIG_ITEMS_PADDING_TOP;
    public static final PartnerConfig CONFIG_ITEMS_SUMMARY_FONT_FAMILY;
    public static final PartnerConfig CONFIG_ITEMS_SUMMARY_MARGIN_TOP;
    public static final PartnerConfig CONFIG_ITEMS_SUMMARY_TEXT_SIZE;
    public static final PartnerConfig CONFIG_ITEMS_TITLE_FONT_FAMILY;
    public static final PartnerConfig CONFIG_ITEMS_TITLE_FONT_VARIATION_SETTINGS;
    public static final PartnerConfig CONFIG_ITEMS_TITLE_TEXT_SIZE;
    public static final PartnerConfig CONFIG_LAND_MIDDLE_HORIZONTAL_SPACING;
    public static final PartnerConfig CONFIG_LAYOUT_BACKGROUND_COLOR;
    public static final PartnerConfig CONFIG_LAYOUT_GRAVITY;
    public static final PartnerConfig CONFIG_LAYOUT_MARGIN_END;
    public static final PartnerConfig CONFIG_LAYOUT_MARGIN_START;
    public static final PartnerConfig CONFIG_LIGHT_NAVIGATION_BAR;
    public static final PartnerConfig CONFIG_LIGHT_STATUS_BAR;
    public static final PartnerConfig CONFIG_LOADING_LAYOUT_FULL_SCREEN_ILLUSTRATION_ENABLED;
    public static final PartnerConfig CONFIG_LOADING_LAYOUT_HEADER_HEIGHT;
    public static final PartnerConfig CONFIG_LOADING_LAYOUT_PADDING_BOTTOM;
    public static final PartnerConfig CONFIG_LOADING_LAYOUT_PADDING_END;
    public static final PartnerConfig CONFIG_LOADING_LAYOUT_PADDING_START;
    public static final PartnerConfig CONFIG_LOADING_LAYOUT_PADDING_TOP;
    public static final PartnerConfig CONFIG_LOADING_LAYOUT_WAIT_FOR_ANIMATION_FINISHED;
    public static final PartnerConfig CONFIG_LOADING_LOTTIE_ACCOUNT;
    public static final PartnerConfig CONFIG_LOADING_LOTTIE_CONNECTION;
    public static final PartnerConfig CONFIG_LOADING_LOTTIE_DEFAULT;
    public static final PartnerConfig CONFIG_LOADING_LOTTIE_FINAL_HOLD;
    public static final PartnerConfig CONFIG_LOADING_LOTTIE_UPDATE;
    public static final PartnerConfig CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_ACCOUNT;
    public static final PartnerConfig CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_CONNECTION;
    public static final PartnerConfig CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_DEFAULT;
    public static final PartnerConfig CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_FINAL_HOLD;
    public static final PartnerConfig CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_UPDATE;
    public static final PartnerConfig CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_ACCOUNT;
    public static final PartnerConfig CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_CONNECTION;
    public static final PartnerConfig CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_DEFAULT;
    public static final PartnerConfig CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_FINAL_HOLD;
    public static final PartnerConfig CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_UPDATE;
    public static final PartnerConfig CONFIG_NAVIGATION_BAR_BG_COLOR;
    public static final PartnerConfig CONFIG_NAVIGATION_BAR_DIVIDER_COLOR;
    public static final PartnerConfig CONFIG_PROGRESS_BAR_MARGIN_BOTTOM;
    public static final PartnerConfig CONFIG_PROGRESS_BAR_MARGIN_TOP;
    public static final PartnerConfig CONFIG_PROGRESS_ILLUSTRATION_ACCOUNT;
    public static final PartnerConfig CONFIG_PROGRESS_ILLUSTRATION_CONNECTION;
    public static final PartnerConfig CONFIG_PROGRESS_ILLUSTRATION_DEFAULT;
    public static final PartnerConfig CONFIG_PROGRESS_ILLUSTRATION_FINAL_HOLD;
    public static final PartnerConfig CONFIG_PROGRESS_ILLUSTRATION_UPDATE;
    public static final PartnerConfig CONFIG_STATUS_BAR_BACKGROUND;
    private final String resourceName;
    private final ResourceType resourceType;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResourceType {
        public static final /* synthetic */ ResourceType[] $VALUES;
        public static final ResourceType BOOL;
        public static final ResourceType COLOR;
        public static final ResourceType DIMENSION;
        public static final ResourceType DRAWABLE;
        public static final ResourceType FRACTION;
        public static final ResourceType ILLUSTRATION;
        public static final ResourceType INTEGER;
        public static final ResourceType STRING;
        public static final ResourceType STRING_ARRAY;

        static {
            ResourceType resourceType = new ResourceType("INTEGER", 0);
            INTEGER = resourceType;
            ResourceType resourceType2 = new ResourceType("BOOL", 1);
            BOOL = resourceType2;
            ResourceType resourceType3 = new ResourceType("COLOR", 2);
            COLOR = resourceType3;
            ResourceType resourceType4 = new ResourceType("DRAWABLE", 3);
            DRAWABLE = resourceType4;
            ResourceType resourceType5 = new ResourceType("STRING", 4);
            STRING = resourceType5;
            ResourceType resourceType6 = new ResourceType("DIMENSION", 5);
            DIMENSION = resourceType6;
            ResourceType resourceType7 = new ResourceType("FRACTION", 6);
            FRACTION = resourceType7;
            ResourceType resourceType8 = new ResourceType("ILLUSTRATION", 7);
            ILLUSTRATION = resourceType8;
            ResourceType resourceType9 = new ResourceType("STRING_ARRAY", 8);
            STRING_ARRAY = resourceType9;
            $VALUES = new ResourceType[]{resourceType, resourceType2, resourceType3, resourceType4, resourceType5, resourceType6, resourceType7, resourceType8, resourceType9};
        }

        public static ResourceType valueOf(String str) {
            return (ResourceType) Enum.valueOf(ResourceType.class, str);
        }

        public static ResourceType[] values() {
            return (ResourceType[]) $VALUES.clone();
        }
    }

    static {
        ResourceType resourceType = ResourceType.DRAWABLE;
        PartnerConfig partnerConfig = new PartnerConfig("CONFIG_STATUS_BAR_BACKGROUND", 0, "setup_compat_status_bar_background", resourceType);
        CONFIG_STATUS_BAR_BACKGROUND = partnerConfig;
        ResourceType resourceType2 = ResourceType.BOOL;
        PartnerConfig partnerConfig2 = new PartnerConfig("CONFIG_LIGHT_STATUS_BAR", 1, "setup_compat_light_status_bar", resourceType2);
        CONFIG_LIGHT_STATUS_BAR = partnerConfig2;
        ResourceType resourceType3 = ResourceType.COLOR;
        PartnerConfig partnerConfig3 = new PartnerConfig("CONFIG_NAVIGATION_BAR_BG_COLOR", 2, "setup_compat_navigation_bar_bg_color", resourceType3);
        CONFIG_NAVIGATION_BAR_BG_COLOR = partnerConfig3;
        PartnerConfig partnerConfig4 = new PartnerConfig("CONFIG_NAVIGATION_BAR_DIVIDER_COLOR", 3, "setup_compat_navigation_bar_divider_color", resourceType3);
        CONFIG_NAVIGATION_BAR_DIVIDER_COLOR = partnerConfig4;
        PartnerConfig partnerConfig5 = new PartnerConfig("CONFIG_FOOTER_BAR_BG_COLOR", 4, "setup_compat_footer_bar_bg_color", resourceType3);
        CONFIG_FOOTER_BAR_BG_COLOR = partnerConfig5;
        PartnerConfig partnerConfig6 = new PartnerConfig("CONFIG_FOOTER_BAR_MORE_TO_SCROLL_BG_COLOR", 5, "setup_compat_footer_bar_more_to_scroll_bg_color", resourceType3);
        CONFIG_FOOTER_BAR_MORE_TO_SCROLL_BG_COLOR = partnerConfig6;
        ResourceType resourceType4 = ResourceType.DIMENSION;
        PartnerConfig partnerConfig7 = new PartnerConfig("CONFIG_FOOTER_BAR_MIN_HEIGHT", 6, "setup_compat_footer_bar_min_height", resourceType4);
        CONFIG_FOOTER_BAR_MIN_HEIGHT = partnerConfig7;
        PartnerConfig partnerConfig8 = new PartnerConfig("CONFIG_FOOTER_BAR_PADDING_START", 7, "setup_compat_footer_bar_padding_start", resourceType4);
        CONFIG_FOOTER_BAR_PADDING_START = partnerConfig8;
        PartnerConfig partnerConfig9 = new PartnerConfig("CONFIG_FOOTER_BAR_PADDING_END", 8, "setup_compat_footer_bar_padding_end", resourceType4);
        CONFIG_FOOTER_BAR_PADDING_END = partnerConfig9;
        PartnerConfig partnerConfig10 = new PartnerConfig("CONFIG_LIGHT_NAVIGATION_BAR", 9, "setup_compat_light_navigation_bar", resourceType2);
        CONFIG_LIGHT_NAVIGATION_BAR = partnerConfig10;
        ResourceType resourceType5 = ResourceType.STRING;
        PartnerConfig partnerConfig11 = new PartnerConfig("CONFIG_FOOTER_BUTTON_FONT_FAMILY", 10, "setup_compat_footer_button_font_family", resourceType5);
        CONFIG_FOOTER_BUTTON_FONT_FAMILY = partnerConfig11;
        ResourceType resourceType6 = ResourceType.INTEGER;
        PartnerConfig partnerConfig12 = new PartnerConfig("CONFIG_FOOTER_BUTTON_FONT_WEIGHT", 11, "setup_compat_footer_button_font_weight", resourceType6);
        CONFIG_FOOTER_BUTTON_FONT_WEIGHT = partnerConfig12;
        PartnerConfig partnerConfig13 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ICON_ADD_ANOTHER", 12, "setup_compat_footer_button_icon_add_another", resourceType);
        CONFIG_FOOTER_BUTTON_ICON_ADD_ANOTHER = partnerConfig13;
        PartnerConfig partnerConfig14 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ICON_CANCEL", 13, "setup_compat_footer_button_icon_cancel", resourceType);
        CONFIG_FOOTER_BUTTON_ICON_CANCEL = partnerConfig14;
        PartnerConfig partnerConfig15 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ICON_CLEAR", 14, "setup_compat_footer_button_icon_clear", resourceType);
        CONFIG_FOOTER_BUTTON_ICON_CLEAR = partnerConfig15;
        PartnerConfig partnerConfig16 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ICON_DONE", 15, "setup_compat_footer_button_icon_done", resourceType);
        CONFIG_FOOTER_BUTTON_ICON_DONE = partnerConfig16;
        PartnerConfig partnerConfig17 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ICON_NEXT", 16, "setup_compat_footer_button_icon_next", resourceType);
        CONFIG_FOOTER_BUTTON_ICON_NEXT = partnerConfig17;
        PartnerConfig partnerConfig18 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ICON_OPT_IN", 17, "setup_compat_footer_button_icon_opt_in", resourceType);
        CONFIG_FOOTER_BUTTON_ICON_OPT_IN = partnerConfig18;
        PartnerConfig partnerConfig19 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ICON_SKIP", 18, "setup_compat_footer_button_icon_skip", resourceType);
        CONFIG_FOOTER_BUTTON_ICON_SKIP = partnerConfig19;
        PartnerConfig partnerConfig20 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ICON_STOP", 19, "setup_compat_footer_button_icon_stop", resourceType);
        CONFIG_FOOTER_BUTTON_ICON_STOP = partnerConfig20;
        PartnerConfig partnerConfig21 = new PartnerConfig("CONFIG_FOOTER_BUTTON_PADDING_TOP", 20, "setup_compat_footer_button_padding_top", resourceType4);
        CONFIG_FOOTER_BUTTON_PADDING_TOP = partnerConfig21;
        PartnerConfig partnerConfig22 = new PartnerConfig("CONFIG_FOOTER_BUTTON_PADDING_BOTTOM", 21, "setup_compat_footer_button_padding_bottom", resourceType4);
        CONFIG_FOOTER_BUTTON_PADDING_BOTTOM = partnerConfig22;
        PartnerConfig partnerConfig23 = new PartnerConfig("CONFIG_FOOTER_BUTTON_RADIUS", 22, "setup_compat_footer_button_radius", resourceType4);
        CONFIG_FOOTER_BUTTON_RADIUS = partnerConfig23;
        ResourceType resourceType7 = ResourceType.FRACTION;
        PartnerConfig partnerConfig24 = new PartnerConfig("CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA", 23, "setup_compat_footer_button_ripple_alpha", resourceType7);
        CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA = partnerConfig24;
        PartnerConfig partnerConfig25 = new PartnerConfig("CONFIG_FOOTER_BUTTON_TEXT_SIZE", 24, "setup_compat_footer_button_text_size", resourceType4);
        CONFIG_FOOTER_BUTTON_TEXT_SIZE = partnerConfig25;
        PartnerConfig partnerConfig26 = new PartnerConfig("CONFIG_FOOTER_BUTTON_TEXT_STYLE", 25, "setup_compat_footer_button_text_style", resourceType6);
        CONFIG_FOOTER_BUTTON_TEXT_STYLE = partnerConfig26;
        PartnerConfig partnerConfig27 = new PartnerConfig("CONFIG_FOOTER_BUTTON_MIN_HEIGHT", 26, "setup_compat_footer_button_min_height", resourceType4);
        CONFIG_FOOTER_BUTTON_MIN_HEIGHT = partnerConfig27;
        PartnerConfig partnerConfig28 = new PartnerConfig("CONFIG_FOOTER_BUTTON_ALIGNED_END", 27, "setup_compat_footer_button_aligned_end", resourceType2);
        CONFIG_FOOTER_BUTTON_ALIGNED_END = partnerConfig28;
        PartnerConfig partnerConfig29 = new PartnerConfig("CONFIG_FOOTER_BUTTON_DISABLED_ALPHA", 28, "setup_compat_footer_button_disabled_alpha", resourceType7);
        CONFIG_FOOTER_BUTTON_DISABLED_ALPHA = partnerConfig29;
        PartnerConfig partnerConfig30 = new PartnerConfig("CONFIG_FOOTER_BUTTON_DISABLED_BG_COLOR", 29, "setup_compat_footer_button_disabled_bg_color", resourceType3);
        CONFIG_FOOTER_BUTTON_DISABLED_BG_COLOR = partnerConfig30;
        PartnerConfig partnerConfig31 = new PartnerConfig("CONFIG_FOOTER_PRIMARY_BUTTON_DISABLED_TEXT_COLOR", 30, "setup_compat_primary_button_disabled_text_color", resourceType3);
        CONFIG_FOOTER_PRIMARY_BUTTON_DISABLED_TEXT_COLOR = partnerConfig31;
        PartnerConfig partnerConfig32 = new PartnerConfig("CONFIG_FOOTER_SECONDARY_BUTTON_DISABLED_TEXT_COLOR", 31, "setup_compat_secondary_button_disabled_text_color", resourceType3);
        CONFIG_FOOTER_SECONDARY_BUTTON_DISABLED_TEXT_COLOR = partnerConfig32;
        PartnerConfig partnerConfig33 = new PartnerConfig("CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR", 32, "setup_compat_footer_primary_button_bg_color", resourceType3);
        CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR = partnerConfig33;
        PartnerConfig partnerConfig34 = new PartnerConfig("CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR", 33, "setup_compat_footer_primary_button_text_color", resourceType3);
        CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR = partnerConfig34;
        PartnerConfig partnerConfig35 = new PartnerConfig("CONFIG_FOOTER_PRIMARY_BUTTON_MARGIN_START", 34, "setup_compat_footer_primary_button_margin_start", resourceType4);
        CONFIG_FOOTER_PRIMARY_BUTTON_MARGIN_START = partnerConfig35;
        PartnerConfig partnerConfig36 = new PartnerConfig("CONFIG_FOOTER_SECONDARY_BUTTON_BG_COLOR", 35, "setup_compat_footer_secondary_button_bg_color", resourceType3);
        CONFIG_FOOTER_SECONDARY_BUTTON_BG_COLOR = partnerConfig36;
        PartnerConfig partnerConfig37 = new PartnerConfig("CONFIG_FOOTER_SECONDARY_BUTTON_TEXT_COLOR", 36, "setup_compat_footer_secondary_button_text_color", resourceType3);
        CONFIG_FOOTER_SECONDARY_BUTTON_TEXT_COLOR = partnerConfig37;
        PartnerConfig partnerConfig38 = new PartnerConfig("CONFIG_FOOTER_SECONDARY_BUTTON_MARGIN_START", 37, "setup_compat_footer_secondary_button_margin_start", resourceType4);
        CONFIG_FOOTER_SECONDARY_BUTTON_MARGIN_START = partnerConfig38;
        PartnerConfig partnerConfig39 = new PartnerConfig("CONFIG_FOOTER_BUTTON_MIDDLE_SPACE", 38, "setup_compat_footer_button_middle_space", resourceType4);
        CONFIG_FOOTER_BUTTON_MIDDLE_SPACE = partnerConfig39;
        PartnerConfig partnerConfig40 = new PartnerConfig("CONFIG_FOOTER_BUTTON_STACK_MIDDLE_SPACE", 39, "setup_compat_footer_button_stack_middle_space", resourceType4);
        CONFIG_FOOTER_BUTTON_STACK_MIDDLE_SPACE = partnerConfig40;
        PartnerConfig partnerConfig41 = new PartnerConfig("CONFIG_LAYOUT_BACKGROUND_COLOR", 40, "setup_design_layout_bg_color", resourceType3);
        CONFIG_LAYOUT_BACKGROUND_COLOR = partnerConfig41;
        PartnerConfig partnerConfig42 = new PartnerConfig("CONFIG_LAYOUT_MARGIN_START", 41, "setup_design_layout_margin_start", resourceType4);
        CONFIG_LAYOUT_MARGIN_START = partnerConfig42;
        PartnerConfig partnerConfig43 = new PartnerConfig("CONFIG_LAYOUT_MARGIN_END", 42, "setup_design_layout_margin_end", resourceType4);
        CONFIG_LAYOUT_MARGIN_END = partnerConfig43;
        PartnerConfig partnerConfig44 = new PartnerConfig("CONFIG_LAND_MIDDLE_HORIZONTAL_SPACING", 43, "setup_design_land_middle_horizontal_spacing", resourceType4);
        CONFIG_LAND_MIDDLE_HORIZONTAL_SPACING = partnerConfig44;
        PartnerConfig partnerConfig45 = new PartnerConfig("CONFIG_HEADER_TEXT_COLOR", 44, "setup_design_header_text_color", resourceType3);
        CONFIG_HEADER_TEXT_COLOR = partnerConfig45;
        PartnerConfig partnerConfig46 = new PartnerConfig("CONFIG_HEADER_TEXT_SIZE", 45, "setup_design_header_text_size", resourceType4);
        CONFIG_HEADER_TEXT_SIZE = partnerConfig46;
        PartnerConfig partnerConfig47 = new PartnerConfig("CONFIG_HEADER_FONT_FAMILY", 46, "setup_design_header_font_family", resourceType5);
        CONFIG_HEADER_FONT_FAMILY = partnerConfig47;
        PartnerConfig partnerConfig48 = new PartnerConfig("CONFIG_HEADER_FONT_WEIGHT", 47, "setup_design_header_font_weight", resourceType6);
        CONFIG_HEADER_FONT_WEIGHT = partnerConfig48;
        PartnerConfig partnerConfig49 = new PartnerConfig("CONFIG_HEADER_FONT_VARIATION_SETTINGS", 48, "setup_design_header_font_variation_settings", resourceType5);
        CONFIG_HEADER_FONT_VARIATION_SETTINGS = partnerConfig49;
        PartnerConfig partnerConfig50 = new PartnerConfig("CONFIG_HEADER_TEXT_MARGIN_TOP", 49, "setup_design_header_text_margin_top", resourceType4);
        CONFIG_HEADER_TEXT_MARGIN_TOP = partnerConfig50;
        PartnerConfig partnerConfig51 = new PartnerConfig("CONFIG_HEADER_TEXT_MARGIN_BOTTOM", 50, "setup_design_header_text_margin_bottom", resourceType4);
        CONFIG_HEADER_TEXT_MARGIN_BOTTOM = partnerConfig51;
        PartnerConfig partnerConfig52 = new PartnerConfig("CONFIG_LAYOUT_GRAVITY", 51, "setup_design_layout_gravity", resourceType5);
        CONFIG_LAYOUT_GRAVITY = partnerConfig52;
        PartnerConfig partnerConfig53 = new PartnerConfig("CONFIG_ICON_MARGIN_TOP", 52, "setup_design_icon_margin_top", resourceType4);
        CONFIG_ICON_MARGIN_TOP = partnerConfig53;
        PartnerConfig partnerConfig54 = new PartnerConfig("CONFIG_ICON_SIZE", 53, "setup_design_icon_size", resourceType4);
        CONFIG_ICON_SIZE = partnerConfig54;
        PartnerConfig partnerConfig55 = new PartnerConfig("CONFIG_ICON_COLOR", 54, "setup_design_icon_color", resourceType3);
        CONFIG_ICON_COLOR = partnerConfig55;
        PartnerConfig partnerConfig56 = new PartnerConfig("CONFIG_ILLUSTRATION_MAX_WIDTH", 55, "setup_design_illustration_max_width", resourceType4);
        CONFIG_ILLUSTRATION_MAX_WIDTH = partnerConfig56;
        PartnerConfig partnerConfig57 = new PartnerConfig("CONFIG_ILLUSTRATION_MAX_HEIGHT", 56, "setup_design_illustration_max_height", resourceType4);
        CONFIG_ILLUSTRATION_MAX_HEIGHT = partnerConfig57;
        PartnerConfig partnerConfig58 = new PartnerConfig("CONFIG_HEADER_AREA_BACKGROUND_COLOR", 57, "setup_design_header_area_background_color", resourceType3);
        CONFIG_HEADER_AREA_BACKGROUND_COLOR = partnerConfig58;
        PartnerConfig partnerConfig59 = new PartnerConfig("CONFIG_HEADER_CONTAINER_MARGIN_BOTTOM", 58, "setup_design_header_container_margin_bottom", resourceType4);
        CONFIG_HEADER_CONTAINER_MARGIN_BOTTOM = partnerConfig59;
        PartnerConfig partnerConfig60 = new PartnerConfig("CONFIG_HEADER_PROGRESS_BAR_COMMON_STYLE", 59, "setup_design_progress_bar_common_style", resourceType2);
        CONFIG_HEADER_PROGRESS_BAR_COMMON_STYLE = partnerConfig60;
        PartnerConfig partnerConfig61 = new PartnerConfig("CONFIG_HEADER_AUTO_SIZE_ENABLED", 60, "setup_design_header_auto_size_enabled", resourceType2);
        CONFIG_HEADER_AUTO_SIZE_ENABLED = partnerConfig61;
        PartnerConfig partnerConfig62 = new PartnerConfig("CONFIG_HEADER_AUTO_SIZE_MAX_TEXT_SIZE", 61, "setup_design_header_auto_size_max_text_size", resourceType4);
        CONFIG_HEADER_AUTO_SIZE_MAX_TEXT_SIZE = partnerConfig62;
        PartnerConfig partnerConfig63 = new PartnerConfig("CONFIG_HEADER_AUTO_SIZE_MIN_TEXT_SIZE", 62, "setup_design_header_auto_size_min_text_size", resourceType4);
        CONFIG_HEADER_AUTO_SIZE_MIN_TEXT_SIZE = partnerConfig63;
        PartnerConfig partnerConfig64 = new PartnerConfig("CONFIG_HEADER_AUTO_SIZE_MAX_LINE_OF_MAX_SIZE", 63, "setup_design_header_auto_size_max_line_of_max_size", resourceType6);
        CONFIG_HEADER_AUTO_SIZE_MAX_LINE_OF_MAX_SIZE = partnerConfig64;
        PartnerConfig partnerConfig65 = new PartnerConfig("CONFIG_HEADER_AUTO_SIZE_LINE_SPACING_EXTRA", 64, "setup_design_header_auto_size_line_spacing_extra", resourceType4);
        CONFIG_HEADER_AUTO_SIZE_LINE_SPACING_EXTRA = partnerConfig65;
        PartnerConfig partnerConfig66 = new PartnerConfig("CONFIG_DESCRIPTION_TEXT_SIZE", 65, "setup_design_description_text_size", resourceType4);
        CONFIG_DESCRIPTION_TEXT_SIZE = partnerConfig66;
        PartnerConfig partnerConfig67 = new PartnerConfig("CONFIG_DESCRIPTION_TEXT_COLOR", 66, "setup_design_description_text_color", resourceType3);
        CONFIG_DESCRIPTION_TEXT_COLOR = partnerConfig67;
        PartnerConfig partnerConfig68 = new PartnerConfig("CONFIG_DESCRIPTION_LINK_TEXT_COLOR", 67, "setup_design_description_link_text_color", resourceType3);
        CONFIG_DESCRIPTION_LINK_TEXT_COLOR = partnerConfig68;
        PartnerConfig partnerConfig69 = new PartnerConfig("CONFIG_DESCRIPTION_FONT_FAMILY", 68, "setup_design_description_font_family", resourceType5);
        CONFIG_DESCRIPTION_FONT_FAMILY = partnerConfig69;
        PartnerConfig partnerConfig70 = new PartnerConfig("CONFIG_DESCRIPTION_FONT_WEIGHT", 69, "setup_design_description_font_weight", resourceType6);
        CONFIG_DESCRIPTION_FONT_WEIGHT = partnerConfig70;
        PartnerConfig partnerConfig71 = new PartnerConfig("CONFIG_DESCRIPTION_LINK_FONT_FAMILY", 70, "setup_design_description_link_font_family", resourceType5);
        CONFIG_DESCRIPTION_LINK_FONT_FAMILY = partnerConfig71;
        PartnerConfig partnerConfig72 = new PartnerConfig("CONFIG_DESCRIPTION_TEXT_MARGIN_TOP", 71, "setup_design_description_text_margin_top", resourceType4);
        CONFIG_DESCRIPTION_TEXT_MARGIN_TOP = partnerConfig72;
        PartnerConfig partnerConfig73 = new PartnerConfig("CONFIG_DESCRIPTION_TEXT_MARGIN_BOTTOM", 72, "setup_design_description_text_margin_bottom", resourceType4);
        CONFIG_DESCRIPTION_TEXT_MARGIN_BOTTOM = partnerConfig73;
        PartnerConfig partnerConfig74 = new PartnerConfig("CONFIG_ACCOUNT_NAME_TEXT_SIZE", 73, "setup_design_account_name_text_size", resourceType4);
        CONFIG_ACCOUNT_NAME_TEXT_SIZE = partnerConfig74;
        PartnerConfig partnerConfig75 = new PartnerConfig("CONFIG_ACCOUNT_NAME_FONT_FAMILY", 74, "setup_design_account_name_font_family", resourceType5);
        CONFIG_ACCOUNT_NAME_FONT_FAMILY = partnerConfig75;
        PartnerConfig partnerConfig76 = new PartnerConfig("CONFIG_ACCOUNT_AVATAR_MARGIN_END", 75, "setup_design_account_avatar_margin_end", resourceType4);
        CONFIG_ACCOUNT_AVATAR_MARGIN_END = partnerConfig76;
        PartnerConfig partnerConfig77 = new PartnerConfig("CONFIG_ACCOUNT_AVATAR_SIZE", 76, "setup_design_account_avatar_size", resourceType4);
        CONFIG_ACCOUNT_AVATAR_SIZE = partnerConfig77;
        PartnerConfig partnerConfig78 = new PartnerConfig("CONFIG_ACCOUNT_CONTAINER_MARGIN_TOP", 77, "setup_design_account_container_margin_top", resourceType4);
        CONFIG_ACCOUNT_CONTAINER_MARGIN_TOP = partnerConfig78;
        PartnerConfig partnerConfig79 = new PartnerConfig("CONFIG_ACCOUNT_CONTAINER_MARGIN_BOTTOM", 78, "setup_design_account_container_margin_bottom", resourceType4);
        CONFIG_ACCOUNT_CONTAINER_MARGIN_BOTTOM = partnerConfig79;
        PartnerConfig partnerConfig80 = new PartnerConfig("CONFIG_CONTENT_TEXT_SIZE", 79, "setup_design_content_text_size", resourceType4);
        PartnerConfig partnerConfig81 = new PartnerConfig("CONFIG_CONTENT_TEXT_COLOR", 80, "setup_design_content_text_color", resourceType3);
        PartnerConfig partnerConfig82 = new PartnerConfig("CONFIG_CONTENT_LINK_TEXT_COLOR", 81, "setup_design_content_link_text_color", resourceType3);
        PartnerConfig partnerConfig83 = new PartnerConfig("CONFIG_CONTENT_FONT_FAMILY", 82, "setup_design_content_font_family", resourceType5);
        PartnerConfig partnerConfig84 = new PartnerConfig("CONFIG_CONTENT_LAYOUT_GRAVITY", 83, "setup_design_content_layout_gravity", resourceType5);
        PartnerConfig partnerConfig85 = new PartnerConfig("CONFIG_CONTENT_PADDING_TOP", 84, "setup_design_content_padding_top", resourceType4);
        CONFIG_CONTENT_PADDING_TOP = partnerConfig85;
        PartnerConfig partnerConfig86 = new PartnerConfig("CONFIG_CONTENT_INFO_TEXT_SIZE", 85, "setup_design_content_info_text_size", resourceType4);
        PartnerConfig partnerConfig87 = new PartnerConfig("CONFIG_CONTENT_INFO_FONT_FAMILY", 86, "setup_design_content_info_font_family", resourceType5);
        PartnerConfig partnerConfig88 = new PartnerConfig("CONFIG_CONTENT_INFO_LINE_SPACING_EXTRA", 87, "setup_design_content_info_line_spacing_extra", resourceType4);
        PartnerConfig partnerConfig89 = new PartnerConfig("CONFIG_CONTENT_INFO_ICON_SIZE", 88, "setup_design_content_info_icon_size", resourceType4);
        PartnerConfig partnerConfig90 = new PartnerConfig("CONFIG_CONTENT_INFO_ICON_MARGIN_END", 89, "setup_design_content_info_icon_margin_end", resourceType4);
        PartnerConfig partnerConfig91 = new PartnerConfig("CONFIG_CONTENT_INFO_PADDING_TOP", 90, "setup_design_content_info_padding_top", resourceType4);
        PartnerConfig partnerConfig92 = new PartnerConfig("CONFIG_CONTENT_INFO_PADDING_BOTTOM", 91, "setup_design_content_info_padding_bottom", resourceType4);
        PartnerConfig partnerConfig93 = new PartnerConfig("CONFIG_ITEMS_TITLE_TEXT_SIZE", 92, "setup_design_items_title_text_size", resourceType4);
        CONFIG_ITEMS_TITLE_TEXT_SIZE = partnerConfig93;
        PartnerConfig partnerConfig94 = new PartnerConfig("CONFIG_ITEMS_SUMMARY_TEXT_SIZE", 93, "setup_design_items_summary_text_size", resourceType4);
        CONFIG_ITEMS_SUMMARY_TEXT_SIZE = partnerConfig94;
        PartnerConfig partnerConfig95 = new PartnerConfig("CONFIG_ITEMS_SUMMARY_MARGIN_TOP", 94, "setup_design_items_summary_margin_top", resourceType4);
        CONFIG_ITEMS_SUMMARY_MARGIN_TOP = partnerConfig95;
        PartnerConfig partnerConfig96 = new PartnerConfig("CONFIG_ITEMS_TITLE_FONT_FAMILY", 95, "setup_design_items_title_font_family", resourceType5);
        CONFIG_ITEMS_TITLE_FONT_FAMILY = partnerConfig96;
        PartnerConfig partnerConfig97 = new PartnerConfig("CONFIG_ITEMS_SUMMARY_FONT_FAMILY", 96, "setup_design_items_summary_font_family", resourceType5);
        CONFIG_ITEMS_SUMMARY_FONT_FAMILY = partnerConfig97;
        PartnerConfig partnerConfig98 = new PartnerConfig("CONFIG_ITEMS_TITLE_FONT_VARIATION_SETTINGS", 97, "setup_design_items_title_font_variation_settings", resourceType5);
        CONFIG_ITEMS_TITLE_FONT_VARIATION_SETTINGS = partnerConfig98;
        PartnerConfig partnerConfig99 = new PartnerConfig("CONFIG_ITEMS_PADDING_TOP", 98, "setup_design_items_padding_top", resourceType4);
        CONFIG_ITEMS_PADDING_TOP = partnerConfig99;
        PartnerConfig partnerConfig100 = new PartnerConfig("CONFIG_ITEMS_PADDING_BOTTOM", 99, "setup_design_items_padding_bottom", resourceType4);
        CONFIG_ITEMS_PADDING_BOTTOM = partnerConfig100;
        PartnerConfig partnerConfig101 = new PartnerConfig("CONFIG_ITEMS_GROUP_CORNER_RADIUS", 100, "setup_design_items_group_corner_radius", resourceType4);
        CONFIG_ITEMS_GROUP_CORNER_RADIUS = partnerConfig101;
        PartnerConfig partnerConfig102 = new PartnerConfig("CONFIG_ITEMS_MIN_HEIGHT", 101, "setup_design_items_min_height", resourceType4);
        CONFIG_ITEMS_MIN_HEIGHT = partnerConfig102;
        PartnerConfig partnerConfig103 = new PartnerConfig("CONFIG_ITEMS_DIVIDER_SHOWN", 102, "setup_design_items_divider_shown", resourceType2);
        CONFIG_ITEMS_DIVIDER_SHOWN = partnerConfig103;
        PartnerConfig partnerConfig104 = new PartnerConfig("CONFIG_CARD_VIEW_INTRINSIC_WIDTH", 103, "setup_design_card_view_intrinsic_width", resourceType4);
        CONFIG_CARD_VIEW_INTRINSIC_WIDTH = partnerConfig104;
        PartnerConfig partnerConfig105 = new PartnerConfig("CONFIG_CARD_VIEW_INTRINSIC_HEIGHT", 104, "setup_design_card_view_intrinsic_height", resourceType4);
        CONFIG_CARD_VIEW_INTRINSIC_HEIGHT = partnerConfig105;
        ResourceType resourceType8 = ResourceType.ILLUSTRATION;
        PartnerConfig partnerConfig106 = new PartnerConfig("CONFIG_PROGRESS_ILLUSTRATION_DEFAULT", 105, "progress_illustration_custom_default", resourceType8);
        CONFIG_PROGRESS_ILLUSTRATION_DEFAULT = partnerConfig106;
        PartnerConfig partnerConfig107 = new PartnerConfig("CONFIG_PROGRESS_ILLUSTRATION_ACCOUNT", 106, "progress_illustration_custom_account", resourceType8);
        CONFIG_PROGRESS_ILLUSTRATION_ACCOUNT = partnerConfig107;
        PartnerConfig partnerConfig108 = new PartnerConfig("CONFIG_PROGRESS_ILLUSTRATION_CONNECTION", 107, "progress_illustration_custom_connection", resourceType8);
        CONFIG_PROGRESS_ILLUSTRATION_CONNECTION = partnerConfig108;
        PartnerConfig partnerConfig109 = new PartnerConfig("CONFIG_PROGRESS_ILLUSTRATION_UPDATE", 108, "progress_illustration_custom_update", resourceType8);
        CONFIG_PROGRESS_ILLUSTRATION_UPDATE = partnerConfig109;
        PartnerConfig partnerConfig110 = new PartnerConfig("CONFIG_PROGRESS_ILLUSTRATION_FINAL_HOLD", AFConstants.ACTION_DEVICE_STATE_CHANGED, "final_hold_custom_illustration", resourceType8);
        CONFIG_PROGRESS_ILLUSTRATION_FINAL_HOLD = partnerConfig110;
        PartnerConfig partnerConfig111 = new PartnerConfig("CONFIG_PROGRESS_ILLUSTRATION_DISPLAY_MINIMUM_MS", OneHandedConstant.ARROW_BITMAP_WIDTH, "progress_illustration_display_minimum_ms", resourceType6);
        PartnerConfig partnerConfig112 = new PartnerConfig("CONFIG_LOADING_LOTTIE_DEFAULT", AFConstants.ACTION_DEVICE_ERROR, "loading_animation_custom_default", resourceType8);
        CONFIG_LOADING_LOTTIE_DEFAULT = partnerConfig112;
        PartnerConfig partnerConfig113 = new PartnerConfig("CONFIG_LOADING_LOTTIE_ACCOUNT", AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, "loading_animation_custom_account", resourceType8);
        CONFIG_LOADING_LOTTIE_ACCOUNT = partnerConfig113;
        PartnerConfig partnerConfig114 = new PartnerConfig("CONFIG_LOADING_LOTTIE_CONNECTION", AFConstants.ACTION_DEVICE_CONNECTION_FAILED, "loading_animation_custom_connection", resourceType8);
        CONFIG_LOADING_LOTTIE_CONNECTION = partnerConfig114;
        PartnerConfig partnerConfig115 = new PartnerConfig("CONFIG_LOADING_LOTTIE_UPDATE", AFConstants.ACTION_DEVICE_ATTACHED, "loading_animation_custom_update", resourceType8);
        CONFIG_LOADING_LOTTIE_UPDATE = partnerConfig115;
        PartnerConfig partnerConfig116 = new PartnerConfig("CONFIG_LOADING_LOTTIE_FINAL_HOLD", AFConstants.ACTION_DEVICE_DETACHED, "loading_animation_custom_final_hold", resourceType8);
        CONFIG_LOADING_LOTTIE_FINAL_HOLD = partnerConfig116;
        PartnerConfig partnerConfig117 = new PartnerConfig("CONFIG_TRANSITION_TYPE", 116, "setup_design_transition_type", resourceType6);
        ResourceType resourceType9 = ResourceType.STRING_ARRAY;
        PartnerConfig partnerConfig118 = new PartnerConfig("CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_DEFAULT", 117, "loading_light_theme_customization_default", resourceType9);
        CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_DEFAULT = partnerConfig118;
        PartnerConfig partnerConfig119 = new PartnerConfig("CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_ACCOUNT", 118, "loading_light_theme_customization_account", resourceType9);
        CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_ACCOUNT = partnerConfig119;
        PartnerConfig partnerConfig120 = new PartnerConfig("CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_CONNECTION", AFConstants.ACTION_DEVICE_ACCEPTED, "loading_light_theme_customization_connection", resourceType9);
        CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_CONNECTION = partnerConfig120;
        PartnerConfig partnerConfig121 = new PartnerConfig("CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_UPDATE", 120, "loading_light_theme_customization_update", resourceType9);
        CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_UPDATE = partnerConfig121;
        PartnerConfig partnerConfig122 = new PartnerConfig("CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_FINAL_HOLD", AFConstants.ACTION_DEVICE_RECONNECT, "loading_light_theme_customization_final_hold", resourceType9);
        CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_FINAL_HOLD = partnerConfig122;
        PartnerConfig partnerConfig123 = new PartnerConfig("CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_DEFAULT", AFConstants.ACTION_DEVICE_INTERNAL_CONNECT, "loading_dark_theme_customization_default", resourceType9);
        CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_DEFAULT = partnerConfig123;
        PartnerConfig partnerConfig124 = new PartnerConfig("CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_ACCOUNT", AFConstants.ACTION_DEVICE_HANDLE_RECONNECT_INTENT, "loading_dark_theme_customization_account", resourceType9);
        CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_ACCOUNT = partnerConfig124;
        PartnerConfig partnerConfig125 = new PartnerConfig("CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_CONNECTION", 124, "loading_dark_theme_customization_connection", resourceType9);
        CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_CONNECTION = partnerConfig125;
        PartnerConfig partnerConfig126 = new PartnerConfig("CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_UPDATE", 125, "loading_dark_theme_customization_update", resourceType9);
        CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_UPDATE = partnerConfig126;
        PartnerConfig partnerConfig127 = new PartnerConfig("CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_FINAL_HOLD", 126, "loading_dark_theme_customization_final_hold", resourceType9);
        CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_FINAL_HOLD = partnerConfig127;
        PartnerConfig partnerConfig128 = new PartnerConfig("CONFIG_LOADING_LAYOUT_PADDING_TOP", 127, "loading_layout_content_padding_top", resourceType4);
        CONFIG_LOADING_LAYOUT_PADDING_TOP = partnerConfig128;
        PartnerConfig partnerConfig129 = new PartnerConfig("CONFIG_LOADING_LAYOUT_PADDING_START", 128, "loading_layout_content_padding_start", resourceType4);
        CONFIG_LOADING_LAYOUT_PADDING_START = partnerConfig129;
        PartnerConfig partnerConfig130 = new PartnerConfig("CONFIG_LOADING_LAYOUT_PADDING_END", 129, "loading_layout_content_padding_end", resourceType4);
        CONFIG_LOADING_LAYOUT_PADDING_END = partnerConfig130;
        PartnerConfig partnerConfig131 = new PartnerConfig("CONFIG_LOADING_LAYOUT_PADDING_BOTTOM", AFConstants.DEVICE_BOND_STATE_NONE, "loading_layout_content_padding_bottom", resourceType4);
        CONFIG_LOADING_LAYOUT_PADDING_BOTTOM = partnerConfig131;
        PartnerConfig partnerConfig132 = new PartnerConfig("CONFIG_LOADING_LAYOUT_HEADER_HEIGHT", 131, "loading_layout_header_height", resourceType4);
        CONFIG_LOADING_LAYOUT_HEADER_HEIGHT = partnerConfig132;
        PartnerConfig partnerConfig133 = new PartnerConfig("CONFIG_LOADING_LAYOUT_FULL_SCREEN_ILLUSTRATION_ENABLED", 132, "loading_layout_full_screen_illustration_enabled", resourceType2);
        CONFIG_LOADING_LAYOUT_FULL_SCREEN_ILLUSTRATION_ENABLED = partnerConfig133;
        PartnerConfig partnerConfig134 = new PartnerConfig("CONFIG_LOADING_LAYOUT_WAIT_FOR_ANIMATION_FINISHED", 133, "loading_layout_wait_for_animation_finished", resourceType2);
        CONFIG_LOADING_LAYOUT_WAIT_FOR_ANIMATION_FINISHED = partnerConfig134;
        PartnerConfig partnerConfig135 = new PartnerConfig("CONFIG_PROGRESS_BAR_MARGIN_TOP", 134, "setup_design_progress_bar_margin_top", resourceType4);
        CONFIG_PROGRESS_BAR_MARGIN_TOP = partnerConfig135;
        PartnerConfig partnerConfig136 = new PartnerConfig("CONFIG_PROGRESS_BAR_MARGIN_BOTTOM", 135, "setup_design_progress_bar_margin_bottom", resourceType4);
        CONFIG_PROGRESS_BAR_MARGIN_BOTTOM = partnerConfig136;
        PartnerConfig partnerConfig137 = new PartnerConfig("CONFIG_TWO_PANE_ADAPT_WINDOW_WIDTH", 136, "setup_compat_two_pane_adapt_window_width", resourceType6);
        PartnerConfig partnerConfig138 = new PartnerConfig("CONFIG_CARD_VIEW_SELECTED_RADIUS", 137, "setup_design_card_view_selected_radius", resourceType4);
        PartnerConfig partnerConfig139 = new PartnerConfig("CONFIG_ASSISTIVE_OPTIONS_PACKAGE_NAME", 138, "assistive_options_package_name", resourceType5);
        CONFIG_ASSISTIVE_OPTIONS_PACKAGE_NAME = partnerConfig139;
        PartnerConfig partnerConfig140 = new PartnerConfig("CONFIG_ASSISTIVE_OPTIONS_ACTIVITY_NAME", 139, "assistive_options_activity_name", resourceType5);
        CONFIG_ASSISTIVE_OPTIONS_ACTIVITY_NAME = partnerConfig140;
        PartnerConfig partnerConfig141 = new PartnerConfig("CONFIG_ITEMS_BACKGROUND_COLOR", ThemeUtilsKt.OPACITY_55, "setup_design_items_background_color", resourceType3);
        CONFIG_ITEMS_BACKGROUND_COLOR = partnerConfig141;
        PartnerConfig partnerConfig142 = new PartnerConfig("CONFIG_FOOTER_BAR_HIDE_WHEN_IME_SHOWN", 141, "setup_compat_footer_bar_hide_when_ime_shown", resourceType2);
        CONFIG_FOOTER_BAR_HIDE_WHEN_IME_SHOWN = partnerConfig142;
        $VALUES = new PartnerConfig[]{partnerConfig, partnerConfig2, partnerConfig3, partnerConfig4, partnerConfig5, partnerConfig6, partnerConfig7, partnerConfig8, partnerConfig9, partnerConfig10, partnerConfig11, partnerConfig12, partnerConfig13, partnerConfig14, partnerConfig15, partnerConfig16, partnerConfig17, partnerConfig18, partnerConfig19, partnerConfig20, partnerConfig21, partnerConfig22, partnerConfig23, partnerConfig24, partnerConfig25, partnerConfig26, partnerConfig27, partnerConfig28, partnerConfig29, partnerConfig30, partnerConfig31, partnerConfig32, partnerConfig33, partnerConfig34, partnerConfig35, partnerConfig36, partnerConfig37, partnerConfig38, partnerConfig39, partnerConfig40, partnerConfig41, partnerConfig42, partnerConfig43, partnerConfig44, partnerConfig45, partnerConfig46, partnerConfig47, partnerConfig48, partnerConfig49, partnerConfig50, partnerConfig51, partnerConfig52, partnerConfig53, partnerConfig54, partnerConfig55, partnerConfig56, partnerConfig57, partnerConfig58, partnerConfig59, partnerConfig60, partnerConfig61, partnerConfig62, partnerConfig63, partnerConfig64, partnerConfig65, partnerConfig66, partnerConfig67, partnerConfig68, partnerConfig69, partnerConfig70, partnerConfig71, partnerConfig72, partnerConfig73, partnerConfig74, partnerConfig75, partnerConfig76, partnerConfig77, partnerConfig78, partnerConfig79, partnerConfig80, partnerConfig81, partnerConfig82, partnerConfig83, partnerConfig84, partnerConfig85, partnerConfig86, partnerConfig87, partnerConfig88, partnerConfig89, partnerConfig90, partnerConfig91, partnerConfig92, partnerConfig93, partnerConfig94, partnerConfig95, partnerConfig96, partnerConfig97, partnerConfig98, partnerConfig99, partnerConfig100, partnerConfig101, partnerConfig102, partnerConfig103, partnerConfig104, partnerConfig105, partnerConfig106, partnerConfig107, partnerConfig108, partnerConfig109, partnerConfig110, partnerConfig111, partnerConfig112, partnerConfig113, partnerConfig114, partnerConfig115, partnerConfig116, partnerConfig117, partnerConfig118, partnerConfig119, partnerConfig120, partnerConfig121, partnerConfig122, partnerConfig123, partnerConfig124, partnerConfig125, partnerConfig126, partnerConfig127, partnerConfig128, partnerConfig129, partnerConfig130, partnerConfig131, partnerConfig132, partnerConfig133, partnerConfig134, partnerConfig135, partnerConfig136, partnerConfig137, partnerConfig138, partnerConfig139, partnerConfig140, partnerConfig141, partnerConfig142};
    }

    public PartnerConfig(String str, int i, String str2, ResourceType resourceType) {
        this.resourceName = str2;
        this.resourceType = resourceType;
    }

    public static PartnerConfig valueOf(String str) {
        return (PartnerConfig) Enum.valueOf(PartnerConfig.class, str);
    }

    public static PartnerConfig[] values() {
        return (PartnerConfig[]) $VALUES.clone();
    }

    public String getResourceName() {
        return this.resourceName;
    }

    public ResourceType getResourceType() {
        return this.resourceType;
    }
}
