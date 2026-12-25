package com.oplus.zoom.ui.common;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class UiLogUtils {
    private static final String LOG_TAG = "ZoomUiController";
    public static final String TAG_CONFIGURATION = "ZoomUiConfiguration";
    public static final String TAG_FLOAT_HANDLE = "FloatHandle";
    public static final String TAG_OBSERVER = "ZoomUiObserver";
    public static final String TAG_TIPS = "Tips";
    public static final String TAG_UI_MANAGER = "ZoomUIManager";

    public static void d(String str, String str2) {
        Log.d(LOG_TAG, str + "-" + str2);
    }

    public static void e(String str, String str2, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append(", Exception: ");
        IconProvider$$ExternalSyntheticOutline0.m(exc, sb, LOG_TAG);
    }

    public static void i(String str, String str2) {
        Log.i(LOG_TAG, str + "-" + str2);
    }

    public static void v(String str) {
    }

    public static void v(String str, String str2) {
    }

    public static void w(String str, String str2) {
        Log.w(LOG_TAG, str + "-" + str2);
    }

    public static void d(String str) {
        Log.d(LOG_TAG, str);
    }

    public static void i(String str) {
        Log.i(LOG_TAG, str);
    }

    public static void w(String str) {
        Log.w(LOG_TAG, str);
    }

    public static void e(String str, Exception exc) {
        IconProvider$$ExternalSyntheticOutline0.m(exc, Bundler$$ExternalSyntheticOutline0.m16m(str, ", Exception: "), LOG_TAG);
    }
}
