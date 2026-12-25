package androidx.compose.ui.text;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TextRange {
    public static final Companion Companion = new Companion();
    public static final long Zero = TextRangeKt.TextRange(0, 0);
    public long packedValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        /* renamed from: getZero-d9O1mEE, reason: not valid java name */
        public final long m4221getZerod9O1mEE() {
            return TextRange.Zero;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextRange m4211boximpl(long j) {
        TextRange textRange = new TextRange();
        textRange.packedValue = j;
        VarHandle.storeStoreFence();
        return textRange;
    }

    /* renamed from: contains-5zc-tL8, reason: not valid java name */
    public static final boolean m4212contains5zctL8(long j, long j2) {
        return (m4218getMinimpl(j) <= m4218getMinimpl(j2)) & (m4217getMaximpl(j2) <= m4217getMaximpl(j));
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m4213equalsimpl(long j, Object obj) {
        return (obj instanceof TextRange) && j == ((TextRange) obj).packedValue;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4214equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: getCollapsed-impl, reason: not valid java name */
    public static final boolean m4215getCollapsedimpl(long j) {
        return ((int) (j >> 32)) == ((int) (j & 4294967295L));
    }

    /* renamed from: getLength-impl, reason: not valid java name */
    public static final int m4216getLengthimpl(long j) {
        return m4217getMaximpl(j) - m4218getMinimpl(j);
    }

    /* renamed from: getMax-impl, reason: not valid java name */
    public static final int m4217getMaximpl(long j) {
        return Math.max((int) (j >> 32), (int) (j & 4294967295L));
    }

    /* renamed from: getMin-impl, reason: not valid java name */
    public static final int m4218getMinimpl(long j) {
        return Math.min((int) (j >> 32), (int) (j & 4294967295L));
    }

    /* renamed from: getReversed-impl, reason: not valid java name */
    public static final boolean m4219getReversedimpl(long j) {
        return ((int) (j >> 32)) > ((int) (j & 4294967295L));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4220toStringimpl(long j) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        return FloatList$$ExternalSyntheticOutline0.m(sb, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        return m4213equalsimpl(this.packedValue, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m4220toStringimpl(this.packedValue);
    }
}
