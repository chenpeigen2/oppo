package kotlin.random;

import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RandomKt {
    public static final Random Random(long j) {
        return new XorWowRandom((int) j, (int) (j >> 32));
    }

    public static final String boundsErrorMessage(Object obj, Object obj2) {
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final int nextInt(Random random, IntRange intRange) {
        if (!intRange.isEmpty()) {
            return intRange.getLast() < Integer.MAX_VALUE ? random.nextInt(intRange.getFirst(), intRange.getLast() + 1) : intRange.getFirst() > Integer.MIN_VALUE ? random.nextInt(intRange.getFirst() - 1, intRange.getLast()) + 1 : random.nextInt();
        }
        Gson$$ExternalSyntheticBUOutline0.m(intRange, "Cannot get random in empty range: ");
        return 0;
    }

    public static final long nextLong(Random random, LongRange longRange) {
        if (!longRange.isEmpty()) {
            return longRange.getLast() < Long.MAX_VALUE ? random.nextLong(longRange.getFirst(), longRange.getLast() + 1) : longRange.getFirst() > Long.MIN_VALUE ? random.nextLong(longRange.getFirst() - 1, longRange.getLast()) + 1 : random.nextLong();
        }
        Gson$$ExternalSyntheticBUOutline0.m(longRange, "Cannot get random in empty range: ");
        return 0L;
    }

    public static final Random Random(int i) {
        return new XorWowRandom(i, i >> 31);
    }
}
