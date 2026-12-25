package com.oplus.systemui.keyguard;

import android.content.Context;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OpRelativeTimeHelper {
    public static final SimpleDateFormat TIMESTAMP_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss z");
    public final long mBeginTime;
    public final Context mContext;

    public OpRelativeTimeHelper(Context context) throws Settings.SettingNotFoundException {
        long jElapsedRealtime;
        this.mContext = context;
        int i = -1;
        int i2 = context.getSharedPreferences("unlockcounter_prefs", 0).getInt("boot_count", -1);
        try {
            i = Settings.Global.getInt(context.getContentResolver(), "boot_count");
        } catch (Settings.SettingNotFoundException unused) {
            Log.e("OpRelativeTimeHelper", "Failed to read system boot count from Settings.Global.BOOT_COUNT");
        }
        if (i <= i2) {
            long beginTimeFromFile = getBeginTimeFromFile();
            this.mBeginTime = beginTimeFromFile;
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isPanicVersion()) {
                Log.d("OpRelativeTimeHelper", "maybe crash happened. beginTime= " + beginTimeFromFile);
                return;
            }
            return;
        }
        this.mContext.getSharedPreferences("unlockcounter_prefs", 0).edit().putInt("boot_count", i).apply();
        long lastElapsedRealtime = getLastElapsedRealtime();
        String lastActiveTime = getLastActiveTime();
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (TextUtils.isEmpty(lastActiveTime)) {
            jElapsedRealtime = 0;
        } else {
            try {
                jElapsedRealtime = (timeInMillis - SystemClock.elapsedRealtime()) - TIMESTAMP_FORMAT.parse(lastActiveTime).getTime();
            } catch (ParseException e) {
                Log.d("OpRelativeTimeHelper", "lastActiveTime parse error", e);
            }
        }
        long j = (jElapsedRealtime > 0 ? jElapsedRealtime : 0L) + lastElapsedRealtime;
        this.mBeginTime = j;
        this.mContext.getSharedPreferences("unlockcounter_prefs", 0).edit().putLong("begin_time", j).apply();
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isPanicVersion()) {
            StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(lastElapsedRealtime, "Device has just boot. lastElapsedRealtime= ", ", lastActiveTime= ", lastActiveTime);
            sbM.append(", currentTime= ");
            sbM.append(TIMESTAMP_FORMAT.format(Long.valueOf(timeInMillis)));
            sbM.append(", deltaTime= ");
            sbM.append(jElapsedRealtime);
            sbM.append(", beginTime= ");
            sbM.append(j);
            Log.d("OpRelativeTimeHelper", sbM.toString());
        }
    }

    private long getBeginTimeFromFile() {
        return this.mContext.getSharedPreferences("unlockcounter_prefs", 0).getLong("begin_time", 0L);
    }

    private String getLastActiveTime() {
        return this.mContext.getSharedPreferences("unlockcounter_prefs", 0).getString("last_active_time", null);
    }

    private long getLastElapsedRealtime() {
        return this.mContext.getSharedPreferences("unlockcounter_prefs", 0).getLong("last_elapsed_real_time", 0L);
    }

    public long getBeginTime() {
        return this.mBeginTime;
    }
}
