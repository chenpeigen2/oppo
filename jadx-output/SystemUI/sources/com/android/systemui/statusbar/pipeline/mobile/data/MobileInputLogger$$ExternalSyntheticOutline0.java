package com.android.systemui.statusbar.pipeline.mobile.data;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class MobileInputLogger$$ExternalSyntheticOutline0 {
    public static String m(String str, int i, String str2, String str3, boolean z) {
        return str3.concat(str + i + str2 + z);
    }

    public static void m(int i, String str, String str2, StringBuilder sb) {
        sb.append(i);
        Log.d(str2, str.concat(sb.toString()));
    }
}
