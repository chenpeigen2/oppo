package com.oplus.drs.statistics.comm.util;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FBEUtil {
    public static boolean isFBEVersion() {
        String str = null;
        try {
            str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.crypto.type");
        } catch (Throwable th) {
            Log.e("FBE", "getSystemProperty error: " + th.getMessage());
        }
        return "file".equals(str);
    }
}
