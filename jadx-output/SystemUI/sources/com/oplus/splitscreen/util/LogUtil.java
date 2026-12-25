package com.oplus.splitscreen.util;

import android.os.Debug;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Slog;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class LogUtil {
    public static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public static void d(String str, String str2) {
        Slog.d("SplitScreen-->" + str, str2);
    }

    public static void debugD(String str, String str2, boolean z) {
        if (DEBUG) {
            if (!z) {
                Slog.d("SplitScreen-->" + str, str2);
            } else {
                String strM = FileProvider$$ExternalSyntheticOutline0.m("SplitScreen-->", str);
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, OplusKeyguardSimInputViewController.LINE_BREAKS);
                sbM16m.append(Debug.getCallers(8, "    "));
                Slog.d(strM, sbM16m.toString());
            }
        }
    }

    public static void debugE(String str, String str2) {
        if (DEBUG) {
            Slog.e("SplitScreen-->".concat(str), str2);
        }
    }

    public static void debugW(String str) {
        if (DEBUG) {
            Slog.w("SplitScreen-->SplitScreenCombinationIconUtil", str);
        }
    }

    public static void w(String str, String str2) {
        Slog.w("SplitScreen-->" + str, str2);
    }

    public static void debugD(String str, String str2) {
        if (DEBUG) {
            Slog.d("SplitScreen-->" + str, str2);
        }
    }
}
