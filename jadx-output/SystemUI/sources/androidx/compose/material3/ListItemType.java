package androidx.compose.material3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ListItemType implements Comparable {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getOneLine-AlXitO8, reason: not valid java name */
        public final int m1458getOneLineAlXitO8() {
            return 1;
        }

        /* renamed from: getThreeLine-AlXitO8, reason: not valid java name */
        public final int m1459getThreeLineAlXitO8() {
            return 3;
        }

        /* renamed from: getTwoLine-AlXitO8, reason: not valid java name */
        public final int m1460getTwoLineAlXitO8() {
            return 2;
        }

        /* renamed from: invoke-Z-LSjz4$material3, reason: not valid java name */
        public final int m1461invokeZLSjz4$material3(boolean z, boolean z2, boolean z3) {
            return ((z && z2) || z3) ? m1459getThreeLineAlXitO8() : (z || z2) ? m1460getTwoLineAlXitO8() : m1458getOneLineAlXitO8();
        }
    }
}
