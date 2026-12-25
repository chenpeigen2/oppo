package com.oplus.keyguard;

import android.util.Log;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class KeyguardVFXController$$ExternalSyntheticOutline0 {
    public static String m(String str, int i, String str2, String str3, boolean z) {
        return str3.concat(str + z + str2 + i);
    }

    public static String m(StringBuilder sb, float f, String str, float f2, String str2) {
        sb.append(f);
        sb.append(str);
        sb.append(f2);
        return str2.concat(sb.toString());
    }

    public static void m(String str, String str2, String str3) {
        KgdLogUtil.i(str3, str + str2);
    }

    public static void m(String str, String str2, Throwable th) {
        KgdLogUtil.e(str2, str + th);
    }

    public static void m(StringBuilder sb, float f, String str, String str2) {
        sb.append(f);
        Log.d(str2, str.concat(sb.toString()));
    }

    public static void m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        KgdLogUtil.i(str2, sb.toString());
    }
}
