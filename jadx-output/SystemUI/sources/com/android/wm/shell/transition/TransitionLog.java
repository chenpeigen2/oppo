package com.android.wm.shell.transition;

import android.os.SystemProperties;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TransitionLog {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    public static final int DEPTH = 5;
    private static final String TAG = "OplusShellTransition";

    public static void always(String str) {
        Log.d(TAG, str);
    }

    public static void debug(String str) {
        if (DEBUG) {
            Log.d(TAG, str);
        }
    }

    public static void e(Exception exc, String str) {
        IconProvider$$ExternalSyntheticOutline0.m(exc, Bundler$$ExternalSyntheticOutline0.m16m(str, ", "), TAG);
    }

    public static void i(String str) {
        if (DEBUG) {
            Log.i(TAG, str);
        }
    }

    public static void v(String str) {
    }

    public static void w(String str) {
        Log.w(TAG, str);
    }
}
