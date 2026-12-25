package androidx.compose.animation.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class MonoSpline$$ExternalSyntheticOutline0 {
    public static StringBuilder m(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    public static float m(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) * f3);
    }

    public static int m(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static double m(double d, double d2, double d3, double d4) {
        return (d3 - (d * d2)) / d4;
    }
}
