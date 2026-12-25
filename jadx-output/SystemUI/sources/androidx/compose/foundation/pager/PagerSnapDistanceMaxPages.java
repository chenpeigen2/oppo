package androidx.compose.foundation.pager;

import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PagerSnapDistanceMaxPages implements PagerSnapDistance {
    public int pagesLimit;

    @Override // androidx.compose.foundation.pager.PagerSnapDistance
    public final int calculateTargetPage(int i, int i2) {
        long j = i;
        long j2 = this.pagesLimit;
        long j3 = j - j2;
        if (j3 < 0) {
            j3 = 0;
        }
        int i3 = (int) j3;
        long j4 = j + j2;
        if (j4 > 2147483647L) {
            j4 = 2147483647L;
        }
        return RangesKt___RangesKt.coerceIn(i2, i3, (int) j4);
    }

    public boolean equals(Object obj) {
        return (obj instanceof PagerSnapDistanceMaxPages) && this.pagesLimit == ((PagerSnapDistanceMaxPages) obj).pagesLimit;
    }

    public final int hashCode() {
        return Integer.hashCode(this.pagesLimit);
    }
}
