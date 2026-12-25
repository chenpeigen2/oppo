package com.android.systemui.flags;

import com.android.internal.annotations.Keep;
import com.android.systemui.R;
import com.android.systemui.shared.customization.data.content.CustomizationProviderContract;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Flags {
    public static final ReleasedFlag ALWAYS_SHOW_HOME_CONTROLS_ON_DREAMS;
    public static final UnreleasedFlag BIGPICTURE_NOTIFICATION_LAZY_LOADING;
    public static final UnreleasedFlag BIOMETRICS_ANIMATION_REVAMP;
    public static final ReleasedFlag BLUETOOTH_QS_TILE_DIALOG;
    private static final ResourceBooleanFlag CHARGING_RIPPLE;
    public static final ReleasedFlag CLIPBOARD_REMOTE_BEHAVIOR;
    public static final UnreleasedFlag COLOR_FIDELITY;
    public static final UnreleasedFlag COMBINED_QS_HEADERS;
    public static final ResourceBooleanFlag COMMUNAL_SERVICE_ENABLED;
    public static final UnreleasedFlag DECOUPLE_REMOTE_INPUT_DELEGATE_AND_CALLBACK_UPDATE;
    public static final UnreleasedFlag DREAM_MEDIA_COMPLICATION;
    public static final UnreleasedFlag DREAM_MEDIA_TAP_TO_OPEN;
    public static final ReleasedFlag ENABLE_CLOCK_KEYGUARD_PRESENTATION;
    public static final ReleasedFlag ENABLE_NEW_PRIVACY_DIALOG;
    public static final UnreleasedFlag ENABLE_NEW_QS_EDIT_MODE;
    public static final ReleasedFlag ENABLE_STYLUS_CHARGING_UI;
    public static final ReleasedFlag ENABLE_STYLUS_EDUCATION;
    public static final ReleasedFlag ENABLE_USI_BATTERY_NOTIFICATIONS;
    public static final ReleasedFlag ENABLE_WALLET_CONTEXTUAL_LOYALTY_CARDS;
    private static final UnreleasedFlag EXPERIMENTAL_FLAG;
    private static final ReleasedFlag FILTER_PROVISIONING_NETWORK_SUBSCRIPTIONS;
    public static final ResourceBooleanFlag FULL_SCREEN_USER_SWITCHER;
    public static final ReleasedFlag HIDE_SMARTSPACE_ON_DREAM_OVERLAY;
    public static final ReleasedFlag INCOMPATIBLE_CHARGING_BATTERY_ICON;
    public static final Flags INSTANCE = new Flags();
    public static final ReleasedFlag KEYBOARD_BACKLIGHT_INDICATOR;
    public static final UnreleasedFlag LOCKSCREEN_ENABLE_LANDSCAPE;
    public static final ResourceBooleanFlag MONET;
    public static final ReleasedFlag MONOCHROMATIC_THEME;
    private static final ReleasedFlag NEW_SHADE_CARRIER_GROUP_MOBILE_ICONS;
    private static final ReleasedFlag NEW_UNLOCK_SWIPE_ANIMATION;
    public static final ReleasedFlag NOTE_TASKS;
    public static final ResourceBooleanFlag NOTIFICATION_DRAG_TO_CONTENTS;
    public static final UnreleasedFlag NULL_FLAG;
    private static final ResourceBooleanFlag PEOPLE_TILE;
    public static final ReleasedFlag POWER_MENU_LITE;
    public static final ReleasedFlag QS_SECONDARY_DATA_SUB_INFO;
    public static final ResourceBooleanFlag QS_USER_DETAIL_SHORTCUT;
    private static final UnreleasedFlag QUICK_TAP_FLOW_FRAMEWORK;
    private static final ReleasedFlag QUICK_TAP_IN_PCC;
    private static final UnreleasedFlag REGION_SAMPLING;
    private static final ReleasedFlag ROAMING_INDICATOR_VIA_DISPLAY_INFO;
    public static final ReleasedFlag SCREENSHOT_APP_CLIPS;
    private static final UnreleasedFlag SCREEN_CONTENTS_TRANSLATION;
    public static final ReleasedFlag SHARE_WIFI_QS_BUTTON;
    public static final ReleasedFlag SHORTCUT_LIST_SEARCH_LAYOUT;
    public static final ReleasedFlag SHOW_WEATHER_COMPLICATION_ON_DREAM_OVERLAY;
    private static final ReleasedFlag SIMULATE_DOCK_THROUGH_CHARGING;
    private static final ReleasedFlag SMARTSPACE_SHARED_ELEMENT_TRANSITION_ENABLED;
    public static final UnreleasedFlag SPLIT_SHADE_SUBPIXEL_OPTIMIZATION;
    public static final ReleasedFlag TRACK_STYLUS_EVER_USED;
    public static final UnreleasedFlag USER_TRACKER_BACKGROUND_CALLBACKS;
    public static final ReleasedFlag USE_NEW_ACTIVITY_STARTER;
    public static final ReleasedFlag WALLPAPER_FULLSCREEN_PREVIEW;
    public static final UnreleasedFlag WALLPAPER_PICKER_GRID_APPLY_BUTTON;
    public static final ReleasedFlag WALLPAPER_PICKER_PAGE_TRANSITIONS;
    public static final ReleasedFlag WALLPAPER_PICKER_PREVIEW_ANIMATION;
    public static final ReleasedFlag WALLPAPER_PICKER_UI_FOR_AIWP;
    public static final UnreleasedFlag WARN_ON_BLOCKING_BINDER_TRANSACTIONS;

    @Keep
    public static final SysPropBooleanFlag WM_ALWAYS_ENFORCE_PREDICTIVE_BACK;

    @Keep
    public static final SysPropBooleanFlag WM_ENABLE_PREDICTIVE_BACK_ANIM;

    static {
        FlagsFactory flagsFactory = FlagsFactory.INSTANCE;
        NULL_FLAG = flagsFactory.unreleasedFlag("null_flag", "systemui", false);
        NOTIFICATION_DRAG_TO_CONTENTS = flagsFactory.resourceBooleanFlag(R.bool.config_notificationToContents, "notification_drag_to_contents", "systemui");
        NEW_UNLOCK_SWIPE_ANIMATION = flagsFactory.releasedFlag("new_unlock_swipe_animation", "systemui");
        CHARGING_RIPPLE = flagsFactory.resourceBooleanFlag(R.bool.flag_charging_ripple, "charging_ripple", "systemui");
        BIOMETRICS_ANIMATION_REVAMP = flagsFactory.unreleasedFlag("biometrics_animation_revamp", "systemui", false);
        ENABLE_WALLET_CONTEXTUAL_LOYALTY_CARDS = flagsFactory.releasedFlag("enable_wallet_contextual_loyalty_cards", "systemui");
        WALLPAPER_FULLSCREEN_PREVIEW = flagsFactory.releasedFlag(CustomizationProviderContract.FlagsTable.FLAG_NAME_WALLPAPER_FULLSCREEN_PREVIEW, "systemui");
        WALLPAPER_PICKER_UI_FOR_AIWP = flagsFactory.releasedFlag(CustomizationProviderContract.FlagsTable.FLAG_NAME_WALLPAPER_PICKER_UI_FOR_AIWP, "systemui");
        WALLPAPER_PICKER_PAGE_TRANSITIONS = flagsFactory.releasedFlag(CustomizationProviderContract.FlagsTable.FLAG_NAME_PAGE_TRANSITIONS, "systemui");
        WALLPAPER_PICKER_GRID_APPLY_BUTTON = flagsFactory.unreleasedFlag(CustomizationProviderContract.FlagsTable.FLAG_NAME_GRID_APPLY_BUTTON, "systemui", false);
        WALLPAPER_PICKER_PREVIEW_ANIMATION = flagsFactory.releasedFlag(CustomizationProviderContract.FlagsTable.FLAG_NAME_WALLPAPER_PICKER_PREVIEW_ANIMATION, "systemui");
        POWER_MENU_LITE = flagsFactory.releasedFlag("power_menu_lite", "systemui");
        SMARTSPACE_SHARED_ELEMENT_TRANSITION_ENABLED = flagsFactory.releasedFlag("smartspace_shared_element_transition_enabled", "systemui");
        HIDE_SMARTSPACE_ON_DREAM_OVERLAY = flagsFactory.releasedFlag("hide_smartspace_on_dream_overlay", "systemui");
        SHOW_WEATHER_COMPLICATION_ON_DREAM_OVERLAY = flagsFactory.releasedFlag("show_weather_complication_on_dream_overlay", "systemui");
        COMBINED_QS_HEADERS = flagsFactory.unreleasedFlag("combined_qs_headers", "systemui", false);
        PEOPLE_TILE = flagsFactory.resourceBooleanFlag(R.bool.flag_conversations, "people_tile", "systemui");
        QS_USER_DETAIL_SHORTCUT = flagsFactory.resourceBooleanFlag(R.bool.flag_lockscreen_qs_user_detail_shortcut, "qs_user_detail_shortcut", "systemui");
        FULL_SCREEN_USER_SWITCHER = flagsFactory.resourceBooleanFlag(R.bool.config_enableFullscreenUserSwitcher, "full_screen_user_switcher", "systemui");
        QS_SECONDARY_DATA_SUB_INFO = flagsFactory.releasedFlag("qs_secondary_data_sub_info", "systemui");
        ENABLE_NEW_QS_EDIT_MODE = flagsFactory.unreleasedFlag("enable_new_qs_edit_mode", "systemui", false);
        ROAMING_INDICATOR_VIA_DISPLAY_INFO = flagsFactory.releasedFlag("roaming_indicator_via_display_info", "systemui");
        FILTER_PROVISIONING_NETWORK_SUBSCRIPTIONS = flagsFactory.releasedFlag("filter_provisioning_network_subscriptions", "systemui");
        INCOMPATIBLE_CHARGING_BATTERY_ICON = flagsFactory.releasedFlag("incompatible_charging_battery_icon", "systemui");
        NEW_SHADE_CARRIER_GROUP_MOBILE_ICONS = flagsFactory.releasedFlag("new_shade_carrier_group_mobile_icons", "systemui");
        MONET = flagsFactory.resourceBooleanFlag(R.bool.flag_monet, "monet", "systemui");
        REGION_SAMPLING = flagsFactory.unreleasedFlag("region_sampling", "systemui", false);
        SCREEN_CONTENTS_TRANSLATION = flagsFactory.unreleasedFlag("screen_contents_translation", "systemui", false);
        MONOCHROMATIC_THEME = flagsFactory.releasedFlag("monochromatic", "systemui");
        COLOR_FIDELITY = flagsFactory.unreleasedFlag("color_fidelity", "systemui", false);
        DREAM_MEDIA_COMPLICATION = flagsFactory.unreleasedFlag("dream_media_complication", "systemui", false);
        DREAM_MEDIA_TAP_TO_OPEN = flagsFactory.unreleasedFlag("dream_media_tap_to_open", "systemui", false);
        SIMULATE_DOCK_THROUGH_CHARGING = flagsFactory.releasedFlag("simulate_dock_through_charging", "systemui");
        ALWAYS_SHOW_HOME_CONTROLS_ON_DREAMS = flagsFactory.releasedFlag("always_show_home_controls_on_dreams", "systemui");
        LOCKSCREEN_ENABLE_LANDSCAPE = flagsFactory.unreleasedFlag("lockscreen.enable_landscape", "systemui", false);
        WM_ENABLE_PREDICTIVE_BACK_ANIM = flagsFactory.sysPropBooleanFlag("persist.wm.debug.predictive_back_anim", "systemui", true);
        WM_ALWAYS_ENFORCE_PREDICTIVE_BACK = flagsFactory.sysPropBooleanFlag("persist.wm.debug.predictive_back_always_enforce", "systemui", false);
        SCREENSHOT_APP_CLIPS = flagsFactory.releasedFlag("screenshot_app_clips", "systemui");
        QUICK_TAP_IN_PCC = flagsFactory.releasedFlag("quick_tap_in_pcc", "systemui");
        QUICK_TAP_FLOW_FRAMEWORK = flagsFactory.unreleasedFlag("quick_tap_flow_framework", "systemui", false);
        CLIPBOARD_REMOTE_BEHAVIOR = flagsFactory.releasedFlag("clipboard_remote_behavior", "systemui");
        NOTE_TASKS = flagsFactory.releasedFlag("keycode_flag", "systemui");
        TRACK_STYLUS_EVER_USED = flagsFactory.releasedFlag("track_stylus_ever_used", "systemui");
        ENABLE_STYLUS_CHARGING_UI = flagsFactory.releasedFlag("enable_stylus_charging_ui", "systemui");
        ENABLE_USI_BATTERY_NOTIFICATIONS = flagsFactory.releasedFlag("enable_usi_battery_notifications", "systemui");
        ENABLE_STYLUS_EDUCATION = flagsFactory.releasedFlag("enable_stylus_education", "systemui");
        WARN_ON_BLOCKING_BINDER_TRANSACTIONS = flagsFactory.unreleasedFlag("warn_on_blocking_binder_transactions", "systemui", false);
        USER_TRACKER_BACKGROUND_CALLBACKS = flagsFactory.unreleasedFlag("user_tracker_background_callbacks", "systemui", false);
        EXPERIMENTAL_FLAG = flagsFactory.unreleasedFlag("exp_flag_release", "systemui", false);
        SHORTCUT_LIST_SEARCH_LAYOUT = flagsFactory.releasedFlag("shortcut_list_search_layout", "systemui");
        KEYBOARD_BACKLIGHT_INDICATOR = flagsFactory.releasedFlag("keyboard_backlight_indicator", "systemui");
        SPLIT_SHADE_SUBPIXEL_OPTIMIZATION = flagsFactory.unreleasedFlag("split_shade_subpixel_optimization", "systemui", false);
        USE_NEW_ACTIVITY_STARTER = flagsFactory.releasedFlag("use_new_activity_starter", "systemui");
        BIGPICTURE_NOTIFICATION_LAZY_LOADING = flagsFactory.unreleasedFlag("bigpicture_notification_lazy_loading", "systemui", false);
        ENABLE_NEW_PRIVACY_DIALOG = flagsFactory.releasedFlag("enable_new_privacy_dialog", "systemui");
        DECOUPLE_REMOTE_INPUT_DELEGATE_AND_CALLBACK_UPDATE = flagsFactory.unreleasedFlag("decouple_remote_input_delegate_and_callback_update", "systemui", false);
        ENABLE_CLOCK_KEYGUARD_PRESENTATION = flagsFactory.releasedFlag("enable_clock_keyguard_presentation", "systemui");
        SHARE_WIFI_QS_BUTTON = flagsFactory.releasedFlag("share_wifi_qs_button", "systemui");
        BLUETOOTH_QS_TILE_DIALOG = flagsFactory.releasedFlag("bluetooth_qs_tile_dialog", "systemui");
        COMMUNAL_SERVICE_ENABLED = flagsFactory.resourceBooleanFlag(R.bool.config_communalServiceEnabled, "communal_service_enabled", "systemui");
    }

    public final ResourceBooleanFlag getCHARGING_RIPPLE() {
        return CHARGING_RIPPLE;
    }

    public final UnreleasedFlag getEXPERIMENTAL_FLAG() {
        return EXPERIMENTAL_FLAG;
    }

    public final ReleasedFlag getFILTER_PROVISIONING_NETWORK_SUBSCRIPTIONS() {
        return FILTER_PROVISIONING_NETWORK_SUBSCRIPTIONS;
    }

    public final ReleasedFlag getNEW_SHADE_CARRIER_GROUP_MOBILE_ICONS() {
        return NEW_SHADE_CARRIER_GROUP_MOBILE_ICONS;
    }

    public final ReleasedFlag getNEW_UNLOCK_SWIPE_ANIMATION() {
        return NEW_UNLOCK_SWIPE_ANIMATION;
    }

    public final ResourceBooleanFlag getPEOPLE_TILE() {
        return PEOPLE_TILE;
    }

    public final UnreleasedFlag getQUICK_TAP_FLOW_FRAMEWORK() {
        return QUICK_TAP_FLOW_FRAMEWORK;
    }

    public final ReleasedFlag getQUICK_TAP_IN_PCC() {
        return QUICK_TAP_IN_PCC;
    }

    public final UnreleasedFlag getREGION_SAMPLING() {
        return REGION_SAMPLING;
    }

    public final ReleasedFlag getROAMING_INDICATOR_VIA_DISPLAY_INFO() {
        return ROAMING_INDICATOR_VIA_DISPLAY_INFO;
    }

    public final UnreleasedFlag getSCREEN_CONTENTS_TRANSLATION() {
        return SCREEN_CONTENTS_TRANSLATION;
    }

    public final ReleasedFlag getSIMULATE_DOCK_THROUGH_CHARGING() {
        return SIMULATE_DOCK_THROUGH_CHARGING;
    }

    public final ReleasedFlag getSMARTSPACE_SHARED_ELEMENT_TRANSITION_ENABLED() {
        return SMARTSPACE_SHARED_ELEMENT_TRANSITION_ENABLED;
    }
}
