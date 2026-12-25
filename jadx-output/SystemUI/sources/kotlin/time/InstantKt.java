package kotlin.time;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.InstantParseResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class InstantKt {
    private static final int[] POWERS_OF_TEN = {1, 10, 100, 1000, StageCoordinatorExt.MIRAGE_ID_BASE, 100000, 1000000, 10000000, 100000000, 1000000000};
    private static final int[] asciiDigitPositionsInIsoStringAfterYear = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    private static final int[] colonsInIsoOffsetString = {3, 6};
    private static final int[] asciiDigitsInIsoOffsetString = {1, 2, 4, 5, 7, 8};

    public static final String access$formatIso(Instant instant) {
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        UnboundLocalDateTime unboundLocalDateTimeFromInstant = UnboundLocalDateTime.Companion.fromInstant(instant);
        int year = unboundLocalDateTimeFromInstant.getYear();
        int i = 0;
        if (Math.abs(year) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (year >= 0) {
                sb2.append(year + StageCoordinatorExt.MIRAGE_ID_BASE);
                sb2.deleteCharAt(0);
            } else {
                sb2.append(year - StageCoordinatorExt.MIRAGE_ID_BASE);
                sb2.deleteCharAt(1);
            }
            sb.append((CharSequence) sb2);
        } else {
            if (year >= 10000) {
                sb.append('+');
            }
            sb.append(year);
        }
        sb.append('-');
        formatIso$lambda$13$appendTwoDigits(sb, sb, unboundLocalDateTimeFromInstant.getMonth());
        sb.append('-');
        formatIso$lambda$13$appendTwoDigits(sb, sb, unboundLocalDateTimeFromInstant.getDay());
        sb.append('T');
        formatIso$lambda$13$appendTwoDigits(sb, sb, unboundLocalDateTimeFromInstant.getHour());
        sb.append(':');
        formatIso$lambda$13$appendTwoDigits(sb, sb, unboundLocalDateTimeFromInstant.getMinute());
        sb.append(':');
        formatIso$lambda$13$appendTwoDigits(sb, sb, unboundLocalDateTimeFromInstant.getSecond());
        if (unboundLocalDateTimeFromInstant.getNanosecond() != 0) {
            sb.append('.');
            while (true) {
                int nanosecond = unboundLocalDateTimeFromInstant.getNanosecond();
                iArr = POWERS_OF_TEN;
                int i2 = i + 1;
                if (nanosecond % iArr[i2] != 0) {
                    break;
                }
                i = i2;
            }
            int i3 = i - (i % 3);
            sb.append(String.valueOf((unboundLocalDateTimeFromInstant.getNanosecond() / iArr[i3]) + iArr[9 - i3]).substring(1));
        }
        sb.append('Z');
        return sb.toString();
    }

    public static final InstantParseResult access$parseIso(CharSequence charSequence) {
        int i;
        int i2;
        int i3;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() == 0) {
            return new InstantParseResult.Failure("An empty string is not a valid Instant", charSequence);
        }
        final int i4 = 0;
        char cCharAt3 = charSequence.charAt(0);
        final int i5 = 1;
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i = 1;
        } else {
            i = 0;
            cCharAt3 = ' ';
        }
        int iCharAt = 0;
        int i6 = i;
        while (i6 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i6)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i6) - '0');
            i6++;
        }
        int i7 = i6 - i;
        if (i7 > 10) {
            return parseIso$parseFailure(charSequence, "Expected at most 10 digits for the year number, got " + i7 + " digits");
        }
        if (i7 == 10 && Intrinsics.compare((int) charSequence.charAt(i), 50) >= 0) {
            return parseIso$parseFailure(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i7 + " digits");
        }
        final int i8 = 4;
        if (i7 < 4) {
            return parseIso$parseFailure(charSequence, "The year number must be padded to 4 digits, got " + i7 + " digits");
        }
        if (cCharAt3 == '+' && i7 == 4) {
            return parseIso$parseFailure(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if (cCharAt3 == ' ' && i7 != 4) {
            return parseIso$parseFailure(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i9 = iCharAt;
        int i10 = i6 + 16;
        if (charSequence.length() < i10) {
            return parseIso$parseFailure(charSequence, "The input string is too short");
        }
        InstantParseResult.Failure iso$expect = parseIso$expect(charSequence, "'-'", i6, new Function1() { // from class: kotlin.time.InstantKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Character ch = (Character) obj;
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 1:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 2:
                        char cCharValue = ch.charValue();
                        if (cCharValue != 'T' && cCharValue != 't') {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return Boolean.valueOf(ch.charValue() == ':');
                    case 4:
                        return Boolean.valueOf(ch.charValue() == ':');
                    default:
                        char cCharValue2 = ch.charValue();
                        return Boolean.valueOf('0' <= cCharValue2 && cCharValue2 < ':');
                }
            }
        });
        if (iso$expect != null) {
            return iso$expect;
        }
        InstantParseResult.Failure iso$expect2 = parseIso$expect(charSequence, "'-'", i6 + 3, new Function1() { // from class: kotlin.time.InstantKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Character ch = (Character) obj;
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 1:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 2:
                        char cCharValue = ch.charValue();
                        if (cCharValue != 'T' && cCharValue != 't') {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return Boolean.valueOf(ch.charValue() == ':');
                    case 4:
                        return Boolean.valueOf(ch.charValue() == ':');
                    default:
                        char cCharValue2 = ch.charValue();
                        return Boolean.valueOf('0' <= cCharValue2 && cCharValue2 < ':');
                }
            }
        });
        if (iso$expect2 != null) {
            return iso$expect2;
        }
        final int i11 = 2;
        InstantParseResult.Failure iso$expect3 = parseIso$expect(charSequence, "'T' or 't'", i6 + 6, new Function1() { // from class: kotlin.time.InstantKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Character ch = (Character) obj;
                switch (i11) {
                    case 0:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 1:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 2:
                        char cCharValue = ch.charValue();
                        if (cCharValue != 'T' && cCharValue != 't') {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return Boolean.valueOf(ch.charValue() == ':');
                    case 4:
                        return Boolean.valueOf(ch.charValue() == ':');
                    default:
                        char cCharValue2 = ch.charValue();
                        return Boolean.valueOf('0' <= cCharValue2 && cCharValue2 < ':');
                }
            }
        });
        if (iso$expect3 != null) {
            return iso$expect3;
        }
        final int i12 = 3;
        InstantParseResult.Failure iso$expect4 = parseIso$expect(charSequence, "':'", i6 + 9, new Function1() { // from class: kotlin.time.InstantKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Character ch = (Character) obj;
                switch (i12) {
                    case 0:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 1:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 2:
                        char cCharValue = ch.charValue();
                        if (cCharValue != 'T' && cCharValue != 't') {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return Boolean.valueOf(ch.charValue() == ':');
                    case 4:
                        return Boolean.valueOf(ch.charValue() == ':');
                    default:
                        char cCharValue2 = ch.charValue();
                        return Boolean.valueOf('0' <= cCharValue2 && cCharValue2 < ':');
                }
            }
        });
        if (iso$expect4 != null) {
            return iso$expect4;
        }
        InstantParseResult.Failure iso$expect5 = parseIso$expect(charSequence, "':'", i6 + 12, new Function1() { // from class: kotlin.time.InstantKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Character ch = (Character) obj;
                switch (i8) {
                    case 0:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 1:
                        return Boolean.valueOf(ch.charValue() == '-');
                    case 2:
                        char cCharValue = ch.charValue();
                        if (cCharValue != 'T' && cCharValue != 't') {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return Boolean.valueOf(ch.charValue() == ':');
                    case 4:
                        return Boolean.valueOf(ch.charValue() == ':');
                    default:
                        char cCharValue2 = ch.charValue();
                        return Boolean.valueOf('0' <= cCharValue2 && cCharValue2 < ':');
                }
            }
        });
        if (iso$expect5 != null) {
            return iso$expect5;
        }
        for (int i13 : asciiDigitPositionsInIsoStringAfterYear) {
            final int i14 = 5;
            InstantParseResult.Failure iso$expect6 = parseIso$expect(charSequence, "an ASCII digit", i6 + i13, new Function1() { // from class: kotlin.time.InstantKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Character ch = (Character) obj;
                    switch (i14) {
                        case 0:
                            return Boolean.valueOf(ch.charValue() == '-');
                        case 1:
                            return Boolean.valueOf(ch.charValue() == '-');
                        case 2:
                            char cCharValue = ch.charValue();
                            if (cCharValue != 'T' && cCharValue != 't') {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        case 3:
                            return Boolean.valueOf(ch.charValue() == ':');
                        case 4:
                            return Boolean.valueOf(ch.charValue() == ':');
                        default:
                            char cCharValue2 = ch.charValue();
                            return Boolean.valueOf('0' <= cCharValue2 && cCharValue2 < ':');
                    }
                }
            });
            if (iso$expect6 != null) {
                return iso$expect6;
            }
        }
        int iso$twoDigitNumber = parseIso$twoDigitNumber(i6 + 1, charSequence);
        int iso$twoDigitNumber2 = parseIso$twoDigitNumber(i6 + 4, charSequence);
        int iso$twoDigitNumber3 = parseIso$twoDigitNumber(i6 + 7, charSequence);
        int iso$twoDigitNumber4 = parseIso$twoDigitNumber(i6 + 10, charSequence);
        int iso$twoDigitNumber5 = parseIso$twoDigitNumber(i6 + 13, charSequence);
        int i15 = i6 + 15;
        if (charSequence.charAt(i15) == '.') {
            i15 = i10;
            int iCharAt2 = 0;
            while (i15 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i15)) && cCharAt < ':') {
                iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i15) - '0');
                i15++;
            }
            int i16 = i15 - i10;
            if (1 > i16 || i16 >= 10) {
                return parseIso$parseFailure(charSequence, "1..9 digits are supported for the fraction of the second, got " + i16 + " digits");
            }
            i2 = iCharAt2 * POWERS_OF_TEN[9 - i16];
        } else {
            i2 = 0;
        }
        if (i15 >= charSequence.length()) {
            return parseIso$parseFailure(charSequence, "The UTC offset at the end of the string is missing");
        }
        char cCharAt4 = charSequence.charAt(i15);
        if (cCharAt4 == '+' || cCharAt4 == '-') {
            int length = charSequence.length() - i15;
            if (length > 9) {
                return parseIso$parseFailure(charSequence, "The UTC offset string \"" + truncateForErrorMessage(16, charSequence.subSequence(i15, charSequence.length()).toString()) + "\" is too long");
            }
            if (length % 3 != 0) {
                return parseIso$parseFailure(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i15, charSequence.length()).toString() + '\"');
            }
            for (int i17 : colonsInIsoOffsetString) {
                int i18 = i15 + i17;
                if (i18 >= charSequence.length()) {
                    break;
                }
                if (charSequence.charAt(i18) != ':') {
                    StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i18, "Expected ':' at index ", ", got '");
                    sbM.append(charSequence.charAt(i18));
                    sbM.append('\'');
                    return parseIso$parseFailure(charSequence, sbM.toString());
                }
            }
            int[] iArr = asciiDigitsInIsoOffsetString;
            int length2 = iArr.length;
            int i19 = 0;
            while (i19 < length2) {
                int i20 = iArr[i19] + i15;
                if (i20 >= charSequence.length()) {
                    break;
                }
                char cCharAt5 = charSequence.charAt(i20);
                int[] iArr2 = iArr;
                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                    StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(i20, "Expected an ASCII digit at index ", ", got '");
                    sbM2.append(charSequence.charAt(i20));
                    sbM2.append('\'');
                    return parseIso$parseFailure(charSequence, sbM2.toString());
                }
                i19++;
                iArr = iArr2;
            }
            int iso$twoDigitNumber6 = parseIso$twoDigitNumber(i15 + 1, charSequence);
            int iso$twoDigitNumber7 = length > 3 ? parseIso$twoDigitNumber(i15 + 4, charSequence) : 0;
            int iso$twoDigitNumber8 = length > 6 ? parseIso$twoDigitNumber(i15 + 7, charSequence) : 0;
            if (iso$twoDigitNumber7 > 59) {
                return parseIso$parseFailure(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iso$twoDigitNumber7);
            }
            if (iso$twoDigitNumber8 > 59) {
                return parseIso$parseFailure(charSequence, "Expected offset-second-of-minute in 0..59, got " + iso$twoDigitNumber8);
            }
            if (iso$twoDigitNumber6 > 17 && (iso$twoDigitNumber6 != 18 || iso$twoDigitNumber7 != 0 || iso$twoDigitNumber8 != 0)) {
                return parseIso$parseFailure(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i15, charSequence.length()).toString());
            }
            i3 = (cCharAt4 == '-' ? -1 : 1) * ((iso$twoDigitNumber7 * 60) + (iso$twoDigitNumber6 * 3600) + iso$twoDigitNumber8);
        } else {
            if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                return parseIso$parseFailure(charSequence, "Expected the UTC offset at position " + i15 + ", got '" + cCharAt4 + '\'');
            }
            int i21 = i15 + 1;
            if (charSequence.length() != i21) {
                return parseIso$parseFailure(charSequence, "Extra text after the instant at position " + i21);
            }
            i3 = 0;
        }
        if (1 > iso$twoDigitNumber || iso$twoDigitNumber >= 13) {
            return parseIso$parseFailure(charSequence, "Expected a month number in 1..12, got " + iso$twoDigitNumber);
        }
        if (1 <= iso$twoDigitNumber2) {
            if (iso$twoDigitNumber2 <= (iso$twoDigitNumber != 2 ? (iso$twoDigitNumber == 4 || iso$twoDigitNumber == 6 || iso$twoDigitNumber == 9 || iso$twoDigitNumber == 11) ? 30 : 31 : isLeapYear(i9) ? 29 : 28)) {
                if (iso$twoDigitNumber3 > 23) {
                    return parseIso$parseFailure(charSequence, "Expected hour in 0..23, got " + iso$twoDigitNumber3);
                }
                if (iso$twoDigitNumber4 > 59) {
                    return parseIso$parseFailure(charSequence, "Expected minute-of-hour in 0..59, got " + iso$twoDigitNumber4);
                }
                if (iso$twoDigitNumber5 > 59) {
                    return parseIso$parseFailure(charSequence, "Expected second-of-minute in 0..59, got " + iso$twoDigitNumber5);
                }
                UnboundLocalDateTime unboundLocalDateTime = new UnboundLocalDateTime(i9, iso$twoDigitNumber, iso$twoDigitNumber2, iso$twoDigitNumber3, iso$twoDigitNumber4, iso$twoDigitNumber5, i2);
                long year = unboundLocalDateTime.getYear();
                long j = 365 * year;
                long month = (year >= 0 ? ((year + 399) / 400) + (((3 + year) / 4) - ((99 + year) / 100)) + j : j - ((year / (-400)) + ((year / (-4)) - (year / (-100))))) + (((unboundLocalDateTime.getMonth() * 367) - 362) / 12) + (unboundLocalDateTime.getDay() - 1);
                if (unboundLocalDateTime.getMonth() > 2) {
                    month = !isLeapYear(unboundLocalDateTime.getYear()) ? month - 2 : (-1) + month;
                }
                long second = (((month - 719528) * 86400) + (unboundLocalDateTime.getSecond() + ((unboundLocalDateTime.getMinute() * 60) + (unboundLocalDateTime.getHour() * 3600)))) - i3;
                int nanosecond = unboundLocalDateTime.getNanosecond();
                InstantParseResult.Success success = new InstantParseResult.Success();
                success.epochSeconds = second;
                success.nanosecondsOfSecond = nanosecond;
                VarHandle.storeStoreFence();
                return success;
            }
        }
        StringBuilder sbM3 = FloatList$$ExternalSyntheticOutline0.m("Expected a valid day-of-month for month ", iso$twoDigitNumber, i9, " of year ", ", got ");
        sbM3.append(iso$twoDigitNumber2);
        return parseIso$parseFailure(charSequence, sbM3.toString());
    }

    public static final void formatIso$lambda$13$appendTwoDigits(Appendable appendable, StringBuilder sb, int i) {
        if (i < 10) {
            ((StringBuilder) appendable).append('0');
        }
        sb.append(i);
    }

    public static final boolean isLeapYear(int i) {
        if ((i & 3) == 0) {
            return i % 100 != 0 || i % 400 == 0;
        }
        return false;
    }

    public static final InstantParseResult.Failure parseIso$expect(CharSequence charSequence, String str, int i, Function1 function1) {
        char cCharAt = charSequence.charAt(i);
        if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return parseIso$parseFailure(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i);
    }

    public static final InstantParseResult.Failure parseIso$parseFailure(CharSequence charSequence, String str) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " when parsing an Instant from \"");
        sbM16m.append(truncateForErrorMessage(64, charSequence));
        sbM16m.append('\"');
        return new InstantParseResult.Failure(sbM16m.toString(), charSequence);
    }

    public static final int parseIso$twoDigitNumber(int i, CharSequence charSequence) {
        return (charSequence.charAt(i + 1) - '0') + ((charSequence.charAt(i) - '0') * 10);
    }

    public static final String truncateForErrorMessage(int i, CharSequence charSequence) {
        if (charSequence.length() <= i) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i).toString() + "...";
    }
}
