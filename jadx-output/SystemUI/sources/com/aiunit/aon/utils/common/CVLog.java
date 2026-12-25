package com.aiunit.aon.utils.common;

import android.util.Log;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CVLog {
    public static void e(String str, String str2) {
        Log.e("AONLog", encodeLog(str + IssueRecordingState.TAG_TITLE_DELIMITER + str2));
    }

    public static String encodeLog(String str) {
        if (str.indexOf(37) >= 0) {
            str = str.replace("%", "%25");
        }
        if (str.indexOf(36) >= 0) {
            str = str.replace("$", "%24");
        }
        if (str.indexOf(13) >= 0) {
            str = str.replace("\r", "%0D");
        }
        if (str.indexOf(10) >= 0) {
            str = str.replace(OplusKeyguardSimInputViewController.LINE_BREAKS, "%0A");
        }
        int iIndexOf = str.indexOf("org.json.JSONException");
        return -1 != iIndexOf ? str.substring(0, iIndexOf).concat(" from JSONException!") : str;
    }

    public static void i(String str, String str2) {
        Log.i("AONLog", encodeLog(str + IssueRecordingState.TAG_TITLE_DELIMITER + str2));
    }

    public static void w(String str, String str2) {
        Log.w("AONLog", encodeLog(str + IssueRecordingState.TAG_TITLE_DELIMITER + str2));
    }
}
