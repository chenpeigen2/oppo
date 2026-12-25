package com.oplus.base.ocrscanner.oseesdk.utils;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LogHelper {
    public static final LogHelper INSTANCE = new LogHelper();

    private LogHelper() {
    }

    public static /* synthetic */ void d$default(LogHelper logHelper, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        logHelper.d(str, str2, str3);
    }

    public static /* synthetic */ void e$default(LogHelper logHelper, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        logHelper.e(str, str2, str3);
    }

    public static /* synthetic */ void i$default(LogHelper logHelper, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        logHelper.i(str, str2, str3);
    }

    public static /* synthetic */ void w$default(LogHelper logHelper, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        logHelper.w(str, str2, str3);
    }

    public final void d(String str, String str2, String str3) {
        ExifInterface$$ExternalSyntheticOutline1.m(ExifInterface$$ExternalSyntheticOutline1.m("[", str, "-", str3, "] "), str2, str);
    }

    public final void e(String str, String str2, String str3) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", str, "-", str3, "] ");
        sbM.append(str2);
        Log.e(str, sbM.toString());
    }

    public final void i(String str, String str2, String str3) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", str, "-", str3, "] ");
        sbM.append(str2);
        Log.i(str, sbM.toString());
    }

    public final void w(String str, String str2, String str3) {
        ConstraintSet$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("[", str, "-", str3, "] "), str2, str);
    }
}
