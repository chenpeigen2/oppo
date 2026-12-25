package com.android.systemui.application.impl;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class SystemUIApplicationImpl$$ExternalSyntheticOutline0 {
    public static String m(String str, String str2, String str3, String str4, String str5) {
        return str5.concat(str + str2 + str3 + str4);
    }

    public static String m(String str, String str2, String str3, boolean z, boolean z2) {
        return str3.concat(str + z + str2 + z2);
    }

    public static String m(String str, String str2, StringBuilder sb, boolean z, boolean z2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        return str2.concat(sb.toString());
    }

    public static StringBuilder m(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j);
        return sb;
    }

    public static void m(String str, String str2, StringBuilder sb, boolean z) {
        sb.append(z);
        Log.d(str2, str.concat(sb.toString()));
    }
}
