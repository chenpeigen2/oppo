package androidx.fragment.app;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class Fragment$5$$ExternalSyntheticOutline0 {
    public static String m(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String m(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String m(StringBuilder sb, int i, int i2, String str) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    public static void m(int i, String str, StringBuilder sb) {
        sb.append(i);
        Log.d(str, sb.toString());
    }

    public static void m(String str, String str2, String str3) {
        Log.d(str3, str + str2);
    }
}
