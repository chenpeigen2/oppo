package com.oplus.systemui.flashlight.nightlight;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNightLightRepository {
    public static final String KEY_ENABLE = "oplus_night_light_enable_state";
    public static final String KEY_START_TIME = "oplus_night_light_start_time";
    public static final String KEY_STOP_TIME = "oplus_night_light_stop_time";
    private static final String SP_NAME = "OPLUS_NIGHT_LIGHT";
    public static final String TAG = "OplusNightLightRepository";
    public static volatile boolean migrated;
    public static final OplusNightLightRepository INSTANCE = new OplusNightLightRepository();
    private static final String SP_KEY_ENABLE = "night_light_enable_state";
    private static final String SP_KEY_START_TIME = "start_time";
    private static final String SP_KEY_STOP_TIME = "stop_time";
    private static final String[] SP_KEYS = {SP_KEY_ENABLE, SP_KEY_START_TIME, SP_KEY_STOP_TIME};
    private static final Object migrateLock = new Object();

    public static final void ensureMigrated(Context context) {
        if (migrated) {
            return;
        }
        synchronized (migrateLock) {
            if (migrated) {
                return;
            }
            OplusNightLightRepository oplusNightLightRepository = INSTANCE;
            Context applicationContext = context.getApplicationContext();
            oplusNightLightRepository.getClass();
            migrateFromSpIfNeeded(applicationContext);
            migrated = true;
        }
    }

    public static void migrateFromSpIfNeeded(Context context) {
        if (Settings.System.getString(context.getContentResolver(), KEY_ENABLE) != null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
        for (String str : SP_KEYS) {
            if (sharedPreferences.contains(str)) {
                boolean z = sharedPreferences.getBoolean(SP_KEY_ENABLE, false);
                long j = sharedPreferences.getLong(SP_KEY_START_TIME, 79200000L);
                long j2 = sharedPreferences.getLong(SP_KEY_STOP_TIME, 25200000L);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusNightLightRepository-->".concat("migrateFromSpIfNeeded: enable=" + z + " start=" + j + " end=" + j2));
                }
                Settings.System.putInt(context.getContentResolver(), KEY_ENABLE, z ? 1 : 0);
                Settings.System.putLong(context.getContentResolver(), KEY_START_TIME, j);
                Settings.System.putLong(context.getContentResolver(), KEY_STOP_TIME, j2);
                return;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusNightLightRepository-->migrateFromSpIfNeeded: no legacy data, skip");
        }
    }
}
