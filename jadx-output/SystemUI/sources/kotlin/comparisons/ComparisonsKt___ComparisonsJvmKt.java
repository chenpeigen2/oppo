package kotlin.comparisons;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ComparisonsKt___ComparisonsJvmKt extends ComparisonsKt__ComparisonsKt {
    public static final byte maxOf(byte b, byte... bArr) {
        for (byte b2 : bArr) {
            b = (byte) Math.max((int) b, (int) b2);
        }
        return b;
    }

    public static final byte minOf(byte b, byte... bArr) {
        for (byte b2 : bArr) {
            b = (byte) Math.min((int) b, (int) b2);
        }
        return b;
    }

    public static <T extends Comparable<? super T>> T maxOf(T t, T t2, T t3) {
        return (T) maxOf(t, maxOf(t2, t3));
    }

    public static final <T extends Comparable<? super T>> T minOf(T t, T t2, T t3) {
        return (T) minOf(t, minOf(t2, t3));
    }

    public static final <T extends Comparable<? super T>> T maxOf(T t, T... tArr) {
        for (T t2 : tArr) {
            t = (T) maxOf(t, t2);
        }
        return t;
    }

    public static final <T extends Comparable<? super T>> T minOf(T t, T... tArr) {
        for (T t2 : tArr) {
            t = (T) minOf(t, t2);
        }
        return t;
    }

    public static <T extends Comparable<? super T>> T maxOf(T t, T t2) {
        return t.compareTo(t2) >= 0 ? t : t2;
    }

    public static <T extends Comparable<? super T>> T minOf(T t, T t2) {
        return t.compareTo(t2) <= 0 ? t : t2;
    }

    public static final short maxOf(short s, short... sArr) {
        for (short s2 : sArr) {
            s = (short) Math.max((int) s, (int) s2);
        }
        return s;
    }

    public static final short minOf(short s, short... sArr) {
        for (short s2 : sArr) {
            s = (short) Math.min((int) s, (int) s2);
        }
        return s;
    }

    public static int maxOf(int i, int... iArr) {
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    public static int minOf(int i, int... iArr) {
        for (int i2 : iArr) {
            i = Math.min(i, i2);
        }
        return i;
    }

    public static final long maxOf(long j, long... jArr) {
        for (long j2 : jArr) {
            j = Math.max(j, j2);
        }
        return j;
    }

    public static final long minOf(long j, long... jArr) {
        for (long j2 : jArr) {
            j = Math.min(j, j2);
        }
        return j;
    }

    public static float maxOf(float f, float... fArr) {
        for (float f2 : fArr) {
            f = Math.max(f, f2);
        }
        return f;
    }

    public static float minOf(float f, float... fArr) {
        for (float f2 : fArr) {
            f = Math.min(f, f2);
        }
        return f;
    }

    public static final double maxOf(double d, double... dArr) {
        for (double d2 : dArr) {
            d = Math.max(d, d2);
        }
        return d;
    }

    public static final double minOf(double d, double... dArr) {
        for (double d2 : dArr) {
            d = Math.min(d, d2);
        }
        return d;
    }
}
