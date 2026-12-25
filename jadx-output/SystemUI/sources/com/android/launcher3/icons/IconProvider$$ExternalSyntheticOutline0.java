package com.android.launcher3.icons;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class IconProvider$$ExternalSyntheticOutline0 {
    public static String m(String str, String str2, String str3, boolean z, boolean z2) {
        return str + z + str2 + z2 + str3;
    }

    public static void m(float f, int i, String str, String str2, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        sb.append(f);
        sb.append(str2);
    }

    public static void m(Exception exc, StringBuilder sb, String str) {
        sb.append(exc.getMessage());
        Log.e(str, sb.toString());
    }
}
