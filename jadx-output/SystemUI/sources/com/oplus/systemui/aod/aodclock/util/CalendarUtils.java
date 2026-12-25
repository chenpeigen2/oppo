package com.oplus.systemui.aod.aodclock.util;

import android.content.Context;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CalendarUtils {
    public static long getNextRtcTime() {
        Calendar calendar = Calendar.getInstance();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "CalendarUtils", "updateTime: calendarNow " + calendar.getTimeInMillis());
        }
        calendar.add(12, 1);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static int getNowTimeInMinute() {
        int i;
        int i2;
        Calendar calendar = Calendar.getInstance();
        if (calendar != null) {
            i = calendar.get(11);
            i2 = calendar.get(12);
        } else {
            i = 0;
            i2 = 0;
        }
        return (i * 60) + i2;
    }

    public static boolean isChinese(Context context) {
        String string = context.getResources().getConfiguration().locale.toString();
        if (string != null) {
            return string.equalsIgnoreCase("zh_CN") || string.equalsIgnoreCase("zh_TW") || string.equalsIgnoreCase("zh_HK");
        }
        return false;
    }
}
