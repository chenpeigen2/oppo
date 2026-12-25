package com.oplus.ocs.icdf.utils;

import android.text.TextUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class b {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder("***");
        for (int iMin = Math.min(str.length(), 5); iMin > 0; iMin--) {
            sb.append(str.charAt(str.length() - iMin));
        }
        return sb.toString();
    }
}
