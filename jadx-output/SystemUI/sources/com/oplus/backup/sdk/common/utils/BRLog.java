package com.oplus.backup.sdk.common.utils;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BRLog {
    public static int sLevel = 5;

    static {
        Pattern.compile("([a-z_][a-z0-9_]*(\\.[a-z_][a-z0-9_]*)+)");
        Pattern.compile("/((\\w|\\.|-|\\*|#)+/?)+");
    }

    public static void d(String str, String str2) {
        if (sLevel <= 3) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (sLevel <= 6) {
            Log.e(str, str2);
        }
    }

    public static String getModifiedPath(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("/")) {
            return str;
        }
        String[] strArrSplit = str.split("/");
        StringBuilder sb = new StringBuilder("/");
        if (strArrSplit.length <= 3) {
            return str;
        }
        sb.append(strArrSplit[1]);
        sb.append("/*****/");
        sb.append(strArrSplit[strArrSplit.length - 2]);
        sb.append("/");
        sb.append(strArrSplit[strArrSplit.length - 1]);
        return sb.toString();
    }

    public static String getModifiedPkg(String str) {
        if (TextUtils.isEmpty(str) || !str.contains(".")) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 1) {
            sb.append(strArrSplit[0]);
            sb.append(".*****");
            for (int i = 2; i < strArrSplit.length; i++) {
                sb.append(".");
                sb.append(strArrSplit[i]);
            }
        }
        return sb.toString();
    }

    public static void setLogLevel(int i) {
        sLevel = i;
        Log.i("BRLog", "setLogLevel:" + i);
    }

    public static void w(String str, String str2) {
        if (sLevel <= 5) {
            Log.w(str, str2);
        }
    }
}
