package androidx.compose.material3.carousel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Arrangement {
    public static final Companion Companion = new Companion();
    public final int largeCount;
    public final float largeSize;
    public final int mediumCount;
    public final float mediumSize;
    public final int priority;
    public final int smallCount;
    public final float smallSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00db A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final androidx.compose.material3.carousel.Arrangement findLowestCostArrangement(float r23, float r24, float r25, float r26, float r27, int[] r28, float r29, int[] r30, float r31, int[] r32) {
            /*
                Method dump skipped, instructions count: 264
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.Arrangement.Companion.findLowestCostArrangement(float, float, float, float, float, int[], float, int[], float, int[]):androidx.compose.material3.carousel.Arrangement");
        }
    }

    public Arrangement(float f, float f2, float f3, int i, int i2, int i3, int i4) {
        this.priority = i;
        this.smallSize = f;
        this.smallCount = i2;
        this.mediumSize = f2;
        this.mediumCount = i3;
        this.largeSize = f3;
        this.largeCount = i4;
    }

    public static final float access$cost(Arrangement arrangement, float f) {
        float f2 = arrangement.smallSize;
        float f3 = arrangement.largeSize;
        int i = arrangement.smallCount;
        int i2 = arrangement.largeCount;
        if (i2 > 0 && i > 0 && arrangement.mediumCount > 0) {
            float f4 = arrangement.mediumSize;
            if (f3 <= f4 || f4 <= f2) {
                return Float.MAX_VALUE;
            }
        } else if (i2 > 0 && i > 0 && f3 <= f2) {
            return Float.MAX_VALUE;
        }
        return Math.abs(f - f3) * arrangement.priority;
    }

    public final int getLargeCount() {
        return this.largeCount;
    }

    public final float getLargeSize() {
        return this.largeSize;
    }

    public final int getMediumCount() {
        return this.mediumCount;
    }

    public final float getMediumSize() {
        return this.mediumSize;
    }

    public final int getSmallCount() {
        return this.smallCount;
    }

    public final float getSmallSize() {
        return this.smallSize;
    }
}
