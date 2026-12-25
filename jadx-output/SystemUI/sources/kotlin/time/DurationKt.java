package kotlin.time;

import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import kotlin.time.Duration;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class DurationKt {
    public static final long access$parseDuration(String str, boolean z) {
        DurationUnit durationUnit;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int length = str.length();
        if (length == 0) {
            Path$$ExternalSyntheticBUOutline0.m("The string is empty");
            return 0L;
        }
        Duration.Companion companion = Duration.Companion;
        long jM11111getZEROUwyO8pc = companion.m11111getZEROUwyO8pc();
        char cCharAt4 = str.charAt(0);
        boolean z2 = true;
        int i = (cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0;
        boolean z3 = i > 0;
        boolean z4 = z3 && StringsKt__StringsKt.startsWith((CharSequence) str, '-', false);
        if (length <= i) {
            Path$$ExternalSyntheticBUOutline0.m("No components");
            return 0L;
        }
        int i2 = 6;
        char c = '.';
        char c2 = ':';
        char c3 = '0';
        if (str.charAt(i) == 'P') {
            int i3 = i + 1;
            if (i3 == length) {
                Path$$ExternalSyntheticBUOutline0.m$1();
                return 0L;
            }
            boolean z5 = false;
            DurationUnit durationUnit2 = null;
            while (i3 < length) {
                if (str.charAt(i3) != 'T') {
                    int i4 = i3;
                    while (i4 < str.length() && (('0' <= (cCharAt3 = str.charAt(i4)) && cCharAt3 < ':') || StringsKt__StringsKt.contains((CharSequence) "+-.", cCharAt3, false))) {
                        i4++;
                    }
                    String strSubstring = str.substring(i3, i4);
                    if (strSubstring.length() == 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1();
                        return 0L;
                    }
                    int length2 = strSubstring.length() + i3;
                    if (length2 < 0 || length2 >= str.length()) {
                        Path$$ExternalSyntheticBUOutline0.m("Missing unit for value ".concat(strSubstring));
                        return 0L;
                    }
                    char cCharAt5 = str.charAt(length2);
                    int i5 = length2 + 1;
                    DurationUnit durationUnitDurationUnitByIsoChar = DurationUnitKt__DurationUnitKt.durationUnitByIsoChar(cCharAt5, z5);
                    if (durationUnit2 != null && durationUnit2.compareTo(durationUnitDurationUnitByIsoChar) <= 0) {
                        Path$$ExternalSyntheticBUOutline0.m("Unexpected order of duration components");
                        return 0L;
                    }
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, c, 0, false, i2);
                    jM11111getZEROUwyO8pc = (durationUnitDurationUnitByIsoChar != DurationUnit.SECONDS || iIndexOf$default <= 0) ? Duration.m11094plusLRDsOJo(jM11111getZEROUwyO8pc, toDuration(parseOverLongIsoComponent(strSubstring), durationUnitDurationUnitByIsoChar)) : Duration.m11094plusLRDsOJo(Duration.m11094plusLRDsOJo(jM11111getZEROUwyO8pc, toDuration(parseOverLongIsoComponent(strSubstring.substring(0, iIndexOf$default)), durationUnitDurationUnitByIsoChar)), toDuration(Double.parseDouble(strSubstring.substring(iIndexOf$default)), durationUnitDurationUnitByIsoChar));
                    durationUnit2 = durationUnitDurationUnitByIsoChar;
                    i3 = i5;
                    i2 = 6;
                    c = '.';
                    z2 = true;
                } else {
                    if (z5 || (i3 = i3 + 1) == length) {
                        Path$$ExternalSyntheticBUOutline0.m$1();
                        return 0L;
                    }
                    z5 = z2;
                }
            }
        } else {
            if (z) {
                Path$$ExternalSyntheticBUOutline0.m$1();
                return 0L;
            }
            if (StringsKt__StringsJVMKt.regionMatches(str, i, "Infinity", 0, Math.max(length - i, 8), true)) {
                jM11111getZEROUwyO8pc = companion.m11109getINFINITEUwyO8pc();
            } else {
                boolean z6 = !z3;
                if (z3 && str.charAt(i) == '(' && StringsKt___StringsKt.last(str) == ')') {
                    i++;
                    length--;
                    if (i == length) {
                        Path$$ExternalSyntheticBUOutline0.m("No components");
                        return 0L;
                    }
                    durationUnit = null;
                    z6 = true;
                } else {
                    durationUnit = null;
                }
                boolean z7 = false;
                while (i < length) {
                    if (z7 && z6) {
                        while (i < str.length() && str.charAt(i) == ' ') {
                            i++;
                        }
                    }
                    int i6 = i;
                    while (i6 < str.length() && ((c3 <= (cCharAt2 = str.charAt(i6)) && cCharAt2 < c2) || cCharAt2 == '.')) {
                        i6++;
                    }
                    String strSubstring2 = str.substring(i, i6);
                    if (strSubstring2.length() == 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1();
                        return 0L;
                    }
                    int length3 = strSubstring2.length() + i;
                    int i7 = length3;
                    while (i7 < str.length() && 'a' <= (cCharAt = str.charAt(i7)) && cCharAt < '{') {
                        i7++;
                    }
                    String strSubstring3 = str.substring(length3, i7);
                    int length4 = length3 + strSubstring3.length();
                    DurationUnit durationUnitDurationUnitByShortName = DurationUnitKt__DurationUnitKt.durationUnitByShortName(strSubstring3);
                    if (durationUnit != null && durationUnit.compareTo(durationUnitDurationUnitByShortName) <= 0) {
                        Path$$ExternalSyntheticBUOutline0.m("Unexpected order of duration components");
                        return 0L;
                    }
                    int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring2, '.', 0, false, 6);
                    if (iIndexOf$default2 > 0) {
                        jM11111getZEROUwyO8pc = Duration.m11094plusLRDsOJo(Duration.m11094plusLRDsOJo(jM11111getZEROUwyO8pc, toDuration(Long.parseLong(strSubstring2.substring(0, iIndexOf$default2)), durationUnitDurationUnitByShortName)), toDuration(Double.parseDouble(strSubstring2.substring(iIndexOf$default2)), durationUnitDurationUnitByShortName));
                        if (length4 < length) {
                            Path$$ExternalSyntheticBUOutline0.m("Fractional component must be last");
                            return 0L;
                        }
                    } else {
                        jM11111getZEROUwyO8pc = Duration.m11094plusLRDsOJo(jM11111getZEROUwyO8pc, toDuration(Long.parseLong(strSubstring2), durationUnitDurationUnitByShortName));
                    }
                    durationUnit = durationUnitDurationUnitByShortName;
                    i = length4;
                    z7 = true;
                    c2 = ':';
                    c3 = '0';
                }
            }
        }
        return z4 ? Duration.m11108unaryMinusUwyO8pc(jM11111getZEROUwyO8pc) : jM11111getZEROUwyO8pc;
    }

    public static final long durationOfMillis(long j) {
        long j2 = (j << 1) + 1;
        Duration.m11081constructorimpl(j2);
        return j2;
    }

    public static final long durationOfMillisNormalized(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? durationOfMillis(RangesKt___RangesKt.coerceIn(j, -4611686018427387903L, 4611686018427387903L)) : durationOfNanos(j * 1000000);
    }

    public static final long durationOfNanos(long j) {
        long j2 = j << 1;
        Duration.m11081constructorimpl(j2);
        return j2;
    }

    public static final long parseOverLongIsoComponent(String str) {
        char cCharAt;
        int length = str.length();
        int i = (length <= 0 || !StringsKt__StringsKt.contains((CharSequence) "+-", str.charAt(0), false)) ? 0 : 1;
        if (length - i > 16) {
            int i2 = i;
            while (true) {
                if (i < length) {
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 == '0') {
                        if (i2 == i) {
                            i2++;
                        }
                    } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                        break;
                    }
                    i++;
                } else if (length - i2 > 16) {
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
            }
        }
        return (!StringsKt__StringsJVMKt.startsWith(str, "+", false) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(StringsKt___StringsKt.drop(str, 1));
    }

    public static final long toDuration(double d, DurationUnit durationUnit) {
        double dConvertDurationUnit = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d, durationUnit, DurationUnit.NANOSECONDS);
        if (Double.isNaN(dConvertDurationUnit)) {
            Path$$ExternalSyntheticBUOutline0.m("Duration value cannot be NaN.");
            return 0L;
        }
        long jRoundToLong = MathKt.roundToLong(dConvertDurationUnit);
        return (-4611686018426999999L > jRoundToLong || jRoundToLong >= 4611686018427000000L) ? durationOfMillisNormalized(MathKt.roundToLong(DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d, durationUnit, DurationUnit.MILLISECONDS))) : durationOfNanos(jRoundToLong);
    }

    public static final long toDuration(long j, DurationUnit durationUnit) {
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        long jConvertDurationUnitOverflow = DurationUnitKt__DurationUnitJvmKt.convertDurationUnitOverflow(4611686018426999999L, durationUnit2, durationUnit);
        if ((-jConvertDurationUnitOverflow) <= j && j <= jConvertDurationUnitOverflow) {
            return durationOfNanos(DurationUnitKt__DurationUnitJvmKt.convertDurationUnitOverflow(j, durationUnit, durationUnit2));
        }
        return durationOfMillis(RangesKt___RangesKt.coerceIn(DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(j, durationUnit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }

    public static final long toDuration(int i, DurationUnit durationUnit) {
        if (durationUnit.compareTo(DurationUnit.SECONDS) <= 0) {
            return durationOfNanos(DurationUnitKt__DurationUnitJvmKt.convertDurationUnitOverflow(i, durationUnit, DurationUnit.NANOSECONDS));
        }
        return toDuration(i, durationUnit);
    }
}
