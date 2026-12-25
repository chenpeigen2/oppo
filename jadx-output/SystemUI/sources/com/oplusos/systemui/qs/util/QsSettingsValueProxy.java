package com.oplusos.systemui.qs.util;

import android.content.Context;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class QsSettingsValueProxy extends AbsSettingsValueProxy {
    public static final String AIRPLANE_MODE_ON = "airplane_mode_on";
    public static final String CUSTOM_VOWIFI_TILESERVICE_SUPPORT = "custom_vowifi_tileservice_support";
    public static final Companion Companion = new Companion();
    public static final String KEY_BRIGHTNESS = "screen_brightness";
    public static final String KEY_BRIGHTNESS_MODE = "screen_brightness_mode";
    public static final String KEY_CAMERA_TORCH = "oplus.camera.torch";
    public static final String KEY_DISPLAY_DATA_USAGE = "oplus_customize_disaplay_calculate_data_traffic";
    public static final String KEY_EXCLUSIVE_DATA_ACTIVED = "exclusive_data_actived";
    public static final String KEY_FLASHLIGHT_AVAILABLE = "flashlight_hide_icon";
    public static final String KEY_MULTI_SIM_NETWORK_PRIMARY_SLOT = "oplus_customize_multi_sim_network_primary_slot";
    public static final String KEY_NO_DISTURB = "qs_no_disturb";
    public static final String KEY_PERSIST_SYS_ACCESS_FLAG = "access_color_setting";
    public static final String KEY_PHONE_ANTI_THEFT_LOCATION = "phone_anti_theft_location_key";
    public static final String KEY_PREFERENCE_DND_FIRST_NOTICE = "preference_dnd_first_notice";
    public static final String KEY_SUPER_POWER_SAVE_LAUNCHER_ENTER = "super_powersave_launcher_enter";
    public static final String KEY_THERMAL_HIGH = "settings_thermal_high";
    public static final String KEY_TILES_SETTING = "sysui_qs_tiles";
    public static final String KEY_VIBRATE_WHEN_RINGING = "ring_vibration_intensity";
    public static final String KEY_VIBRATE_WHEN_SILENT = "vibrate_when_silent";
    public static final String KEY_VIRTUAL_DATA_REMOTE_VERSION = "oplus_virtual_data_remote_version";
    public static final String KEY_VO_WIFI_TIlE_SERVICE_ENABLE = "custom_vowifi_tileservice_enable";
    public static final String USER_SWITCHER_ENABLED = "user_switcher_enabled";

    public static final int getBrightness(Context context, int i) {
        return Companion.getBrightness(context, i);
    }

    public static final int getBrightnessMode(Context context) {
        return Companion.getBrightnessMode(context);
    }

    public static final int getFlashlightUnAvailable(Context context, int i) {
        return Companion.getFlashlightUnAvailable(context, i);
    }

    public static final int getMultiSimNetworkPrimarySlot(Context context, int i) {
        return Companion.getMultiSimNetworkPrimarySlot(context, i);
    }

    public static final int getThermalHigh(Context context, int i) {
        return Companion.getThermalHigh(context, i);
    }

    public static final String getTileSettings(Context context) {
        return Companion.getTileSettings(context);
    }

    public static final int getTorchValue(Context context, int i) {
        return Companion.getTorchValue(context, i);
    }

    public static final int getVibrateWhenSilent(Context context, int i) {
        return Companion.getVibrateWhenSilent(context, i);
    }

    public static final boolean isAirplaneModeOn(Context context) {
        return Companion.isAirplaneModeOn(context);
    }

    public static final boolean isDataUsageShow(Context context, int i) {
        return Companion.isDataUsageShow(context, i);
    }

    public static final boolean isExclusiveData(Context context, int i) {
        return Companion.isExclusiveData(context, i);
    }

    public static final boolean isNoDisturbMode(Context context, int i) {
        return Companion.isNoDisturbMode(context, i);
    }

    public static final boolean isPhoneAntiTheftLocationOn(Context context) {
        return Companion.isPhoneAntiTheftLocationOn(context);
    }

    public static final boolean isUserSwitchEnabled(Context context) {
        return Companion.isUserSwitchEnabled(context);
    }

    public static final boolean isVoWifiEnabled(Context context, int i) {
        return Companion.isVoWifiEnabled(context, i);
    }

    public static final void setBrightness(Context context, int i) {
        Companion.setBrightness(context, i);
    }

    public static final void setBrightnessMode(Context context, int i) {
        Companion.setBrightnessMode(context, i);
    }

    public static final void setMultiSimNetworkPrimarySlots(Context context, int i) {
        Companion.setMultiSimNetworkPrimarySlots(context, i);
    }

    public static final void setNoDisturb(Context context, int i) {
        Companion.setNoDisturb(context, i);
    }

    public static final void setTileSettings(Context context, String str) {
        Companion.setTileSettings(context, str);
    }

    public static final void setBrightness(Context context, String str) {
        Companion.setBrightness(context, str);
    }

    public static final String getBrightness(Context context) {
        return Companion.getBrightness(context);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getBrightness(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, "screen_brightness", i);
        }

        public final int getBrightnessMode(Context context) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, QsSettingsValueProxy.KEY_BRIGHTNESS_MODE, 0);
        }

        public final int getFlashlightUnAvailable(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, QsSettingsValueProxy.KEY_FLASHLIGHT_AVAILABLE, i);
        }

        public final int getMultiSimNetworkPrimarySlot(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getGlobalIntValue(context, QsSettingsValueProxy.KEY_MULTI_SIM_NETWORK_PRIMARY_SLOT, i);
        }

        public final int getThermalHigh(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, QsSettingsValueProxy.KEY_THERMAL_HIGH, i);
        }

        public final String getTileSettings(Context context) {
            return AbsSettingsValueProxy.Companion.getSecureStringValue(context, QsSettingsValueProxy.KEY_TILES_SETTING);
        }

        public final int getTorchValue(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, QsSettingsValueProxy.KEY_CAMERA_TORCH, i);
        }

        public final int getVibrateWhenRinging(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, QsSettingsValueProxy.KEY_VIBRATE_WHEN_RINGING, i);
        }

        public final int getVibrateWhenSilent(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, "vibrate_when_silent", i);
        }

        public final boolean isAirplaneModeOn(Context context) {
            return AbsSettingsValueProxy.Companion.getGlobalIntValue(context, QsSettingsValueProxy.AIRPLANE_MODE_ON, 0) == 1;
        }

        public final boolean isDataUsageShow(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, QsSettingsValueProxy.KEY_DISPLAY_DATA_USAGE, i) == 1;
        }

        public final boolean isDndFirstNotice(Context context) {
            return AbsSettingsValueProxy.Companion.getSecureIntValue(context, QsSettingsValueProxy.USER_SWITCHER_ENABLED, 0) == 0;
        }

        public final boolean isExclusiveData(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, QsSettingsValueProxy.KEY_EXCLUSIVE_DATA_ACTIVED, i) == 1;
        }

        public final boolean isNoDisturbMode(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSecureIntValue(context, "qs_no_disturb", i) == 1;
        }

        public final boolean isPhoneAntiTheftLocationOn(Context context) {
            return AbsSettingsValueProxy.Companion.getGlobalIntValue(context, QsSettingsValueProxy.KEY_PHONE_ANTI_THEFT_LOCATION, 0) == 1;
        }

        public final boolean isUserSwitchEnabled(Context context) {
            return AbsSettingsValueProxy.Companion.getGlobalIntValue(context, QsSettingsValueProxy.USER_SWITCHER_ENABLED, 0) == 1;
        }

        public final boolean isVoWifiEnabled(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSecureIntValue(context, QsSettingsValueProxy.KEY_VO_WIFI_TIlE_SERVICE_ENABLE, i) == 1;
        }

        public final void setBrightness(Context context, int i) {
            AbsSettingsValueProxy.Companion.setSystemIntValue(context, "screen_brightness", i);
        }

        public final void setBrightnessMode(Context context, int i) {
            AbsSettingsValueProxy.Companion.setSystemIntValue(context, QsSettingsValueProxy.KEY_BRIGHTNESS_MODE, i);
        }

        public final void setMultiSimNetworkPrimarySlots(Context context, int i) {
            AbsSettingsValueProxy.Companion.setGlobalIntValue(context, QsSettingsValueProxy.KEY_MULTI_SIM_NETWORK_PRIMARY_SLOT, i);
        }

        public final void setNoDisturb(Context context, int i) {
            AbsSettingsValueProxy.Companion.setSecureIntValue(context, "qs_no_disturb", i);
        }

        public final void setSuperPowerSaveEnterAction(Context context, int i) {
            AbsSettingsValueProxy.Companion.setSystemIntValue(context, "super_powersave_launcher_enter", i);
        }

        public final void setTileSettings(Context context, String str) {
            AbsSettingsValueProxy.Companion.setSecureStringValue(context, QsSettingsValueProxy.KEY_TILES_SETTING, str);
        }

        public final void setVibrateWhenRinging(Context context, int i) {
            AbsSettingsValueProxy.Companion.setSystemIntValue(context, QsSettingsValueProxy.KEY_VIBRATE_WHEN_RINGING, i);
        }

        public final void setVibrateWhenSilent(Context context, int i) {
            AbsSettingsValueProxy.Companion.setSystemIntValue(context, "vibrate_when_silent", i);
        }

        public final void setBrightness(Context context, String str) {
            AbsSettingsValueProxy.Companion.setSystemStringValue(context, "screen_brightness", str);
        }

        public final String getBrightness(Context context) {
            return AbsSettingsValueProxy.Companion.getSystemStringValue(context, "screen_brightness");
        }
    }
}
