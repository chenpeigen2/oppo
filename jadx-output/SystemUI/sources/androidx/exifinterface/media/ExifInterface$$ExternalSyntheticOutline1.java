package androidx.exifinterface.media;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class ExifInterface$$ExternalSyntheticOutline1 {
    public static void m(String str, int i, int i2, String str2, String str3) {
        Log.d(str3, str + i + str2 + i2);
    }

    public static void m(int i, String str, String str2) {
        Log.d(str2, str + i);
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        Log.d(str2, sb.toString());
    }
}
