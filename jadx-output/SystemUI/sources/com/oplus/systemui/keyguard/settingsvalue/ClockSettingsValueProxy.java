package com.oplus.systemui.keyguard.settingsvalue;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ClockSettingsValueProxy extends AbsSettingsValueProxy {
    public static final Companion Companion = new Companion();
    public static final String ENABLE_DUAL_CLOCK_SCREEN_CLOCK_SWITCH = "enable_dual_clock_screen_clock_switch";
    public static final String ENABLE_DUAL_CLOCK_SWITCH = "enable_dual_clock_switch";
    public static final String ENABLE_LAND_CLOCK_SWITCH = "enable_land_clock_screen_clock_switch";
    public static final String ENABLE_LAND_CLOCK_SWITCH_FLAVOR_TWO_BACKUP = "enable_land_clock_screen_clock_switch_flavor_two_backup";
    public static final String KEYGUARD_SHOULD_SHOW_DUAL_CLOCK_STATE = "keyguard_should_show_dual_clock_state";
    private static final String KEYGUARD_STYLE_AOD_CLOCK_GRAVITY = "keyguard_style_aod_clock_gravity";
    private static final String KEYGUARD_STYLE_CLOCK_GRAVITY = "keyguard_style_clock_gravity";
    private static final String KEYGUARD_STYLE_CLOCK_SHOW_COLON = "keyguard_style_clock_show_colon";
    private static final String KEYGUARD_STYLE_CLOCK_USE_THEME = "keyguard_style_clock_use_theme";
    public static final Uri URI_LOCATED_DATA;
    public static final Uri URI_LOCATED_VALID_DATA;
    public static final Uri URI_RESIDENT_DATA;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public final int getDualClockEnable(Context context) {
            if (context != null) {
                return AbsSettingsValueProxy.Companion.getSecureIntValue(context, ClockSettingsValueProxy.ENABLE_DUAL_CLOCK_SWITCH, 1);
            }
            return 0;
        }

        public final int getDualClockOnScreenLock(Context context) {
            if (context != null) {
                return AbsSettingsValueProxy.Companion.getSecureIntValue(context, ClockSettingsValueProxy.ENABLE_DUAL_CLOCK_SCREEN_CLOCK_SWITCH, 1);
            }
            return 0;
        }

        public final String getKeyguardShouldShowDualClock(Context context) {
            return context != null ? AbsSettingsValueProxy.Companion.getSecureStringValue(context, ClockSettingsValueProxy.KEYGUARD_SHOULD_SHOW_DUAL_CLOCK_STATE) : "0";
        }

        public final int getLandClockEnable(Context context) {
            if (context == null) {
                return 1;
            }
            int secureIntValue = AbsSettingsValueProxy.Companion.getSecureIntValue(context, "enable_land_clock_screen_clock_switch", -1);
            if (secureIntValue != -1) {
                return secureIntValue;
            }
            ClockSettingsValueProxy.Companion.setLandClockEnable(context, 1);
            return 1;
        }

        public final Uri getURI_LOCATED_DATA() {
            return ClockSettingsValueProxy.URI_LOCATED_DATA;
        }

        public final Uri getURI_LOCATED_VALID_DATA() {
            return ClockSettingsValueProxy.URI_LOCATED_VALID_DATA;
        }

        public final Uri getURI_RESIDENT_DATA() {
            return ClockSettingsValueProxy.URI_RESIDENT_DATA;
        }

        public final void setCustomClockFace(Context context, String str) {
            if (context != null) {
                AbsSettingsValueProxy.Companion.setSecureStringValue(context, "lock_screen_custom_clock_face", str);
            }
        }

        public final void setKeyguardShouldShowDualClock(Context context, String str) {
            if (context != null) {
                AbsSettingsValueProxy.Companion.setSecureStringValue(context, ClockSettingsValueProxy.KEYGUARD_SHOULD_SHOW_DUAL_CLOCK_STATE, str);
            }
        }

        public final void setKeyguardStyleAODClockGravity(Context context, int i) {
            if (context != null) {
                AbsSettingsValueProxy.Companion.setSystemIntValue(context, ClockSettingsValueProxy.KEYGUARD_STYLE_AOD_CLOCK_GRAVITY, i);
            }
        }

        public final void setKeyguardStyleClockGravity(Context context, int i) {
            if (context != null) {
                AbsSettingsValueProxy.Companion.setSystemIntValue(context, ClockSettingsValueProxy.KEYGUARD_STYLE_CLOCK_GRAVITY, i);
            }
        }

        public final void setKeyguardStyleClockShowColon(Context context, boolean z) {
            if (context != null) {
                AbsSettingsValueProxy.Companion companion = AbsSettingsValueProxy.Companion;
                if (companion.getSystemIntValue(context, ClockSettingsValueProxy.KEYGUARD_STYLE_CLOCK_SHOW_COLON, -1) != z) {
                    companion.setSystemIntValue(context, ClockSettingsValueProxy.KEYGUARD_STYLE_CLOCK_SHOW_COLON, z ? 1 : 0);
                }
            }
        }

        public final void setKeyguardStyleClockUseTheme(Context context, int i) {
            if (context != null) {
                AbsSettingsValueProxy.Companion companion = AbsSettingsValueProxy.Companion;
                if (companion.getSystemIntValue(context, ClockSettingsValueProxy.KEYGUARD_STYLE_CLOCK_USE_THEME, 0) != i) {
                    companion.setSystemIntValue(context, ClockSettingsValueProxy.KEYGUARD_STYLE_CLOCK_USE_THEME, i);
                }
            }
        }

        public final void setLandClockEnable(Context context, int i) {
            AbsSettingsValueProxy.Companion.setSecureIntValue(context, "enable_land_clock_screen_clock_switch", i);
        }
    }

    static {
        String str = File.separator;
        URI_RESIDENT_DATA = Uri.parse("content://com.oplusos.weather.service.provider.data" + str + "resident_city");
        URI_LOCATED_DATA = Uri.parse("content://com.oplusos.weather.service.provider.data" + str + "attent_city");
        URI_LOCATED_VALID_DATA = Uri.parse("content://com.oplus.weather.provider.locationCallBack");
    }

    public static final int getDualClockEnable(Context context) {
        return Companion.getDualClockEnable(context);
    }

    public static final int getDualClockOnScreenLock(Context context) {
        return Companion.getDualClockOnScreenLock(context);
    }

    public static final String getKeyguardShouldShowDualClock(Context context) {
        return Companion.getKeyguardShouldShowDualClock(context);
    }

    public static final int getLandClockEnable(Context context) {
        return Companion.getLandClockEnable(context);
    }

    public static final void setCustomClockFace(Context context, String str) {
        Companion.setCustomClockFace(context, str);
    }

    public static final void setKeyguardShouldShowDualClock(Context context, String str) {
        Companion.setKeyguardShouldShowDualClock(context, str);
    }

    public static final void setKeyguardStyleAODClockGravity(Context context, int i) {
        Companion.setKeyguardStyleAODClockGravity(context, i);
    }

    public static final void setKeyguardStyleClockGravity(Context context, int i) {
        Companion.setKeyguardStyleClockGravity(context, i);
    }

    public static final void setKeyguardStyleClockShowColon(Context context, boolean z) {
        Companion.setKeyguardStyleClockShowColon(context, z);
    }

    public static final void setKeyguardStyleClockUseTheme(Context context, int i) {
        Companion.setKeyguardStyleClockUseTheme(context, i);
    }

    public static final void setLandClockEnable(Context context, int i) {
        Companion.setLandClockEnable(context, i);
    }
}
