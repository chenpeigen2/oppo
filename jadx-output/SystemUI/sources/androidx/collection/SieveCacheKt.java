package androidx.collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SieveCacheKt {
    private static final long[] EmptyNodes = new long[0];

    public static final long createLinks(long j, int i, int i2, long[] jArr) {
        return (((j & (-4611686018427387904L)) | (i == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr[i] & 4294967295L))) << 31) | (i2 != Integer.MAX_VALUE ? (int) (jArr[i2] & 4294967295L) : Integer.MAX_VALUE);
    }

    public static final long[] getEmptyNodes() {
        return EmptyNodes;
    }

    public static /* synthetic */ void getNodeInvalidLink$annotations() {
    }

    public static /* synthetic */ void getNodeLinkMask$annotations() {
    }

    public static final long createLinks(long j, int i, int i2, int[] iArr) {
        return (((j & (-4611686018427387904L)) | (i == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[i])) << 31) | (i2 != Integer.MAX_VALUE ? iArr[i2] : Integer.MAX_VALUE);
    }
}
