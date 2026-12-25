package com.oplus.transition;

import com.oplus.refreshrate.AdfrV32FrameRateUtils;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusShellDynamicLogConfig {
    private static final String FRAME_RATE = "oplus_frame_rate";

    public static boolean doDump(PrintWriter printWriter, String[] strArr) {
        return dynamicallyConfigLogTag(printWriter, strArr);
    }

    private static boolean dynamicallyConfigLogTag(PrintWriter printWriter, String[] strArr) {
        if (strArr.length != 2 || !FRAME_RATE.equals(strArr[0])) {
            return false;
        }
        AdfrV32FrameRateUtils.DEBUG = "1".equals(strArr[1]);
        return true;
    }
}
