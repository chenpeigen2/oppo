package com.android.systemui.doze;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.KeyValueListParser;
import android.util.Log;
import com.android.internal.display.BrightnessSynchronizer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AlwaysOnDisplayPolicy {
    public float dimBrightness;
    public int[] dimmingScrimArray;
    public final Context mContext;
    public final KeyValueListParser mParser;
    public long proxScreenOffDelayMs;
    public int[] screenBrightnessArray;
    public int[] wallpaperDimmingScrimArray;
    public long wallpaperFadeOutDuration;
    public long wallpaperVisibilityDuration;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsObserver extends ContentObserver {
        public final Uri ALWAYS_ON_DISPLAY_CONSTANTS_URI;

        public SettingsObserver(Handler handler) {
            super(handler);
            this.ALWAYS_ON_DISPLAY_CONSTANTS_URI = Settings.Global.getUriFor("always_on_display_constants");
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            update(uri);
        }

        public final void update(Uri uri) {
            if (uri == null || this.ALWAYS_ON_DISPLAY_CONSTANTS_URI.equals(uri)) {
                Resources resources = AlwaysOnDisplayPolicy.this.mContext.getResources();
                try {
                    AlwaysOnDisplayPolicy.this.mParser.setString(Settings.Global.getString(AlwaysOnDisplayPolicy.this.mContext.getContentResolver(), "always_on_display_constants"));
                } catch (IllegalArgumentException unused) {
                    Log.e("AlwaysOnDisplayPolicy", "Bad AOD constants");
                }
                AlwaysOnDisplayPolicy alwaysOnDisplayPolicy = AlwaysOnDisplayPolicy.this;
                alwaysOnDisplayPolicy.proxScreenOffDelayMs = alwaysOnDisplayPolicy.mParser.getLong("prox_screen_off_delay", 10000L);
                AlwaysOnDisplayPolicy.this.mParser.getLong("prox_cooldown_trigger", 2000L);
                AlwaysOnDisplayPolicy.this.mParser.getLong("prox_cooldown_period", 5000L);
                AlwaysOnDisplayPolicy alwaysOnDisplayPolicy2 = AlwaysOnDisplayPolicy.this;
                alwaysOnDisplayPolicy2.wallpaperFadeOutDuration = alwaysOnDisplayPolicy2.mParser.getLong("wallpaper_fade_out_duration", 400L);
                AlwaysOnDisplayPolicy alwaysOnDisplayPolicy3 = AlwaysOnDisplayPolicy.this;
                alwaysOnDisplayPolicy3.wallpaperVisibilityDuration = alwaysOnDisplayPolicy3.mParser.getLong("wallpaper_visibility_timeout", 60000L);
                AlwaysOnDisplayPolicy.this.dimBrightness = resources.getFloat(R.dimen.default_app_widget_padding_right);
                AlwaysOnDisplayPolicy alwaysOnDisplayPolicy4 = AlwaysOnDisplayPolicy.this;
                if (alwaysOnDisplayPolicy4.dimBrightness == -2.0f) {
                    alwaysOnDisplayPolicy4.dimBrightness = BrightnessSynchronizer.brightnessIntToFloat(resources.getInteger(R.integer.device_idle_flex_time_short_ms));
                }
                AlwaysOnDisplayPolicy alwaysOnDisplayPolicy5 = AlwaysOnDisplayPolicy.this;
                alwaysOnDisplayPolicy5.screenBrightnessArray = alwaysOnDisplayPolicy5.mParser.getIntArray("screen_brightness_array", resources.getIntArray(com.android.systemui.R.array.config_doze_brightness_sensor_to_brightness));
                AlwaysOnDisplayPolicy alwaysOnDisplayPolicy6 = AlwaysOnDisplayPolicy.this;
                alwaysOnDisplayPolicy6.dimmingScrimArray = alwaysOnDisplayPolicy6.mParser.getIntArray("dimming_scrim_array", resources.getIntArray(com.android.systemui.R.array.config_doze_brightness_sensor_to_scrim_opacity));
                AlwaysOnDisplayPolicy alwaysOnDisplayPolicy7 = AlwaysOnDisplayPolicy.this;
                alwaysOnDisplayPolicy7.wallpaperDimmingScrimArray = alwaysOnDisplayPolicy7.mParser.getIntArray("wallpaper_dimming_scrim_array", resources.getIntArray(com.android.systemui.R.array.config_doze_brightness_sensor_to_wallpaper_scrim_opacity));
            }
        }
    }

    public AlwaysOnDisplayPolicy(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mParser = new KeyValueListParser(',');
        SettingsObserver settingsObserver = new SettingsObserver(applicationContext.getMainThreadHandler());
        applicationContext.getContentResolver().registerContentObserver(settingsObserver.ALWAYS_ON_DISPLAY_CONSTANTS_URI, false, settingsObserver, -1);
        settingsObserver.update(null);
    }
}
