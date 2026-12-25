package com.oplus.compatui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FastClickUtil {
    private static final int FAST_CLICK_THRESHOLD = 500;
    private static long sLastClickTime;

    public static boolean isFastClick() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - sLastClickTime < 500) {
            return true;
        }
        sLastClickTime = jCurrentTimeMillis;
        return false;
    }
}
