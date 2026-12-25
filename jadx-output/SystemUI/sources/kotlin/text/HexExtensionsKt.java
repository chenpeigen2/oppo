package kotlin.text;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.ULong;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.text.HexFormat;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class HexExtensionsKt {
    private static final int[] BYTE_TO_LOWER_CASE_HEX_DIGITS;
    private static final int[] BYTE_TO_UPPER_CASE_HEX_DIGITS;
    private static final int[] HEX_DIGITS_TO_DECIMAL;
    private static final long[] HEX_DIGITS_TO_LONG_DECIMAL;
    private static final String LOWER_CASE_HEX_DIGITS = "0123456789abcdef";
    private static final String UPPER_CASE_HEX_DIGITS = "0123456789ABCDEF";

    static {
        int[] iArr = new int[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = LOWER_CASE_HEX_DIGITS.charAt(i2 & 15) | (LOWER_CASE_HEX_DIGITS.charAt(i2 >> 4) << '\b');
        }
        BYTE_TO_LOWER_CASE_HEX_DIGITS = iArr;
        int[] iArr2 = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = UPPER_CASE_HEX_DIGITS.charAt(i3 & 15) | (UPPER_CASE_HEX_DIGITS.charAt(i3 >> 4) << '\b');
        }
        BYTE_TO_UPPER_CASE_HEX_DIGITS = iArr2;
        int[] iArr3 = new int[256];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < LOWER_CASE_HEX_DIGITS.length()) {
            iArr3[LOWER_CASE_HEX_DIGITS.charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < UPPER_CASE_HEX_DIGITS.length()) {
            iArr3[UPPER_CASE_HEX_DIGITS.charAt(i7)] = i8;
            i7++;
            i8++;
        }
        HEX_DIGITS_TO_DECIMAL = iArr3;
        long[] jArr = new long[256];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < LOWER_CASE_HEX_DIGITS.length()) {
            jArr[LOWER_CASE_HEX_DIGITS.charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < UPPER_CASE_HEX_DIGITS.length()) {
            jArr[UPPER_CASE_HEX_DIGITS.charAt(i)] = i12;
            i++;
            i12++;
        }
        HEX_DIGITS_TO_LONG_DECIMAL = jArr;
    }

    public static final long charsPerSet(int i, int i2, long j) {
        if (i <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return 0L;
        }
        long j2 = i;
        return ((j2 - 1) * i2) + (j * j2);
    }

    public static final int checkFormatLength(long j) {
        if (0 <= j && j <= 2147483647L) {
            return (int) j;
        }
        Regex$$ExternalSyntheticBUOutline0.m(ULong.m10839toStringimpl(j), "The resulting string length is too big: ");
        return 0;
    }

    public static final void checkNumberOfDigits(int i, int i2, int i3, String str) {
        int i4 = i2 - i;
        if (i4 < 1) {
            throwInvalidNumberOfDigits(i, i2, str, 1, "at least");
            throw null;
        }
        if (i4 > i3) {
            int i5 = (i4 + i) - i3;
            while (i < i5) {
                if (str.charAt(i) != '0') {
                    StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Expected the hexadecimal digit '0' at index ", ", but was '");
                    sbM.append(str.charAt(i));
                    sbM.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(sbM.toString());
                }
                i++;
            }
        }
    }

    public static final void checkPrefixSuffixNumberOfDigits(String str, int i, int i2, String str2, String str3, boolean z, int i3) {
        if ((i2 - i) - str2.length() <= str3.length()) {
            String strSubstring = str.substring(i, i2);
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Expected a hexadecimal number with prefix \"", str2, "\" and suffix \"", str3, "\", but was ");
            sbM.append(strSubstring);
            throw new NumberFormatException(sbM.toString());
        }
        if (str2.length() != 0) {
            int length = str2.length();
            for (int i4 = 0; i4 < length; i4++) {
                if (!CharsKt__CharKt.equals(str2.charAt(i4), str.charAt(i + i4), z)) {
                    throwNotContainedAt(str, i, i2, str2, "prefix");
                    throw null;
                }
            }
            i += str2.length();
        }
        int length2 = i2 - str3.length();
        if (str3.length() != 0) {
            int length3 = str3.length();
            for (int i5 = 0; i5 < length3; i5++) {
                if (!CharsKt__CharKt.equals(str3.charAt(i5), str.charAt(length2 + i5), z)) {
                    throwNotContainedAt(str, length2, i2, str3, "suffix");
                    throw null;
                }
            }
        }
        checkNumberOfDigits(i, length2, i3, str);
    }

    public static final int formatByteAt(byte[] bArr, int i, int[] iArr, char[] cArr, int i2) {
        int i3 = iArr[bArr[i] & FastPairConstants.GO_INTENT_NOT_SET];
        cArr[i2] = (char) (i3 >> 8);
        cArr[i2 + 1] = (char) (i3 & 255);
        return i2 + 2;
    }

    public static final int[] getBYTE_TO_LOWER_CASE_HEX_DIGITS() {
        return BYTE_TO_LOWER_CASE_HEX_DIGITS;
    }

    public static final byte hexToByte(String str, HexFormat hexFormat) {
        return (byte) hexToIntImpl(str, 0, str.length(), hexFormat, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x041e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v10 */
    /* JADX WARN: Type inference failed for: r33v11 */
    /* JADX WARN: Type inference failed for: r33v2, types: [byte[], java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v6 */
    /* JADX WARN: Type inference failed for: r33v8 */
    /* JADX WARN: Type inference failed for: r33v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final byte[] hexToByteArray(java.lang.String r32, kotlin.text.HexFormat r33) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.HexExtensionsKt.hexToByteArray(java.lang.String, kotlin.text.HexFormat):byte[]");
    }

    public static final int hexToInt(String str, HexFormat hexFormat) {
        return hexToInt(str, 0, str.length(), hexFormat);
    }

    public static final int hexToIntImpl(String str, int i, int i2, HexFormat hexFormat, int i3) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = str.length();
        companion.getClass();
        AbstractList.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, length);
        HexFormat.NumberHexFormat number = hexFormat.getNumber();
        if (number.isDigitsOnly) {
            checkNumberOfDigits(i, i2, i3, str);
            return parseInt(i, i2, str);
        }
        String prefix = number.getPrefix();
        String suffix = number.getSuffix();
        checkPrefixSuffixNumberOfDigits(str, i, i2, prefix, suffix, number.getIgnoreCase$kotlin_stdlib(), i3);
        return parseInt(prefix.length() + i, i2 - suffix.length(), str);
    }

    public static final long hexToLong(String str, int i, int i2, HexFormat hexFormat) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = str.length();
        companion.getClass();
        AbstractList.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, length);
        HexFormat.NumberHexFormat number = hexFormat.getNumber();
        if (number.isDigitsOnly) {
            checkNumberOfDigits(i, i2, 16, str);
            return parseLong(i, i2, str);
        }
        String prefix = number.getPrefix();
        String suffix = number.getSuffix();
        checkPrefixSuffixNumberOfDigits(str, i, i2, prefix, suffix, number.getIgnoreCase$kotlin_stdlib(), 16);
        return parseLong(prefix.length() + i, i2 - suffix.length(), str);
    }

    public static final short hexToShort(String str, HexFormat hexFormat) {
        return (short) hexToIntImpl(str, 0, str.length(), hexFormat, 4);
    }

    public static final byte parseByteAt(int i, String str) {
        int[] iArr;
        int i2;
        int i3;
        char cCharAt = str.charAt(i);
        if ((cCharAt >>> '\b') != 0 || (i2 = (iArr = HEX_DIGITS_TO_DECIMAL)[cCharAt]) < 0) {
            throwInvalidDigitAt(i, str);
            throw null;
        }
        int i4 = i + 1;
        char cCharAt2 = str.charAt(i4);
        if ((cCharAt2 >>> '\b') == 0 && (i3 = iArr[cCharAt2]) >= 0) {
            return (byte) ((i2 << 4) | i3);
        }
        throwInvalidDigitAt(i4, str);
        throw null;
    }

    public static final int parseInt(int i, int i2, String str) {
        int i3;
        int i4 = 0;
        while (i < i2) {
            int i5 = i4 << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') != 0 || (i3 = HEX_DIGITS_TO_DECIMAL[cCharAt]) < 0) {
                throwInvalidDigitAt(i, str);
                throw null;
            }
            i4 = i5 | i3;
            i++;
        }
        return i4;
    }

    public static final long parseLong(int i, int i2, String str) {
        long j = 0;
        while (i < i2) {
            long j2 = j << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') == 0) {
                long j3 = HEX_DIGITS_TO_LONG_DECIMAL[cCharAt];
                if (j3 >= 0) {
                    j = j2 | j3;
                    i++;
                }
            }
            throwInvalidDigitAt(i, str);
            throw null;
        }
        return j;
    }

    public static final void throwInvalidDigitAt(int i, String str) {
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Expected a hexadecimal digit at index ", ", but was ");
        sbM.append(str.charAt(i));
        throw new NumberFormatException(sbM.toString());
    }

    public static final void throwInvalidNumberOfDigits(int i, int i2, String str, int i3, String str2) {
        throw new NumberFormatException("Expected " + str2 + ' ' + i3 + " hexadecimal digits at index " + i + ", but was \"" + str.substring(i, i2) + "\" of length " + (i2 - i));
    }

    public static final void throwNotContainedAt(String str, int i, int i2, String str2, String str3) {
        int length = str2.length() + i;
        if (length <= i2) {
            i2 = length;
        }
        String strSubstring = str.substring(i, i2);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Expected ", str3, " \"", str2, "\" at index ");
        sbM.append(i);
        sbM.append(", but was ");
        sbM.append(strSubstring);
        throw new NumberFormatException(sbM.toString());
    }

    public static final int toCharArrayIfNotEmpty(String str, char[] cArr, int i) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                str.getChars(0, str.length(), cArr, i);
            } else {
                cArr[i] = str.charAt(0);
            }
        }
        return str.length() + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String toHexString(byte[] r25, int r26, int r27, kotlin.text.HexFormat r28) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.HexExtensionsKt.toHexString(byte[], int, int, kotlin.text.HexFormat):java.lang.String");
    }

    public static final String toHexStringImpl(long j, HexFormat.NumberHexFormat numberHexFormat, String str, int i) {
        int i2 = i >> 2;
        int minLength = numberHexFormat.getMinLength();
        int i3 = minLength - i2;
        if (i3 < 0) {
            i3 = 0;
        }
        String prefix = numberHexFormat.getPrefix();
        String suffix = numberHexFormat.getSuffix();
        boolean removeLeadingZeros = numberHexFormat.getRemoveLeadingZeros();
        int iCheckFormatLength = checkFormatLength(prefix.length() + i3 + i2 + suffix.length());
        char[] cArr = new char[iCheckFormatLength];
        int charArrayIfNotEmpty = toCharArrayIfNotEmpty(prefix, cArr, 0);
        if (i3 > 0) {
            int i4 = i3 + charArrayIfNotEmpty;
            ArraysKt___ArraysJvmKt.fill(cArr, str.charAt(0), charArrayIfNotEmpty, i4);
            charArrayIfNotEmpty = i4;
        }
        int i5 = i;
        for (int i6 = 0; i6 < i2; i6++) {
            i5 -= 4;
            int i7 = (int) ((j >> i5) & 15);
            removeLeadingZeros = removeLeadingZeros && i7 == 0 && (i5 >> 2) >= minLength;
            if (!removeLeadingZeros) {
                cArr[charArrayIfNotEmpty] = str.charAt(i7);
                charArrayIfNotEmpty++;
            }
        }
        int charArrayIfNotEmpty2 = toCharArrayIfNotEmpty(suffix, cArr, charArrayIfNotEmpty);
        return charArrayIfNotEmpty2 == iCheckFormatLength ? StringsKt__StringsJVMKt.concatToString(cArr) : StringsKt__StringsJVMKt.concatToString$default(cArr, 0, charArrayIfNotEmpty2, 1);
    }

    public static final long wholeElementsPerSet(int i, long j, long j2) {
        if (j <= 0 || j2 <= 0) {
            return 0L;
        }
        long j3 = i;
        return (j + j3) / (j2 + j3);
    }

    public static final int hexToInt(String str, int i, int i2, HexFormat hexFormat) {
        return hexToIntImpl(str, i, i2, hexFormat, 8);
    }

    public static final long hexToLong(String str, HexFormat hexFormat) {
        return hexToLong(str, 0, str.length(), hexFormat);
    }

    public static final String toHexString(byte[] bArr, HexFormat hexFormat) {
        return toHexString(bArr, 0, bArr.length, hexFormat);
    }

    public static final String toHexString(byte b, HexFormat hexFormat) {
        String str = hexFormat.getUpperCase() ? UPPER_CASE_HEX_DIGITS : LOWER_CASE_HEX_DIGITS;
        HexFormat.NumberHexFormat number = hexFormat.getNumber();
        if (number.isDigitsOnlyAndNoPadding) {
            char[] cArr = {str.charAt((b >> 4) & 15), str.charAt(b & FastPairConstants.GO_INTENT_MAX)};
            if (number.getRemoveLeadingZeros()) {
                int iNumberOfLeadingZeros = (Integer.numberOfLeadingZeros(b & FastPairConstants.GO_INTENT_NOT_SET) - 24) >> 2;
                return StringsKt__StringsJVMKt.concatToString$default(cArr, iNumberOfLeadingZeros <= 1 ? iNumberOfLeadingZeros : 1, 0, 2);
            }
            return StringsKt__StringsJVMKt.concatToString(cArr);
        }
        return toHexStringImpl(b, number, str, 8);
    }

    public static final String toHexString(short s, HexFormat hexFormat) {
        String str = hexFormat.getUpperCase() ? UPPER_CASE_HEX_DIGITS : LOWER_CASE_HEX_DIGITS;
        HexFormat.NumberHexFormat number = hexFormat.getNumber();
        if (number.isDigitsOnlyAndNoPadding) {
            char[] cArr = {str.charAt((s >> 12) & 15), str.charAt((s >> 8) & 15), str.charAt((s >> 4) & 15), str.charAt(s & 15)};
            if (number.getRemoveLeadingZeros()) {
                int iNumberOfLeadingZeros = (Integer.numberOfLeadingZeros(s & 65535) - 16) >> 2;
                return StringsKt__StringsJVMKt.concatToString$default(cArr, iNumberOfLeadingZeros <= 3 ? iNumberOfLeadingZeros : 3, 0, 2);
            }
            return StringsKt__StringsJVMKt.concatToString(cArr);
        }
        return toHexStringImpl(s, number, str, 16);
    }

    public static final String toHexString(int i, HexFormat hexFormat) {
        String str = hexFormat.getUpperCase() ? UPPER_CASE_HEX_DIGITS : LOWER_CASE_HEX_DIGITS;
        HexFormat.NumberHexFormat number = hexFormat.getNumber();
        if (number.isDigitsOnlyAndNoPadding) {
            char[] cArr = {str.charAt((i >> 28) & 15), str.charAt((i >> 24) & 15), str.charAt((i >> 20) & 15), str.charAt((i >> 16) & 15), str.charAt((i >> 12) & 15), str.charAt((i >> 8) & 15), str.charAt((i >> 4) & 15), str.charAt(i & 15)};
            if (number.getRemoveLeadingZeros()) {
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i) >> 2;
                return StringsKt__StringsJVMKt.concatToString$default(cArr, iNumberOfLeadingZeros <= 7 ? iNumberOfLeadingZeros : 7, 0, 2);
            }
            return StringsKt__StringsJVMKt.concatToString(cArr);
        }
        return toHexStringImpl(i, number, str, 32);
    }

    public static final String toHexString(long j, HexFormat hexFormat) {
        String str = hexFormat.getUpperCase() ? UPPER_CASE_HEX_DIGITS : LOWER_CASE_HEX_DIGITS;
        HexFormat.NumberHexFormat number = hexFormat.getNumber();
        if (number.isDigitsOnlyAndNoPadding) {
            char[] cArr = {str.charAt((int) ((j >> 60) & 15)), str.charAt((int) ((j >> 56) & 15)), str.charAt((int) ((j >> 52) & 15)), str.charAt((int) ((j >> 48) & 15)), str.charAt((int) ((j >> 44) & 15)), str.charAt((int) ((j >> 40) & 15)), str.charAt((int) ((j >> 36) & 15)), str.charAt((int) ((j >> 32) & 15)), str.charAt((int) ((j >> 28) & 15)), str.charAt((int) ((j >> 24) & 15)), str.charAt((int) ((j >> 20) & 15)), str.charAt((int) ((j >> 16) & 15)), str.charAt((int) ((j >> 12) & 15)), str.charAt((int) ((j >> 8) & 15)), str.charAt((int) ((j >> 4) & 15)), str.charAt((int) (j & 15))};
            if (number.getRemoveLeadingZeros()) {
                int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) >> 2;
                return StringsKt__StringsJVMKt.concatToString$default(cArr, iNumberOfLeadingZeros <= 15 ? iNumberOfLeadingZeros : 15, 0, 2);
            }
            return StringsKt__StringsJVMKt.concatToString(cArr);
        }
        return toHexStringImpl(j, number, str, 64);
    }
}
