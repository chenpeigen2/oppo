package com.oplus.systemui.capsule.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DateUtils {
    private static final String STR_DATE_FORMAT = "yyyy-MM-dd";
    private static final String STR_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static volatile TimeZone timeZone;
    public static final DateUtils INSTANCE = new DateUtils();
    private static final DateUtils$DATE_FORMAT$1 DATE_FORMAT = new DateUtils$DATE_FORMAT$1();
    private static final DateUtils$DATE_TIME_FORMAT$1 DATE_TIME_FORMAT = new DateUtils$DATE_TIME_FORMAT$1();

    public static final SimpleDateFormat getDateFormat() {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) DATE_FORMAT.get();
        TimeZone timeZone2 = timeZone;
        if (timeZone2 != null && !timeZone2.equals(simpleDateFormat.getTimeZone())) {
            simpleDateFormat.setTimeZone(timeZone2);
        }
        simpleDateFormat.getClass();
        return simpleDateFormat;
    }

    public static final SimpleDateFormat getDateTimeFormat() {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) DATE_TIME_FORMAT.get();
        TimeZone timeZone2 = timeZone;
        if (timeZone2 != null && !timeZone2.equals(simpleDateFormat.getTimeZone())) {
            simpleDateFormat.setTimeZone(timeZone2);
        }
        simpleDateFormat.getClass();
        return simpleDateFormat;
    }

    public static final long getNextDayStart() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static final long getStartTimeOfDay() {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static final long getTodayEnd() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar.getTime().getTime();
    }

    public final TimeZone getTimeZone() {
        return timeZone;
    }

    public final void setTimeZone(TimeZone timeZone2) {
        timeZone = timeZone2;
    }
}
