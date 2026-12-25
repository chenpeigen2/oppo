package kotlin.text;

import com.heytap.accessory.constant.FastPairConstants;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class UStringsKt {
    /* renamed from: toString-JSWoG40, reason: not valid java name */
    public static final String m11067toStringJSWoG40(long j, int i) {
        CharsKt__CharJVMKt.checkRadix(i);
        return UnsignedKt.ulongToString(j, i);
    }

    /* renamed from: toString-LxnNnR4, reason: not valid java name */
    public static final String m11068toStringLxnNnR4(byte b, int i) {
        int i2 = b & FastPairConstants.GO_INTENT_NOT_SET;
        CharsKt__CharJVMKt.checkRadix(i);
        return Integer.toString(i2, i);
    }

    /* renamed from: toString-V7xB4Y4, reason: not valid java name */
    public static final String m11069toStringV7xB4Y4(int i, int i2) {
        CharsKt__CharJVMKt.checkRadix(i2);
        return UnsignedKt.ulongToString(i & 4294967295L, i2);
    }

    /* renamed from: toString-olVBNx4, reason: not valid java name */
    public static final String m11070toStringolVBNx4(short s, int i) {
        CharsKt__CharJVMKt.checkRadix(i);
        return Integer.toString(s & 65535, i);
    }

    public static final byte toUByte(String str) {
        UByte uByteOrNull = toUByteOrNull(str);
        if (uByteOrNull != null) {
            return uByteOrNull.data;
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return (byte) 0;
    }

    public static final UByte toUByteOrNull(String str, int i) {
        UInt uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull == null) {
            return null;
        }
        int i2 = uIntOrNull.data;
        if (Integer.compareUnsigned(i2, 255) > 0) {
            return null;
        }
        return UByte.m10821boximpl((byte) i2);
    }

    public static final int toUInt(String str) {
        UInt uIntOrNull = toUIntOrNull(str);
        if (uIntOrNull != null) {
            return uIntOrNull.data;
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return 0;
    }

    public static final UInt toUIntOrNull(String str, int i) {
        int i2;
        CharsKt__CharJVMKt.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i3, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, i);
                if (Integer.compareUnsigned(i3, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i4 = i3 * i;
            int i5 = iDigit + i4;
            if (Integer.compareUnsigned(i5, i4) < 0) {
                return null;
            }
            i2++;
            i3 = i5;
        }
        return UInt.m10829boximpl(i3);
    }

    public static final long toULong(String str) {
        ULong uLongOrNull = toULongOrNull(str);
        if (uLongOrNull != null) {
            return uLongOrNull.data;
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return 0L;
    }

    public static final ULong toULongOrNull(String str, int i) {
        CharsKt__CharJVMKt.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = i;
        long j2 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j2, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, j);
                if (Long.compareUnsigned(j2, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j3 = j2 * j;
            long j4 = (iDigit & 4294967295L) + j3;
            if (Long.compareUnsigned(j4, j3) < 0) {
                return null;
            }
            i2++;
            j2 = j4;
        }
        return ULong.m10837boximpl(j2);
    }

    public static final short toUShort(String str) {
        UShort uShortOrNull = toUShortOrNull(str);
        if (uShortOrNull != null) {
            return uShortOrNull.data;
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return (short) 0;
    }

    public static final UShort toUShortOrNull(String str, int i) {
        UInt uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull == null) {
            return null;
        }
        int i2 = uIntOrNull.data;
        if (Integer.compareUnsigned(i2, 65535) > 0) {
            return null;
        }
        return UShort.m10846boximpl((short) i2);
    }

    public static final byte toUByte(String str, int i) {
        UByte uByteOrNull = toUByteOrNull(str, i);
        if (uByteOrNull != null) {
            return uByteOrNull.data;
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return (byte) 0;
    }

    public static final int toUInt(String str, int i) {
        UInt uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull != null) {
            return uIntOrNull.data;
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return 0;
    }

    public static final short toUShort(String str, int i) {
        UShort uShortOrNull = toUShortOrNull(str, i);
        if (uShortOrNull != null) {
            return uShortOrNull.data;
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return (short) 0;
    }

    public static final long toULong(String str, int i) {
        ULong uLongOrNull = toULongOrNull(str, i);
        if (uLongOrNull != null) {
            return uLongOrNull.data;
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return 0L;
    }

    public static final UByte toUByteOrNull(String str) {
        return toUByteOrNull(str, 10);
    }

    public static final UShort toUShortOrNull(String str) {
        return toUShortOrNull(str, 10);
    }

    public static final UInt toUIntOrNull(String str) {
        return toUIntOrNull(str, 10);
    }

    public static final ULong toULongOrNull(String str) {
        return toULongOrNull(str, 10);
    }
}
