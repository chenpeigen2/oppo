package kotlin;

import kotlin.text.CharsKt__CharJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class UnsignedKt {
    public static final double ulongToDouble(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final String ulongToString(long j, int i) {
        if (j >= 0) {
            CharsKt__CharJVMKt.checkRadix(i);
            return Long.toString(j, i);
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        CharsKt__CharJVMKt.checkRadix(i);
        sb.append(Long.toString(j3, i));
        CharsKt__CharJVMKt.checkRadix(i);
        sb.append(Long.toString(j4, i));
        return sb.toString();
    }
}
