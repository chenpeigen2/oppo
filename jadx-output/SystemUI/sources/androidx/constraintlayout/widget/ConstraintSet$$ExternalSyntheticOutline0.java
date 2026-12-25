package androidx.constraintlayout.widget;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class ConstraintSet$$ExternalSyntheticOutline0 {
    public static String m(int i, String str, String str2, String str3, String str4) {
        return str + str2 + str3 + i + str4;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static StringBuilder m4621m(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder m(String str, String str2, String str3, float f, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(f);
        sb.append(str4);
        return sb;
    }

    public static void m(String str, String str2, String str3, String str4) {
        Log.w(str4, str + str2 + str3);
    }

    public static void m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        Log.w(str2, sb.toString());
    }
}
