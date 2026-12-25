package okio.internal;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.heytap.accessory.bean.BtDirectAdvertiseSetting;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Base64;
import okio.Buffer;
import okio.Path$$ExternalSyntheticBUOutline0;
import okio.SegmentedByteString;
import okio._JvmPlatformKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: okio.internal.-ByteString, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class ByteString {
    private static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Code restructure failed: missing block: B:176:0x01a1, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int access$codePointIndexToCharIndex(byte[] r17) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ByteString.access$codePointIndexToCharIndex(byte[]):int");
    }

    public static final int access$decodeHexDigit(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        ByteString$$ExternalSyntheticBUOutline0.m(c, "Unexpected hex digit: ");
        return 0;
    }

    public static final String commonBase64(okio.ByteString byteString) {
        return Base64.encodeBase64(byteString.getData$external__okio__android_common__okio_lib(), Base64.BASE64);
    }

    public static final String commonBase64Url(okio.ByteString byteString) {
        return Base64.encodeBase64(byteString.getData$external__okio__android_common__okio_lib(), Base64.getBASE64_URL_SAFE());
    }

    public static final int commonCompareTo(okio.ByteString byteString, okio.ByteString byteString2) {
        int size$external__okio__android_common__okio_lib = byteString.getSize$external__okio__android_common__okio_lib();
        int size$external__okio__android_common__okio_lib2 = byteString2.getSize$external__okio__android_common__okio_lib();
        int iMin = Math.min(size$external__okio__android_common__okio_lib, size$external__okio__android_common__okio_lib2);
        for (int i = 0; i < iMin; i++) {
            int iInternalGet$external__okio__android_common__okio_lib = byteString.internalGet$external__okio__android_common__okio_lib(i) & FastPairConstants.GO_INTENT_NOT_SET;
            int iInternalGet$external__okio__android_common__okio_lib2 = byteString2.internalGet$external__okio__android_common__okio_lib(i) & FastPairConstants.GO_INTENT_NOT_SET;
            if (iInternalGet$external__okio__android_common__okio_lib != iInternalGet$external__okio__android_common__okio_lib2) {
                return iInternalGet$external__okio__android_common__okio_lib < iInternalGet$external__okio__android_common__okio_lib2 ? -1 : 1;
            }
        }
        if (size$external__okio__android_common__okio_lib == size$external__okio__android_common__okio_lib2) {
            return 0;
        }
        return size$external__okio__android_common__okio_lib < size$external__okio__android_common__okio_lib2 ? -1 : 1;
    }

    public static final void commonCopyInto(okio.ByteString byteString, int i, byte[] bArr, int i2, int i3) {
        ArraysKt___ArraysJvmKt.copyInto(byteString.getData$external__okio__android_common__okio_lib(), bArr, i2, i, i3 + i);
    }

    public static final okio.ByteString commonDecodeBase64(String str) {
        byte[] bArrDecodeBase64ToArray = Base64.decodeBase64ToArray(str);
        if (bArrDecodeBase64ToArray != null) {
            return new okio.ByteString(bArrDecodeBase64ToArray);
        }
        return null;
    }

    public static final okio.ByteString commonDecodeHex(String str) {
        if (str.length() % 2 != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) "Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (access$decodeHexDigit(str.charAt(i2 + 1)) + (access$decodeHexDigit(str.charAt(i2)) << 4));
        }
        return new okio.ByteString(bArr);
    }

    public static final okio.ByteString commonEncodeUtf8(String str) {
        okio.ByteString byteString = new okio.ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
        byteString.setUtf8$external__okio__android_common__okio_lib(str);
        return byteString;
    }

    public static final boolean commonEndsWith(okio.ByteString byteString, okio.ByteString byteString2) {
        return byteString.rangeEquals(byteString.getSize$external__okio__android_common__okio_lib() - byteString2.getSize$external__okio__android_common__okio_lib(), byteString2, 0, byteString2.getSize$external__okio__android_common__okio_lib());
    }

    public static final boolean commonEquals(okio.ByteString byteString, Object obj) {
        if (obj == byteString) {
            return true;
        }
        if (obj instanceof okio.ByteString) {
            okio.ByteString byteString2 = (okio.ByteString) obj;
            if (byteString2.getSize$external__okio__android_common__okio_lib() == byteString.getData$external__okio__android_common__okio_lib().length && byteString2.rangeEquals(0, byteString.getData$external__okio__android_common__okio_lib(), 0, byteString.getData$external__okio__android_common__okio_lib().length)) {
                return true;
            }
        }
        return false;
    }

    public static final byte commonGetByte(okio.ByteString byteString, int i) {
        return byteString.getData$external__okio__android_common__okio_lib()[i];
    }

    public static final int commonGetSize(okio.ByteString byteString) {
        return byteString.getData$external__okio__android_common__okio_lib().length;
    }

    public static final int commonHashCode(okio.ByteString byteString) {
        int hashCode$external__okio__android_common__okio_lib = byteString.getHashCode$external__okio__android_common__okio_lib();
        if (hashCode$external__okio__android_common__okio_lib != 0) {
            return hashCode$external__okio__android_common__okio_lib;
        }
        int iHashCode = Arrays.hashCode(byteString.getData$external__okio__android_common__okio_lib());
        byteString.setHashCode$external__okio__android_common__okio_lib(iHashCode);
        return iHashCode;
    }

    public static final String commonHex(okio.ByteString byteString) {
        char[] cArr = new char[byteString.getData$external__okio__android_common__okio_lib().length * 2];
        int i = 0;
        for (byte b : byteString.getData$external__okio__android_common__okio_lib()) {
            int i2 = i + 1;
            cArr[i] = getHEX_DIGIT_CHARS()[(b >> 4) & 15];
            i += 2;
            cArr[i2] = getHEX_DIGIT_CHARS()[b & FastPairConstants.GO_INTENT_MAX];
        }
        return StringsKt__StringsJVMKt.concatToString(cArr);
    }

    public static final int commonIndexOf(okio.ByteString byteString, byte[] bArr, int i) {
        int length = byteString.getData$external__okio__android_common__okio_lib().length - bArr.length;
        int iMax = Math.max(i, 0);
        if (iMax > length) {
            return -1;
        }
        while (!SegmentedByteString.arrayRangeEquals(byteString.getData$external__okio__android_common__okio_lib(), iMax, bArr, 0, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public static final byte[] commonInternalArray(okio.ByteString byteString) {
        return byteString.getData$external__okio__android_common__okio_lib();
    }

    public static final int commonLastIndexOf(okio.ByteString byteString, byte[] bArr, int i) {
        for (int iMin = Math.min(SegmentedByteString.resolveDefaultParameter(byteString, i), byteString.getData$external__okio__android_common__okio_lib().length - bArr.length); -1 < iMin; iMin--) {
            if (SegmentedByteString.arrayRangeEquals(byteString.getData$external__okio__android_common__okio_lib(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public static final okio.ByteString commonOf(byte[] bArr) {
        return new okio.ByteString(Arrays.copyOf(bArr, bArr.length));
    }

    public static final boolean commonRangeEquals(okio.ByteString byteString, int i, byte[] bArr, int i2, int i3) {
        return i >= 0 && i <= byteString.getData$external__okio__android_common__okio_lib().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && SegmentedByteString.arrayRangeEquals(byteString.getData$external__okio__android_common__okio_lib(), i, bArr, i2, i3);
    }

    public static final boolean commonStartsWith(okio.ByteString byteString, okio.ByteString byteString2) {
        return byteString.rangeEquals(0, byteString2, 0, byteString2.getSize$external__okio__android_common__okio_lib());
    }

    public static final okio.ByteString commonSubstring(okio.ByteString byteString, int i, int i2) {
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(byteString, i2);
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m("beginIndex < 0");
            return null;
        }
        if (iResolveDefaultParameter > byteString.getData$external__okio__android_common__okio_lib().length) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(byteString.getData$external__okio__android_common__okio_lib().length, "endIndex > length(", ")"));
            return null;
        }
        if (iResolveDefaultParameter - i >= 0) {
            return (i == 0 && iResolveDefaultParameter == byteString.getData$external__okio__android_common__okio_lib().length) ? byteString : new okio.ByteString(ArraysKt___ArraysJvmKt.copyOfRange(byteString.getData$external__okio__android_common__okio_lib(), i, iResolveDefaultParameter));
        }
        Path$$ExternalSyntheticBUOutline0.m("endIndex < beginIndex");
        return null;
    }

    public static final okio.ByteString commonToAsciiLowercase(okio.ByteString byteString) {
        for (int i = 0; i < byteString.getData$external__okio__android_common__okio_lib().length; i++) {
            byte b = byteString.getData$external__okio__android_common__okio_lib()[i];
            if (b >= 65 && b <= 90) {
                byte[] data$external__okio__android_common__okio_lib = byteString.getData$external__okio__android_common__okio_lib();
                byte[] bArrCopyOf = Arrays.copyOf(data$external__okio__android_common__okio_lib, data$external__okio__android_common__okio_lib.length);
                bArrCopyOf[i] = (byte) (b + BtDirectAdvertiseSetting.FLAG_DEVICE_STATE);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + BtDirectAdvertiseSetting.FLAG_DEVICE_STATE);
                    }
                }
                return new okio.ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    public static final okio.ByteString commonToAsciiUppercase(okio.ByteString byteString) {
        for (int i = 0; i < byteString.getData$external__okio__android_common__okio_lib().length; i++) {
            byte b = byteString.getData$external__okio__android_common__okio_lib()[i];
            if (b >= 97 && b <= 122) {
                byte[] data$external__okio__android_common__okio_lib = byteString.getData$external__okio__android_common__okio_lib();
                byte[] bArrCopyOf = Arrays.copyOf(data$external__okio__android_common__okio_lib, data$external__okio__android_common__okio_lib.length);
                bArrCopyOf[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArrCopyOf[i2] = (byte) (b2 - 32);
                    }
                }
                return new okio.ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    public static final byte[] commonToByteArray(okio.ByteString byteString) {
        byte[] data$external__okio__android_common__okio_lib = byteString.getData$external__okio__android_common__okio_lib();
        return Arrays.copyOf(data$external__okio__android_common__okio_lib, data$external__okio__android_common__okio_lib.length);
    }

    public static final okio.ByteString commonToByteString(byte[] bArr, int i, int i2) {
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(bArr, i2);
        SegmentedByteString.checkOffsetAndCount(bArr.length, i, iResolveDefaultParameter);
        return new okio.ByteString(ArraysKt___ArraysJvmKt.copyOfRange(bArr, i, iResolveDefaultParameter + i));
    }

    public static final String commonToString(okio.ByteString byteString) {
        if (byteString.getData$external__okio__android_common__okio_lib().length == 0) {
            return "[size=0]";
        }
        int iAccess$codePointIndexToCharIndex = access$codePointIndexToCharIndex(byteString.getData$external__okio__android_common__okio_lib());
        if (iAccess$codePointIndexToCharIndex != -1) {
            String strUtf8 = byteString.utf8();
            String strReplace = StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(strUtf8.substring(0, iAccess$codePointIndexToCharIndex), "\\", "\\\\", false), OplusKeyguardSimInputViewController.LINE_BREAKS, "\\n", false), "\r", "\\r", false);
            return iAccess$codePointIndexToCharIndex < strUtf8.length() ? MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(byteString.getData$external__okio__android_common__okio_lib().length, "[size=", " text=", strReplace, "…]") : Bundler$$ExternalSyntheticOutline0.m("[text=", strReplace, "]");
        }
        if (byteString.getData$external__okio__android_common__okio_lib().length <= 64) {
            return Bundler$$ExternalSyntheticOutline0.m("[hex=", byteString.hex(), "]");
        }
        int length = byteString.getData$external__okio__android_common__okio_lib().length;
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(byteString, 64);
        if (iResolveDefaultParameter > byteString.getData$external__okio__android_common__okio_lib().length) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(byteString.getData$external__okio__android_common__okio_lib().length, "endIndex > length(", ")"));
            return null;
        }
        if (iResolveDefaultParameter < 0) {
            Path$$ExternalSyntheticBUOutline0.m("endIndex < beginIndex");
            return null;
        }
        if (iResolveDefaultParameter != byteString.getData$external__okio__android_common__okio_lib().length) {
            byteString = new okio.ByteString(ArraysKt___ArraysJvmKt.copyOfRange(byteString.getData$external__okio__android_common__okio_lib(), 0, iResolveDefaultParameter));
        }
        return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(length, "[size=", " hex=", byteString.hex(), "…]");
    }

    public static final String commonUtf8(okio.ByteString byteString) {
        String utf8$external__okio__android_common__okio_lib = byteString.getUtf8$external__okio__android_common__okio_lib();
        if (utf8$external__okio__android_common__okio_lib != null) {
            return utf8$external__okio__android_common__okio_lib;
        }
        String utf8String = _JvmPlatformKt.toUtf8String(byteString.internalArray$external__okio__android_common__okio_lib());
        byteString.setUtf8$external__okio__android_common__okio_lib(utf8String);
        return utf8String;
    }

    public static final void commonWrite(okio.ByteString byteString, Buffer buffer, int i, int i2) {
        buffer.write(byteString.getData$external__okio__android_common__okio_lib(), i, i2);
    }

    public static final char[] getHEX_DIGIT_CHARS() {
        return HEX_DIGIT_CHARS;
    }

    public static final boolean commonStartsWith(okio.ByteString byteString, byte[] bArr) {
        return byteString.rangeEquals(0, bArr, 0, bArr.length);
    }

    public static final boolean commonEndsWith(okio.ByteString byteString, byte[] bArr) {
        return byteString.rangeEquals(byteString.getSize$external__okio__android_common__okio_lib() - bArr.length, bArr, 0, bArr.length);
    }

    public static final boolean commonRangeEquals(okio.ByteString byteString, int i, okio.ByteString byteString2, int i2, int i3) {
        return byteString2.rangeEquals(i2, byteString.getData$external__okio__android_common__okio_lib(), i, i3);
    }

    public static final int commonLastIndexOf(okio.ByteString byteString, okio.ByteString byteString2, int i) {
        return byteString.lastIndexOf(byteString2.internalArray$external__okio__android_common__okio_lib(), i);
    }
}
