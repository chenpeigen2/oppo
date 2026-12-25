package com.oplus.drs.statistics.util;

import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TimeInfoUtil {
    public static long getCurrentTime() {
        return System.currentTimeMillis();
    }

    public static String getFormatDate() {
        return new SimpleDateFormat("yyyyMMdd").format(new Date());
    }

    public static String getFormatHour() {
        return new SimpleDateFormat("yyyyMMddHH").format(new Date());
    }

    public static String getFormatTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }
}
