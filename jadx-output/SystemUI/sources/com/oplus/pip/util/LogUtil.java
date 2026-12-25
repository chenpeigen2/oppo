package com.oplus.pip.util;

import android.os.Debug;
import android.os.SystemProperties;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class LogUtil {
    public static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "Pip2";

    public static void d(String str, String str2) {
        Log.d(str, str2);
    }

    public static void debugD(String str, String str2) {
        if (DEBUG) {
            Log.d(str, str2);
        }
    }

    public static void debugI(String str, String str2) {
        if (DEBUG) {
            Log.i(str, str2);
        }
    }

    public static void i(String str, String str2) {
        Log.i(str, str2);
    }

    public static void logD(String str, String str2) {
        Fragment$5$$ExternalSyntheticOutline0.m("Pip2-->", str2, str);
    }

    public static void logE(String str, String str2) {
        Log.e(TAG, str + com.oplusos.systemui.common.util.LogUtil.SEPARATOR + str2);
    }

    public static void logI(String str, String str2) {
        Log.i(TAG, str + com.oplusos.systemui.common.util.LogUtil.SEPARATOR + str2);
    }

    public static void logWithCaller(String str, String str2) {
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Pip2-->", str2, " ");
        sbM.append(Debug.getCallers(3));
        Log.d(str, sbM.toString());
    }
}
