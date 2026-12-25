package com.oplus.ocs.icdf.utils;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class a {
    public static final ScheduledExecutorService a = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0673a());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ocs.icdf.utils.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0673a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "CommonUtil");
        }
    }

    public static int a(String str) {
        int i = 0;
        if (!Pattern.compile("(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}").matcher(str).matches()) {
            a$$ExternalSyntheticBUOutline0.m("Invalid ip address");
            return 0;
        }
        Matcher matcher = Pattern.compile("\\d+").matcher(str);
        int i2 = 0;
        while (matcher.find()) {
            i |= Integer.parseInt(matcher.group()) << ((3 - i2) * 8);
            i2++;
        }
        return i;
    }
}
