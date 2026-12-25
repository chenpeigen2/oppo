package com.android.settingslib.fuelgauge;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.KeyValueListParser;
import android.util.Slog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BatterySaverUtils {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Parameters {
        public final int endNth;
        public final int startNth;

        public Parameters(Context context) {
            String string = Settings.Global.getString(context.getContentResolver(), "low_power_mode_suggestion_params");
            KeyValueListParser keyValueListParser = new KeyValueListParser(',');
            try {
                keyValueListParser.setString(string);
            } catch (IllegalArgumentException unused) {
                Slog.wtf("BatterySaverUtils", "Bad constants: " + string);
            }
            this.startNth = keyValueListParser.getInt("start_nth", 4);
            this.endNth = keyValueListParser.getInt("end_nth", 8);
        }
    }

    public static void sendSystemUiBroadcast(Context context, String str, Bundle bundle) {
        Intent intent = new Intent(str);
        intent.setFlags(268435456);
        intent.setPackage("com.android.systemui");
        intent.putExtras(bundle);
        context.sendBroadcast(intent);
    }

    private static void setBatterySaverConfirmationAcknowledged(Context context) {
        Settings.Secure.putInt(context.getContentResolver(), "low_power_warning_acknowledged", 1);
        Settings.Secure.putInt(context.getContentResolver(), "extra_low_power_warning_acknowledged", 1);
    }

    public static synchronized void setPowerSaveMode(Context context, boolean z) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
            Bundle bundle = new Bundle(1);
            bundle.putBoolean("extra_confirm_only", false);
            if (z) {
                setBatterySaverConfirmationAcknowledged(context);
            }
            if (powerManager.setPowerSaveModeEnabled(z)) {
                if (z) {
                    int i = Settings.Secure.getInt(contentResolver, "low_power_manual_activation_count", 0) + 1;
                    Settings.Secure.putInt(contentResolver, "low_power_manual_activation_count", i);
                    Parameters parameters = new Parameters(context);
                    if (i >= parameters.startNth && i <= parameters.endNth && Settings.Global.getInt(contentResolver, "low_power_trigger_level", 0) == 0 && Settings.Secure.getInt(contentResolver, "suppress_auto_battery_saver_suggestion", 0) == 0) {
                        sendSystemUiBroadcast(context, "PNW.autoSaverSuggestion", bundle);
                    }
                }
                Bundle bundle2 = new Bundle(2);
                bundle2.putInt("extra_power_save_mode_manual_enabled_reason", 4);
                bundle2.putBoolean("extra_power_save_mode_manual_enabled", z);
                sendSystemUiBroadcast(context, "com.android.settingslib.fuelgauge.ACTION_SAVER_STATE_MANUAL_UPDATE", bundle2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
