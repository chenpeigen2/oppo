package kotlin.time;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Duration implements Comparable {
    public static final Companion Companion = new Companion();
    public static final long INFINITE;
    public static final long NEG_INFINITE;
    public long rawValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final double convert(double d, DurationUnit durationUnit, DurationUnit durationUnit2) {
            return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d, durationUnit, durationUnit2);
        }

        /* renamed from: getINFINITE-UwyO8pc, reason: not valid java name */
        public final long m11109getINFINITEUwyO8pc() {
            return Duration.INFINITE;
        }

        /* renamed from: getNEG_INFINITE-UwyO8pc$kotlin_stdlib, reason: not valid java name */
        public final long m11110getNEG_INFINITEUwyO8pc$kotlin_stdlib() {
            return Duration.NEG_INFINITE;
        }

        /* renamed from: getZERO-UwyO8pc, reason: not valid java name */
        public final long m11111getZEROUwyO8pc() {
            Companion companion = Duration.Companion;
            return 0L;
        }

        /* renamed from: parse-UwyO8pc, reason: not valid java name */
        public final long m11112parseUwyO8pc(String str) {
            try {
                return DurationKt.access$parseDuration(str, false);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(Bundler$$ExternalSyntheticOutline0.m("Invalid duration string format: '", str, "'."), e);
            }
        }

        /* renamed from: parseIsoString-UwyO8pc, reason: not valid java name */
        public final long m11113parseIsoStringUwyO8pc(String str) {
            try {
                return DurationKt.access$parseDuration(str, true);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(Bundler$$ExternalSyntheticOutline0.m("Invalid ISO duration string format: '", str, "'."), e);
            }
        }

        /* renamed from: parseIsoStringOrNull-FghU774, reason: not valid java name */
        public final Duration m11114parseIsoStringOrNullFghU774(String str) {
            try {
                return Duration.m11079boximpl(DurationKt.access$parseDuration(str, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* renamed from: parseOrNull-FghU774, reason: not valid java name */
        public final Duration m11115parseOrNullFghU774(String str) {
            try {
                return Duration.m11079boximpl(DurationKt.access$parseDuration(str, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    static {
        m11081constructorimpl(0L);
        INFINITE = DurationKt.durationOfMillis(4611686018427387903L);
        NEG_INFINITE = DurationKt.durationOfMillis(-4611686018427387903L);
    }

    /* renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    public static final long m11077addValuesMixedRangesUwyO8pc(long j, long j2) {
        long j3 = j2 / 1000000;
        long j4 = j + j3;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return DurationKt.durationOfMillis(RangesKt___RangesKt.coerceIn(j4, -4611686018427387903L, 4611686018427387903L));
        }
        return DurationKt.durationOfNanos((j4 * 1000000) + (j2 - (j3 * 1000000)));
    }

    /* renamed from: appendFractional-impl, reason: not valid java name */
    public static final void m11078appendFractionalimpl(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strPadStart = StringsKt__StringsKt.padStart(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strPadStart, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strPadStart, 0, i6);
            }
        }
        sb.append(str);
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Duration m11079boximpl(long j) {
        Duration duration = new Duration();
        duration.rawValue = j;
        VarHandle.storeStoreFence();
        return duration;
    }

    /* renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m11080compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.compare(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m11091isNegativeimpl(j) ? -i : i;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static void m11081constructorimpl(long j) {
        if (DurationJvmKt.getDurationAssertionsEnabled()) {
            if (m11089isInNanosimpl(j)) {
                long j2 = j >> 1;
                if (-4611686018426999999L > j2 || j2 >= 4611686018427000000L) {
                    throw new AssertionError(j2 + " ns is out of nanoseconds range");
                }
                return;
            }
            long j3 = j >> 1;
            if (-4611686018427387903L > j3 || j3 >= 4611686018427387904L) {
                throw new AssertionError(j3 + " ms is out of milliseconds range");
            }
            if (-4611686018426L > j3 || j3 >= 4611686018427L) {
                return;
            }
            throw new AssertionError(j3 + " ms is denormalized");
        }
    }

    /* renamed from: div-LRDsOJo, reason: not valid java name */
    public static final double m11082divLRDsOJo(long j, long j2) {
        DurationUnit durationUnit = (DurationUnit) ComparisonsKt___ComparisonsJvmKt.maxOf(m11088getStorageUnitimpl(j), m11088getStorageUnitimpl(j2));
        return m11101toDoubleimpl(j, durationUnit) / m11101toDoubleimpl(j2, durationUnit);
    }

    public static /* synthetic */ void getHoursComponent$annotations() {
    }

    /* renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m11083getInWholeMillisecondsimpl(long j) {
        return ((((int) j) & 1) != 1 || m11090isInfiniteimpl(j)) ? m11104toLongimpl(j, DurationUnit.MILLISECONDS) : j >> 1;
    }

    /* renamed from: getInWholeNanoseconds-impl, reason: not valid java name */
    public static final long m11084getInWholeNanosecondsimpl(long j) {
        long j2 = j >> 1;
        if (m11089isInNanosimpl(j)) {
            return j2;
        }
        if (j2 > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (j2 < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return j2 * 1000000;
    }

    public static /* synthetic */ void getMinutesComponent$annotations() {
    }

    /* renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m11085getMinutesComponentimpl(long j) {
        if (m11090isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m11104toLongimpl(j, DurationUnit.MINUTES) % 60);
    }

    public static /* synthetic */ void getNanosecondsComponent$annotations() {
    }

    /* renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m11086getNanosecondsComponentimpl(long j) {
        if (m11090isInfiniteimpl(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    public static /* synthetic */ void getSecondsComponent$annotations() {
    }

    /* renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m11087getSecondsComponentimpl(long j) {
        if (m11090isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m11104toLongimpl(j, DurationUnit.SECONDS) % 60);
    }

    /* renamed from: getStorageUnit-impl, reason: not valid java name */
    public static final DurationUnit m11088getStorageUnitimpl(long j) {
        return m11089isInNanosimpl(j) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* renamed from: isInNanos-impl, reason: not valid java name */
    public static final boolean m11089isInNanosimpl(long j) {
        return (((int) j) & 1) == 0;
    }

    /* renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m11090isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m11091isNegativeimpl(long j) {
        return j < 0;
    }

    /* renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m11092isPositiveimpl(long j) {
        return j > 0;
    }

    /* renamed from: minus-LRDsOJo, reason: not valid java name */
    public static final long m11093minusLRDsOJo(long j, long j2) {
        return m11094plusLRDsOJo(j, m11108unaryMinusUwyO8pc(j2));
    }

    /* renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m11094plusLRDsOJo(long j, long j2) {
        if (m11090isInfiniteimpl(j)) {
            if (!m11090isInfiniteimpl(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            Path$$ExternalSyntheticBUOutline0.m("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (m11090isInfiniteimpl(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? m11077addValuesMixedRangesUwyO8pc(j >> 1, j2 >> 1) : m11077addValuesMixedRangesUwyO8pc(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        return m11089isInNanosimpl(j) ? (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? DurationKt.durationOfMillis(j3 / 1000000) : DurationKt.durationOfNanos(j3) : DurationKt.durationOfMillisNormalized(j3);
    }

    /* renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m11095timesUwyO8pc(int i, long j) {
        if (m11090isInfiniteimpl(j)) {
            if (i != 0) {
                return i > 0 ? j : m11108unaryMinusUwyO8pc(j);
            }
            Path$$ExternalSyntheticBUOutline0.m("Multiplying infinite duration by zero yields an undefined result.");
            return 0L;
        }
        if (i == 0) {
            return 0L;
        }
        long j2 = j >> 1;
        long j3 = i;
        long j4 = j2 * j3;
        if (!m11089isInNanosimpl(j)) {
            if (j4 / j3 == j2) {
                return DurationKt.durationOfMillis(RangesKt___RangesKt.coerceIn(j4, new LongRange(-4611686018427387903L, 4611686018427387903L)));
            }
            return Integer.signum(i) * Long.signum(j2) > 0 ? INFINITE : NEG_INFINITE;
        }
        if (-2147483647L <= j2 && j2 < 2147483648L) {
            return DurationKt.durationOfNanos(j4);
        }
        if (j4 / j3 == j2) {
            return (-4611686018426999999L > j4 || j4 >= 4611686018427000000L) ? DurationKt.durationOfMillis(j4 / 1000000) : DurationKt.durationOfNanos(j4);
        }
        long j5 = j2 / 1000000;
        long j6 = j5 * j3;
        long j7 = (((j2 - (j5 * 1000000)) * j3) / 1000000) + j6;
        if (j6 / j3 != j5 || (j7 ^ j6) < 0) {
            return Integer.signum(i) * Long.signum(j2) > 0 ? INFINITE : NEG_INFINITE;
        }
        return DurationKt.durationOfMillis(RangesKt___RangesKt.coerceIn(j7, new LongRange(-4611686018427387903L, 4611686018427387903L)));
    }

    /* renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m11100toComponentsimpl(long j, Function5 function5) {
        return (T) function5.invoke(Long.valueOf(m11104toLongimpl(j, DurationUnit.DAYS)), Integer.valueOf(m11090isInfiniteimpl(j) ? 0 : (int) (m11104toLongimpl(j, DurationUnit.HOURS) % 24)), Integer.valueOf(m11085getMinutesComponentimpl(j)), Integer.valueOf(m11087getSecondsComponentimpl(j)), Integer.valueOf(m11086getNanosecondsComponentimpl(j)));
    }

    /* renamed from: toDouble-impl, reason: not valid java name */
    public static final double m11101toDoubleimpl(long j, DurationUnit durationUnit) {
        if (j == INFINITE) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == NEG_INFINITE) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(j >> 1, m11088getStorageUnitimpl(j), durationUnit);
    }

    /* renamed from: toInt-impl, reason: not valid java name */
    public static final int m11102toIntimpl(long j, DurationUnit durationUnit) {
        return (int) RangesKt___RangesKt.coerceIn(m11104toLongimpl(j, durationUnit), -2147483648L, 2147483647L);
    }

    /* renamed from: toIsoString-impl, reason: not valid java name */
    public static final String m11103toIsoStringimpl(long j) {
        StringBuilder sb = new StringBuilder();
        if (m11091isNegativeimpl(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long jM11108unaryMinusUwyO8pc = m11091isNegativeimpl(j) ? m11108unaryMinusUwyO8pc(j) : j;
        long jM11104toLongimpl = m11104toLongimpl(jM11108unaryMinusUwyO8pc, DurationUnit.HOURS);
        int iM11085getMinutesComponentimpl = m11085getMinutesComponentimpl(jM11108unaryMinusUwyO8pc);
        long j2 = jM11108unaryMinusUwyO8pc;
        int iM11087getSecondsComponentimpl = m11087getSecondsComponentimpl(j2);
        int iM11086getNanosecondsComponentimpl = m11086getNanosecondsComponentimpl(j2);
        if (m11090isInfiniteimpl(j)) {
            jM11104toLongimpl = 9999999999999L;
        }
        boolean z = false;
        boolean z2 = jM11104toLongimpl != 0;
        boolean z3 = (iM11087getSecondsComponentimpl == 0 && iM11086getNanosecondsComponentimpl == 0) ? false : true;
        if (iM11085getMinutesComponentimpl != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jM11104toLongimpl);
            sb.append('H');
        }
        if (z) {
            sb.append(iM11085getMinutesComponentimpl);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            m11078appendFractionalimpl(sb, iM11087getSecondsComponentimpl, iM11086getNanosecondsComponentimpl, 9, "S", true);
        }
        return sb.toString();
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m11104toLongimpl(long j, DurationUnit durationUnit) {
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(j >> 1, m11088getStorageUnitimpl(j), durationUnit);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m11105toStringimpl(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean zM11091isNegativeimpl = m11091isNegativeimpl(j);
        StringBuilder sb = new StringBuilder();
        if (zM11091isNegativeimpl) {
            sb.append('-');
        }
        if (m11091isNegativeimpl(j)) {
            j = m11108unaryMinusUwyO8pc(j);
        }
        long jM11104toLongimpl = m11104toLongimpl(j, DurationUnit.DAYS);
        int i = 0;
        int iM11104toLongimpl = m11090isInfiniteimpl(j) ? 0 : (int) (m11104toLongimpl(j, DurationUnit.HOURS) % 24);
        int iM11085getMinutesComponentimpl = m11085getMinutesComponentimpl(j);
        int iM11087getSecondsComponentimpl = m11087getSecondsComponentimpl(j);
        int iM11086getNanosecondsComponentimpl = m11086getNanosecondsComponentimpl(j);
        boolean z = jM11104toLongimpl != 0;
        boolean z2 = iM11104toLongimpl != 0;
        boolean z3 = iM11085getMinutesComponentimpl != 0;
        boolean z4 = (iM11087getSecondsComponentimpl == 0 && iM11086getNanosecondsComponentimpl == 0) ? false : true;
        if (z) {
            sb.append(jM11104toLongimpl);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM11104toLongimpl);
            sb.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM11085getMinutesComponentimpl);
            sb.append('m');
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iM11087getSecondsComponentimpl != 0 || z || z2 || z3) {
                m11078appendFractionalimpl(sb, iM11087getSecondsComponentimpl, iM11086getNanosecondsComponentimpl, 9, "s", false);
            } else if (iM11086getNanosecondsComponentimpl >= 1000000) {
                m11078appendFractionalimpl(sb, iM11086getNanosecondsComponentimpl / 1000000, iM11086getNanosecondsComponentimpl % 1000000, 6, "ms", false);
            } else if (iM11086getNanosecondsComponentimpl >= 1000) {
                m11078appendFractionalimpl(sb, iM11086getNanosecondsComponentimpl / 1000, iM11086getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb.append(iM11086getNanosecondsComponentimpl);
                sb.append("ns");
            }
            i = i4;
        }
        if (zM11091isNegativeimpl && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    /* renamed from: truncateTo-UwyO8pc$kotlin_stdlib, reason: not valid java name */
    public static final long m11107truncateToUwyO8pc$kotlin_stdlib(long j, DurationUnit durationUnit) {
        DurationUnit durationUnitM11088getStorageUnitimpl = m11088getStorageUnitimpl(j);
        if (durationUnit.compareTo(durationUnitM11088getStorageUnitimpl) <= 0 || m11090isInfiniteimpl(j)) {
            return j;
        }
        long j2 = j >> 1;
        return DurationKt.toDuration(j2 - (j2 % DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, durationUnit, durationUnitM11088getStorageUnitimpl)), durationUnitM11088getStorageUnitimpl);
    }

    /* renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m11108unaryMinusUwyO8pc(long j) {
        long j2 = ((-(j >> 1)) << 1) + (((int) j) & 1);
        m11081constructorimpl(j2);
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return m11080compareToLRDsOJo(this.rawValue, ((Duration) obj).rawValue);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Duration) && this.rawValue == ((Duration) obj).rawValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.rawValue);
    }

    public String toString() {
        return m11105toStringimpl(this.rawValue);
    }

    /* renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m11099toComponentsimpl(long j, Function4 function4) {
        return (T) function4.invoke(Long.valueOf(m11104toLongimpl(j, DurationUnit.HOURS)), Integer.valueOf(m11085getMinutesComponentimpl(j)), Integer.valueOf(m11087getSecondsComponentimpl(j)), Integer.valueOf(m11086getNanosecondsComponentimpl(j)));
    }

    /* renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m11098toComponentsimpl(long j, Function3 function3) {
        return (T) function3.invoke(Long.valueOf(m11104toLongimpl(j, DurationUnit.MINUTES)), Integer.valueOf(m11087getSecondsComponentimpl(j)), Integer.valueOf(m11086getNanosecondsComponentimpl(j)));
    }

    /* renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m11097toComponentsimpl(long j, Function2 function2) {
        return (T) function2.invoke(Long.valueOf(m11104toLongimpl(j, DurationUnit.SECONDS)), Integer.valueOf(m11086getNanosecondsComponentimpl(j)));
    }

    /* renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m11096timesUwyO8pc(long j, double d) {
        int iRoundToInt = MathKt.roundToInt(d);
        if (iRoundToInt == d) {
            return m11095timesUwyO8pc(iRoundToInt, j);
        }
        DurationUnit durationUnitM11088getStorageUnitimpl = m11088getStorageUnitimpl(j);
        return DurationKt.toDuration(m11101toDoubleimpl(j, durationUnitM11088getStorageUnitimpl) * d, durationUnitM11088getStorageUnitimpl);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static final String m11106toStringimpl(long j, DurationUnit durationUnit, int i) {
        if (i >= 0) {
            double dM11101toDoubleimpl = m11101toDoubleimpl(j, durationUnit);
            if (Double.isInfinite(dM11101toDoubleimpl)) {
                return String.valueOf(dM11101toDoubleimpl);
            }
            StringBuilder sb = new StringBuilder();
            if (i > 12) {
                i = 12;
            }
            sb.append(DurationJvmKt.formatToExactDecimals(dM11101toDoubleimpl, i));
            sb.append(DurationUnitKt__DurationUnitKt.shortName(durationUnit));
            return sb.toString();
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "decimals must be not negative, but was "));
        return null;
    }
}
