package com.oplusos.systemui.common.utils;

import android.content.Context;
import android.service.notification.ZenModeConfig;
import android.text.format.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DndInfoUtil {
    public static final Object LOCK_OBJECT = new Object();
    public static volatile DndInfoUtil sInstance;
    public String mAutomaticRuleTitle;
    public long mEndTime;
    public boolean mIsAutomaticActive;

    public static String getFormattedTime12or24(Context context, long j, boolean z) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        boolean zIs24HourFormat = DateFormat.is24HourFormat(context);
        Locale locale = Locale.getDefault();
        if (z) {
            return new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, zIs24HourFormat ? "MMMdHm" : "MMMdhma"), locale).format(calendar.getTime());
        }
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, zIs24HourFormat ? "Hm" : "hma"), locale).format(calendar.getTime());
    }

    public static final DndInfoUtil getInstance() {
        DndInfoUtil dndInfoUtil;
        if (sInstance != null) {
            return sInstance;
        }
        synchronized (LOCK_OBJECT) {
            try {
                if (sInstance == null) {
                    sInstance = new DndInfoUtil();
                }
                dndInfoUtil = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dndInfoUtil;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplusos.systemui.common.utils.ValidRuleInfo getValidRule(android.service.notification.ZenModeConfig r17) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.utils.DndInfoUtil.getValidRule(android.service.notification.ZenModeConfig):com.oplusos.systemui.common.utils.ValidRuleInfo");
    }

    public String getAutomaticRuleTitle() {
        return this.mAutomaticRuleTitle;
    }

    public final String getFormatEndTime(Context context, long j) {
        if ((j >= 0 ? j : this.mEndTime) <= 0) {
            return "";
        }
        boolean zIs24HourFormat = DateFormat.is24HourFormat(context);
        Locale locale = Locale.getDefault();
        if (ZenModeConfig.isToday(j)) {
            return new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, zIs24HourFormat ? "Hm" : "hma"), locale).format(Long.valueOf(j));
        }
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, zIs24HourFormat ? "EHm" : "Ehma"), locale).format(Long.valueOf(j));
    }
}
