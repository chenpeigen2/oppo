package androidx.appcompat.widget;

import android.content.Context;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class ListPopupWindow$$ExternalSyntheticOutline0 {
    public static String m(String str, float f, String str2, float f2, String str3) {
        return str + f + str2 + f2 + str3;
    }

    public static String m(float f, String str, String str2) {
        return str + f + str2;
    }

    public static String m(int i, String str) {
        return str + i;
    }

    public static int m(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection();
    }

    public static StringBuilder m(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static void m(int i, String str, StringBuilder sb) {
        sb.append(i);
        Log.e(str, sb.toString());
    }

    public static int m(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }
}
