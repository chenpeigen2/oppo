package androidx.compose.ui.node;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DistanceAndFlags {
    /* renamed from: compareTo-9YPOF3E, reason: not valid java name */
    public static final int m3904compareTo9YPOF3E(long j, long j2) {
        boolean zM3907isInLayerimpl = m3907isInLayerimpl(j);
        if (zM3907isInLayerimpl != m3907isInLayerimpl(j2)) {
            return zM3907isInLayerimpl ? -1 : 1;
        }
        return (Math.min(m3905getDistanceimpl(j), m3905getDistanceimpl(j2)) >= 0.0f && m3906isInExpandedBoundsimpl(j) != m3906isInExpandedBoundsimpl(j2)) ? m3906isInExpandedBoundsimpl(j) ? -1 : 1 : (int) Math.signum(m3905getDistanceimpl(j) - m3905getDistanceimpl(j2));
    }

    /* renamed from: getDistance-impl, reason: not valid java name */
    public static final float m3905getDistanceimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: isInExpandedBounds-impl, reason: not valid java name */
    public static final boolean m3906isInExpandedBoundsimpl(long j) {
        return (j & 2) != 0;
    }

    /* renamed from: isInLayer-impl, reason: not valid java name */
    public static final boolean m3907isInLayerimpl(long j) {
        return (j & 1) != 0;
    }
}
