package kotlin.ranges;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.core.os.BundleKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.CharProgression;
import kotlin.ranges.IntProgression;
import kotlin.ranges.LongProgression;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class RangesKt___RangesKt extends RangesKt__RangesKt {
    public static final boolean byteRangeContains(ClosedRange closedRange, int i) {
        Byte byteExactOrNull = toByteExactOrNull(i);
        if (byteExactOrNull != null) {
            return closedRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static <T extends Comparable<? super T>> T coerceAtLeast(T t, T t2) {
        return t.compareTo(t2) < 0 ? t2 : t;
    }

    public static <T extends Comparable<? super T>> T coerceAtMost(T t, T t2) {
        return t.compareTo(t2) > 0 ? t2 : t;
    }

    public static long coerceIn(long j, ClosedRange closedRange) {
        if (closedRange instanceof ClosedFloatingPointRange) {
            return ((Number) coerceIn(Long.valueOf(j), (ClosedFloatingPointRange) closedRange)).longValue();
        }
        if (!closedRange.isEmpty()) {
            return j < ((Number) closedRange.getStart()).longValue() ? ((Number) closedRange.getStart()).longValue() : j > ((Number) closedRange.getEndInclusive()).longValue() ? ((Number) closedRange.getEndInclusive()).longValue() : j;
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(closedRange, "Cannot coerce value to an empty range: ");
        return 0L;
    }

    public static final boolean doubleRangeContains(ClosedRange closedRange, float f) {
        return closedRange.contains(Double.valueOf(f));
    }

    public static final LongProgression downTo(long j, byte b) {
        return LongProgression.Companion.fromClosedRange(j, b, -1L);
    }

    public static final long first(LongProgression longProgression) {
        if (!longProgression.isEmpty()) {
            return longProgression.getFirst();
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(longProgression);
        return 0L;
    }

    public static final Integer firstOrNull(IntProgression intProgression) {
        if (intProgression.isEmpty()) {
            return null;
        }
        return Integer.valueOf(intProgression.getFirst());
    }

    public static final boolean floatRangeContains(ClosedRange closedRange, double d) {
        return closedRange.contains(Float.valueOf((float) d));
    }

    public static final boolean intRangeContains(ClosedRange closedRange, long j) {
        Integer intExactOrNull = toIntExactOrNull(j);
        if (intExactOrNull != null) {
            return closedRange.contains(intExactOrNull);
        }
        return false;
    }

    public static final long last(LongProgression longProgression) {
        if (!longProgression.isEmpty()) {
            return longProgression.getLast();
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(longProgression);
        return 0L;
    }

    public static final Integer lastOrNull(IntProgression intProgression) {
        if (intProgression.isEmpty()) {
            return null;
        }
        return Integer.valueOf(intProgression.getLast());
    }

    public static final boolean longRangeContains(ClosedRange closedRange, byte b) {
        return closedRange.contains(Long.valueOf(b));
    }

    public static final char random(CharRange charRange, Random random) {
        try {
            return (char) random.nextInt(charRange.getFirst(), charRange.getLast() + 1);
        } catch (IllegalArgumentException e) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(e.getMessage());
            return (char) 0;
        }
    }

    public static final Character randomOrNull(CharRange charRange, Random random) {
        if (charRange.isEmpty()) {
            return null;
        }
        return Character.valueOf((char) random.nextInt(charRange.getFirst(), charRange.getLast() + 1));
    }

    public static IntProgression reversed(IntProgression intProgression) {
        return IntProgression.Companion.fromClosedRange(intProgression.getLast(), intProgression.getFirst(), -intProgression.getStep());
    }

    public static final boolean shortRangeContains(ClosedRange closedRange, int i) {
        Short shortExactOrNull = toShortExactOrNull(i);
        if (shortExactOrNull != null) {
            return closedRange.contains(shortExactOrNull);
        }
        return false;
    }

    public static final LongProgression step(LongProgression longProgression, long j) {
        RangesKt__RangesKt.checkStepIsPositive(j > 0, Long.valueOf(j));
        LongProgression.Companion companion = LongProgression.Companion;
        long first = longProgression.getFirst();
        long last = longProgression.getLast();
        if (longProgression.getStep() <= 0) {
            j = -j;
        }
        return companion.fromClosedRange(first, last, j);
    }

    public static final Byte toByteExactOrNull(double d) {
        if (-128.0d > d || d > 127.0d) {
            return null;
        }
        return Byte.valueOf((byte) d);
    }

    public static final Integer toIntExactOrNull(long j) {
        if (-2147483648L > j || j >= 2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j);
    }

    public static final Long toLongExactOrNull(double d) {
        if (-9.223372036854776E18d > d || d > 9.223372036854776E18d) {
            return null;
        }
        return Long.valueOf((long) d);
    }

    public static final Short toShortExactOrNull(double d) {
        if (-32768.0d > d || d > 32767.0d) {
            return null;
        }
        return Short.valueOf((short) d);
    }

    public static final CharRange until(char c, char c2) {
        return Intrinsics.compare((int) c2, 0) <= 0 ? CharRange.Companion.getEMPTY() : new CharRange(c, (char) (c2 - 1), 1);
    }

    public static final boolean doubleRangeContains(OpenEndRange openEndRange, float f) {
        return openEndRange.contains(Double.valueOf(f));
    }

    public static final boolean longRangeContains(OpenEndRange openEndRange, byte b) {
        return openEndRange.contains(Long.valueOf(b));
    }

    public static final IntProgression downTo(int i, byte b) {
        return IntProgression.Companion.fromClosedRange(i, b, -1);
    }

    public static final boolean longRangeContains(ClosedRange closedRange, int i) {
        return closedRange.contains(Long.valueOf(i));
    }

    public static final IntProgression downTo(byte b, byte b2) {
        return IntProgression.Companion.fromClosedRange(b, b2, -1);
    }

    public static final boolean longRangeContains(OpenEndRange openEndRange, int i) {
        return openEndRange.contains(Long.valueOf(i));
    }

    public static final boolean byteRangeContains(OpenEndRange openEndRange, int i) {
        Byte byteExactOrNull = toByteExactOrNull(i);
        if (byteExactOrNull != null) {
            return openEndRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static final IntProgression downTo(short s, byte b) {
        return IntProgression.Companion.fromClosedRange(s, b, -1);
    }

    public static final boolean intRangeContains(OpenEndRange openEndRange, byte b) {
        return openEndRange.contains(Integer.valueOf(b));
    }

    public static final boolean longRangeContains(ClosedRange closedRange, short s) {
        return closedRange.contains(Long.valueOf(s));
    }

    public static final boolean shortRangeContains(OpenEndRange openEndRange, byte b) {
        return openEndRange.contains(Short.valueOf(b));
    }

    public static final boolean byteRangeContains(ClosedRange closedRange, long j) {
        Byte byteExactOrNull = toByteExactOrNull(j);
        if (byteExactOrNull != null) {
            return closedRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static final CharProgression downTo(char c, char c2) {
        return CharProgression.Companion.fromClosedRange(c, c2, -1);
    }

    public static final boolean intRangeContains(ClosedRange closedRange, byte b) {
        return closedRange.contains(Integer.valueOf(b));
    }

    public static final boolean longRangeContains(OpenEndRange openEndRange, short s) {
        return openEndRange.contains(Long.valueOf(s));
    }

    public static final boolean shortRangeContains(ClosedRange closedRange, byte b) {
        return closedRange.contains(Short.valueOf(b));
    }

    public static final boolean byteRangeContains(OpenEndRange openEndRange, long j) {
        Byte byteExactOrNull = toByteExactOrNull(j);
        if (byteExactOrNull != null) {
            return openEndRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static IntProgression downTo(int i, int i2) {
        return IntProgression.Companion.fromClosedRange(i, i2, -1);
    }

    public static final boolean intRangeContains(OpenEndRange openEndRange, long j) {
        Integer intExactOrNull = toIntExactOrNull(j);
        if (intExactOrNull != null) {
            return openEndRange.contains(intExactOrNull);
        }
        return false;
    }

    public static final boolean shortRangeContains(OpenEndRange openEndRange, int i) {
        Short shortExactOrNull = toShortExactOrNull(i);
        if (shortExactOrNull != null) {
            return openEndRange.contains(shortExactOrNull);
        }
        return false;
    }

    public static final boolean byteRangeContains(ClosedRange closedRange, short s) {
        Byte byteExactOrNull = toByteExactOrNull(s);
        if (byteExactOrNull != null) {
            return closedRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static final LongProgression downTo(long j, int i) {
        return LongProgression.Companion.fromClosedRange(j, i, -1L);
    }

    public static final boolean intRangeContains(ClosedRange closedRange, short s) {
        return closedRange.contains(Integer.valueOf(s));
    }

    public static final boolean shortRangeContains(ClosedRange closedRange, long j) {
        Short shortExactOrNull = toShortExactOrNull(j);
        if (shortExactOrNull != null) {
            return closedRange.contains(shortExactOrNull);
        }
        return false;
    }

    public static final boolean byteRangeContains(OpenEndRange openEndRange, short s) {
        Byte byteExactOrNull = toByteExactOrNull(s);
        if (byteExactOrNull != null) {
            return openEndRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static final IntProgression downTo(byte b, int i) {
        return IntProgression.Companion.fromClosedRange(b, i, -1);
    }

    public static final int first(IntProgression intProgression) {
        if (!intProgression.isEmpty()) {
            return intProgression.getFirst();
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(intProgression);
        return 0;
    }

    public static final Long firstOrNull(LongProgression longProgression) {
        if (longProgression.isEmpty()) {
            return null;
        }
        return Long.valueOf(longProgression.getFirst());
    }

    public static final boolean intRangeContains(OpenEndRange openEndRange, short s) {
        return openEndRange.contains(Integer.valueOf(s));
    }

    public static final int last(IntProgression intProgression) {
        if (!intProgression.isEmpty()) {
            return intProgression.getLast();
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(intProgression);
        return 0;
    }

    public static final Long lastOrNull(LongProgression longProgression) {
        if (longProgression.isEmpty()) {
            return null;
        }
        return Long.valueOf(longProgression.getLast());
    }

    public static final boolean shortRangeContains(OpenEndRange openEndRange, long j) {
        Short shortExactOrNull = toShortExactOrNull(j);
        if (shortExactOrNull != null) {
            return openEndRange.contains(shortExactOrNull);
        }
        return false;
    }

    public static final IntProgression downTo(short s, int i) {
        return IntProgression.Companion.fromClosedRange(s, i, -1);
    }

    public static final Character firstOrNull(CharProgression charProgression) {
        if (charProgression.isEmpty()) {
            return null;
        }
        return Character.valueOf(charProgression.getFirst());
    }

    public static final Character lastOrNull(CharProgression charProgression) {
        if (charProgression.isEmpty()) {
            return null;
        }
        return Character.valueOf(charProgression.getLast());
    }

    public static final LongProgression downTo(int i, long j) {
        return LongProgression.Companion.fromClosedRange(i, j, -1L);
    }

    public static final LongProgression downTo(long j, long j2) {
        return LongProgression.Companion.fromClosedRange(j, j2, -1L);
    }

    public static final char first(CharProgression charProgression) {
        if (!charProgression.isEmpty()) {
            return charProgression.getFirst();
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(charProgression);
        return (char) 0;
    }

    public static final char last(CharProgression charProgression) {
        if (!charProgression.isEmpty()) {
            return charProgression.getLast();
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(charProgression);
        return (char) 0;
    }

    public static final LongProgression reversed(LongProgression longProgression) {
        return LongProgression.Companion.fromClosedRange(longProgression.getLast(), longProgression.getFirst(), -longProgression.getStep());
    }

    public static final Long toLongExactOrNull(float f) {
        if (-9.223372E18f > f || f > 9.223372E18f) {
            return null;
        }
        return Long.valueOf((long) f);
    }

    public static final LongProgression downTo(byte b, long j) {
        return LongProgression.Companion.fromClosedRange(b, j, -1L);
    }

    public static final CharProgression reversed(CharProgression charProgression) {
        return CharProgression.Companion.fromClosedRange(charProgression.getLast(), charProgression.getFirst(), -charProgression.getStep());
    }

    public static final LongProgression downTo(short s, long j) {
        return LongProgression.Companion.fromClosedRange(s, j, -1L);
    }

    public static final IntProgression downTo(int i, short s) {
        return IntProgression.Companion.fromClosedRange(i, s, -1);
    }

    public static final LongRange until(long j, byte b) {
        return new LongRange(j, b - 1);
    }

    public static final LongProgression downTo(long j, short s) {
        return LongProgression.Companion.fromClosedRange(j, s, -1L);
    }

    public static final Byte toByteExactOrNull(long j) {
        if (-128 > j || j >= 128) {
            return null;
        }
        return Byte.valueOf((byte) j);
    }

    public static final Integer toIntExactOrNull(double d) {
        if (-2.147483648E9d > d || d > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) d);
    }

    public static final Short toShortExactOrNull(long j) {
        if (-32768 > j || j >= 32768) {
            return null;
        }
        return Short.valueOf((short) j);
    }

    public static final IntRange until(byte b, byte b2) {
        return new IntRange(b, b2 - 1, 1);
    }

    public static final IntProgression downTo(byte b, short s) {
        return IntProgression.Companion.fromClosedRange(b, s, -1);
    }

    public static final Byte toByteExactOrNull(short s) {
        if (-128 > s || s >= 128) {
            return null;
        }
        return Byte.valueOf((byte) s);
    }

    public static final Integer toIntExactOrNull(float f) {
        if (-2.1474836E9f > f || f > 2.1474836E9f) {
            return null;
        }
        return Integer.valueOf((int) f);
    }

    public static final Short toShortExactOrNull(int i) {
        if (-32768 > i || i >= 32768) {
            return null;
        }
        return Short.valueOf((short) i);
    }

    public static final IntProgression downTo(short s, short s2) {
        return IntProgression.Companion.fromClosedRange(s, s2, -1);
    }

    public static final long random(LongRange longRange, Random random) {
        try {
            return RandomKt.nextLong(random, longRange);
        } catch (IllegalArgumentException e) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(e.getMessage());
            return 0L;
        }
    }

    public static final Byte toByteExactOrNull(int i) {
        if (-128 > i || i >= 128) {
            return null;
        }
        return Byte.valueOf((byte) i);
    }

    public static final Short toShortExactOrNull(float f) {
        if (-32768.0f > f || f > 32767.0f) {
            return null;
        }
        return Short.valueOf((short) f);
    }

    public static final IntRange until(short s, byte b) {
        return new IntRange(s, b - 1, 1);
    }

    public static final Byte toByteExactOrNull(float f) {
        if (-128.0f > f || f > 127.0f) {
            return null;
        }
        return Byte.valueOf((byte) f);
    }

    public static final int random(IntRange intRange, Random random) {
        try {
            return RandomKt.nextInt(random, intRange);
        } catch (IllegalArgumentException e) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(e.getMessage());
            return 0;
        }
    }

    public static final Long randomOrNull(LongRange longRange, Random random) {
        if (longRange.isEmpty()) {
            return null;
        }
        return Long.valueOf(RandomKt.nextLong(random, longRange));
    }

    public static final IntRange until(int i, byte b) {
        return new IntRange(i, b - 1, 1);
    }

    public static final Integer randomOrNull(IntRange intRange, Random random) {
        if (intRange.isEmpty()) {
            return null;
        }
        return Integer.valueOf(RandomKt.nextInt(random, intRange));
    }

    public static IntRange until(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return IntRange.Companion.getEMPTY();
        }
        return new IntRange(i, i2 - 1, 1);
    }

    public static final LongRange until(long j, int i) {
        return new LongRange(j, i - 1);
    }

    public static final IntRange until(byte b, int i) {
        if (i <= Integer.MIN_VALUE) {
            return IntRange.Companion.getEMPTY();
        }
        return new IntRange(b, i - 1, 1);
    }

    public static final IntRange until(short s, int i) {
        if (i <= Integer.MIN_VALUE) {
            return IntRange.Companion.getEMPTY();
        }
        return new IntRange(s, i - 1, 1);
    }

    public static final LongRange until(int i, long j) {
        if (j <= Long.MIN_VALUE) {
            return LongRange.Companion.getEMPTY();
        }
        return new LongRange(i, j - 1);
    }

    public static final LongRange until(long j, long j2) {
        if (j2 <= Long.MIN_VALUE) {
            return LongRange.Companion.getEMPTY();
        }
        return new LongRange(j, j2 - 1);
    }

    public static IntProgression step(IntProgression intProgression, int i) {
        RangesKt__RangesKt.checkStepIsPositive(i > 0, Integer.valueOf(i));
        IntProgression.Companion companion = IntProgression.Companion;
        int first = intProgression.getFirst();
        int last = intProgression.getLast();
        if (intProgression.getStep() <= 0) {
            i = -i;
        }
        return companion.fromClosedRange(first, last, i);
    }

    public static final LongRange until(byte b, long j) {
        if (j <= Long.MIN_VALUE) {
            return LongRange.Companion.getEMPTY();
        }
        return new LongRange(b, j - 1);
    }

    public static final CharProgression step(CharProgression charProgression, int i) {
        RangesKt__RangesKt.checkStepIsPositive(i > 0, Integer.valueOf(i));
        CharProgression.Companion companion = CharProgression.Companion;
        char first = charProgression.getFirst();
        char last = charProgression.getLast();
        if (charProgression.getStep() <= 0) {
            i = -i;
        }
        return companion.fromClosedRange(first, last, i);
    }

    public static final LongRange until(short s, long j) {
        if (j <= Long.MIN_VALUE) {
            return LongRange.Companion.getEMPTY();
        }
        return new LongRange(s, j - 1);
    }

    public static final IntRange until(int i, short s) {
        return new IntRange(i, s - 1, 1);
    }

    public static final LongRange until(long j, short s) {
        return new LongRange(j, s - 1);
    }

    public static final IntRange until(byte b, short s) {
        return new IntRange(b, s - 1, 1);
    }

    public static final IntRange until(short s, short s2) {
        return new IntRange(s, s2 - 1, 1);
    }

    public static int coerceIn(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long coerceIn(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbM.append(j2);
        sbM.append('.');
        throw new IllegalArgumentException(sbM.toString());
    }

    public static float coerceIn(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static double coerceIn(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static <T extends Comparable<? super T>> T coerceIn(T t, ClosedFloatingPointRange closedFloatingPointRange) {
        if (!closedFloatingPointRange.isEmpty()) {
            return (!closedFloatingPointRange.lessThanOrEquals(t, closedFloatingPointRange.getStart()) || closedFloatingPointRange.lessThanOrEquals(closedFloatingPointRange.getStart(), t)) ? (!closedFloatingPointRange.lessThanOrEquals(closedFloatingPointRange.getEndInclusive(), t) || closedFloatingPointRange.lessThanOrEquals(t, closedFloatingPointRange.getEndInclusive())) ? t : (T) closedFloatingPointRange.getEndInclusive() : (T) closedFloatingPointRange.getStart();
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(closedFloatingPointRange, "Cannot coerce value to an empty range: ");
        return null;
    }

    public static final <T extends Comparable<? super T>> T coerceIn(T t, ClosedRange closedRange) {
        if (closedRange instanceof ClosedFloatingPointRange) {
            return (T) coerceIn((Comparable) t, (ClosedFloatingPointRange) closedRange);
        }
        if (!closedRange.isEmpty()) {
            return t.compareTo(closedRange.getStart()) < 0 ? (T) closedRange.getStart() : t.compareTo(closedRange.getEndInclusive()) > 0 ? (T) closedRange.getEndInclusive() : t;
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(closedRange, "Cannot coerce value to an empty range: ");
        return null;
    }

    public static int coerceIn(int i, ClosedRange closedRange) {
        if (closedRange instanceof ClosedFloatingPointRange) {
            return ((Number) coerceIn(Integer.valueOf(i), (ClosedFloatingPointRange) closedRange)).intValue();
        }
        if (!closedRange.isEmpty()) {
            return i < ((Number) closedRange.getStart()).intValue() ? ((Number) closedRange.getStart()).intValue() : i > ((Number) closedRange.getEndInclusive()).intValue() ? ((Number) closedRange.getEndInclusive()).intValue() : i;
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(closedRange, "Cannot coerce value to an empty range: ");
        return 0;
    }

    public static final <T extends Comparable<? super T>> T coerceIn(T t, T t2, T t3) {
        if (t2 != null && t3 != null) {
            if (t2.compareTo(t3) <= 0) {
                if (t.compareTo(t2) < 0) {
                    return t2;
                }
                if (t.compareTo(t3) > 0) {
                    return t3;
                }
            } else {
                BundleKt$$ExternalSyntheticBUOutline0.m("Cannot coerce value to an empty range: maximum ", t3, " is less than minimum ", t2, 46);
                return null;
            }
        } else {
            if (t2 != null && t.compareTo(t2) < 0) {
                return t2;
            }
            if (t3 != null && t.compareTo(t3) > 0) {
                return t3;
            }
        }
        return t;
    }
}
