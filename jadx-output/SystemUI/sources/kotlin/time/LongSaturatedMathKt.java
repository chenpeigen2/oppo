package kotlin.time;

import kotlin.time.Duration;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LongSaturatedMathKt {
    public static final long infinityOfSign(long j) {
        return j < 0 ? Duration.Companion.m11110getNEG_INFINITEUwyO8pc$kotlin_stdlib() : Duration.Companion.m11109getINFINITEUwyO8pc();
    }

    /* renamed from: saturatingAdd-NuflL3o, reason: not valid java name */
    public static final long m11119saturatingAddNuflL3o(long j, DurationUnit durationUnit, long j2) {
        long jDurationOfMillis;
        long jM11104toLongimpl = Duration.m11104toLongimpl(j2, durationUnit);
        if (((j - 1) | 1) == Long.MAX_VALUE) {
            if (!Duration.m11090isInfiniteimpl(j2) || (j ^ jM11104toLongimpl) >= 0) {
                return j;
            }
            Path$$ExternalSyntheticBUOutline0.m("Summing infinities of different signs");
            return 0L;
        }
        if (((jM11104toLongimpl - 1) | 1) != Long.MAX_VALUE) {
            long j3 = j + jM11104toLongimpl;
            return ((jM11104toLongimpl ^ j3) & (j ^ j3)) < 0 ? j < 0 ? Long.MIN_VALUE : Long.MAX_VALUE : j3;
        }
        if (Duration.m11089isInNanosimpl(j2)) {
            jDurationOfMillis = DurationKt.durationOfNanos((j2 >> 1) / 2);
        } else if (Duration.m11090isInfiniteimpl(j2)) {
            jDurationOfMillis = Duration.m11095timesUwyO8pc(Integer.signum(2), j2);
        } else {
            long j4 = j2 >> 1;
            long j5 = j4 / 2;
            jDurationOfMillis = (-4611686018426L > j5 || j5 >= 4611686018427L) ? DurationKt.durationOfMillis(j5) : DurationKt.durationOfNanos((j5 * 1000000) + (((j4 - (j5 * 2)) * 1000000) / 2));
        }
        long jM11104toLongimpl2 = Duration.m11104toLongimpl(jDurationOfMillis, durationUnit);
        return (1 | (jM11104toLongimpl2 - 1)) == Long.MAX_VALUE ? jM11104toLongimpl2 : m11119saturatingAddNuflL3o(m11119saturatingAddNuflL3o(j, durationUnit, jDurationOfMillis), durationUnit, Duration.m11093minusLRDsOJo(j2, jDurationOfMillis));
    }

    public static final long saturatingDiff(long j, long j2, DurationUnit durationUnit) {
        return (1 | (j2 - 1)) == Long.MAX_VALUE ? Duration.m11108unaryMinusUwyO8pc(infinityOfSign(j2)) : saturatingFiniteDiff(j, j2, durationUnit);
    }

    public static final long saturatingFiniteDiff(long j, long j2, DurationUnit durationUnit) {
        long j3 = j - j2;
        if (((j3 ^ j) & (~(j3 ^ j2))) >= 0) {
            return DurationKt.toDuration(j3, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return Duration.m11108unaryMinusUwyO8pc(infinityOfSign(j3));
        }
        long jConvertDurationUnit = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, durationUnit2, durationUnit);
        long j4 = (j / jConvertDurationUnit) - (j2 / jConvertDurationUnit);
        long j5 = (j % jConvertDurationUnit) - (j2 % jConvertDurationUnit);
        Duration.Companion companion = Duration.Companion;
        return Duration.m11094plusLRDsOJo(DurationKt.toDuration(j4, durationUnit2), DurationKt.toDuration(j5, durationUnit));
    }

    public static final long saturatingOriginsDiff(long j, long j2, DurationUnit durationUnit) {
        return ((j2 - 1) | 1) == Long.MAX_VALUE ? j == j2 ? Duration.Companion.m11111getZEROUwyO8pc() : Duration.m11108unaryMinusUwyO8pc(infinityOfSign(j2)) : (1 | (j - 1)) == Long.MAX_VALUE ? infinityOfSign(j) : saturatingFiniteDiff(j, j2, durationUnit);
    }
}
