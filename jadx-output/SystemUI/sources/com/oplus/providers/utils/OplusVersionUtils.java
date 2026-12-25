package com.oplus.providers.utils;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusVersionUtils {
    public static final boolean IS_OS_VERSION_11_3;

    static {
        try {
        } catch (Exception e) {
            Log.w("OplusVersionUtils", "isOsVersion_11_3: " + e.toString());
        }
        boolean z = OplusBuild.getOplusOSVERSION() >= ((Integer) Class.forName("com.oplus.os.OplusBuild").getField("OplusOS_11_3").get(null)).intValue();
        IS_OS_VERSION_11_3 = z;
    }
}
