package com.oplus.materialsdk.uxcolor.m3color.m3.utils;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.oplus.wrapper.os.SystemProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogUtil {
    public static final LogUtil INSTANCE = new LogUtil();
    public static final boolean isLogEnable = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public static final void d(String str, String str2) {
        if (isLogEnable) {
            Log.d(getTag(str), str2);
        }
    }

    public static final void e(String str, String str2) {
        if (isLogEnable) {
            Log.e(getTag(str), str2);
        }
    }

    public static final String getTag(String str) {
        return FileProvider$$ExternalSyntheticOutline0.m("Material-", str);
    }

    public static final void i(String str, String str2) {
        if (isLogEnable) {
            Log.i(getTag(str), str2);
        }
    }

    public static final void v(String str, String str2) {
        if (isLogEnable) {
            getTag(str);
        }
    }

    public static final void w(String str, String str2) {
        if (isLogEnable) {
            Log.w(getTag(str), str2);
        }
    }
}
