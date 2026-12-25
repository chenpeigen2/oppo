package okio;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.heytap.accessory.bean.BtDirectAdvertiseSetting;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ByteString implements Serializable, Comparable<ByteString> {
    public static final Companion Companion = new Companion();
    public static final ByteString EMPTY = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;
    private final byte[] data;
    public transient int hashCode;
    private transient String utf8;

    public ByteString(byte[] bArr) {
        this.data = bArr;
    }

    public static final ByteString decodeBase64(String str) {
        return Companion.decodeBase64(str);
    }

    public static final ByteString decodeHex(String str) {
        return Companion.decodeHex(str);
    }

    public static final ByteString encodeString(String str, Charset charset) {
        return Companion.encodeString(str, charset);
    }

    public static final ByteString encodeUtf8(String str) {
        return Companion.encodeUtf8(str);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, ByteString byteString2) {
        return byteString.lastIndexOf(byteString2, SegmentedByteString.getDEFAULT__ByteString_size());
    }

    public static final ByteString of(ByteBuffer byteBuffer) {
        return Companion.of(byteBuffer);
    }

    public static final ByteString read(InputStream inputStream, int i) {
        return Companion.read(inputStream, i);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException, IllegalArgumentException {
        ByteString byteString = Companion.read(objectInputStream, objectInputStream.readInt());
        Field declaredField = ByteString.class.getDeclaredField("data");
        declaredField.setAccessible(true);
        declaredField.set(this, byteString.data);
    }

    public static /* synthetic */ ByteString substring$default(int i, ByteString byteString, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = SegmentedByteString.getDEFAULT__ByteString_size();
        }
        return byteString.substring(i, i2);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(this.data).asReadOnlyBuffer();
    }

    public String base64() {
        return Base64.encodeBase64(getData$external__okio__android_common__okio_lib(), Base64.BASE64);
    }

    public String base64Url() {
        return Base64.encodeBase64(getData$external__okio__android_common__okio_lib(), Base64.getBASE64_URL_SAFE());
    }

    @Override // java.lang.Comparable
    public int compareTo(ByteString byteString) {
        int size$external__okio__android_common__okio_lib = getSize$external__okio__android_common__okio_lib();
        int size$external__okio__android_common__okio_lib2 = byteString.getSize$external__okio__android_common__okio_lib();
        int iMin = Math.min(size$external__okio__android_common__okio_lib, size$external__okio__android_common__okio_lib2);
        for (int i = 0; i < iMin; i++) {
            int iInternalGet$external__okio__android_common__okio_lib = internalGet$external__okio__android_common__okio_lib(i) & FastPairConstants.GO_INTENT_NOT_SET;
            int iInternalGet$external__okio__android_common__okio_lib2 = byteString.internalGet$external__okio__android_common__okio_lib(i) & FastPairConstants.GO_INTENT_NOT_SET;
            if (iInternalGet$external__okio__android_common__okio_lib != iInternalGet$external__okio__android_common__okio_lib2) {
                return iInternalGet$external__okio__android_common__okio_lib < iInternalGet$external__okio__android_common__okio_lib2 ? -1 : 1;
            }
        }
        if (size$external__okio__android_common__okio_lib == size$external__okio__android_common__okio_lib2) {
            return 0;
        }
        return size$external__okio__android_common__okio_lib < size$external__okio__android_common__okio_lib2 ? -1 : 1;
    }

    public void copyInto(int i, byte[] bArr, int i2, int i3) {
        ArraysKt___ArraysJvmKt.copyInto(getData$external__okio__android_common__okio_lib(), bArr, i2, i, i3 + i);
    }

    public ByteString digest$external__okio__android_common__okio_lib(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.data, 0, getSize$external__okio__android_common__okio_lib());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new ByteString(bArrDigest);
    }

    public final boolean endsWith(ByteString byteString) {
        return rangeEquals(getSize$external__okio__android_common__okio_lib() - byteString.getSize$external__okio__android_common__okio_lib(), byteString, 0, byteString.getSize$external__okio__android_common__okio_lib());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.getSize$external__okio__android_common__okio_lib() == getData$external__okio__android_common__okio_lib().length && byteString.rangeEquals(0, getData$external__okio__android_common__okio_lib(), 0, getData$external__okio__android_common__okio_lib().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] getData$external__okio__android_common__okio_lib() {
        return this.data;
    }

    public final int getHashCode$external__okio__android_common__okio_lib() {
        return this.hashCode;
    }

    public int getSize$external__okio__android_common__okio_lib() {
        return getData$external__okio__android_common__okio_lib().length;
    }

    public final String getUtf8$external__okio__android_common__okio_lib() {
        return this.utf8;
    }

    public int hashCode() {
        int hashCode$external__okio__android_common__okio_lib = getHashCode$external__okio__android_common__okio_lib();
        if (hashCode$external__okio__android_common__okio_lib != 0) {
            return hashCode$external__okio__android_common__okio_lib;
        }
        int iHashCode = Arrays.hashCode(getData$external__okio__android_common__okio_lib());
        setHashCode$external__okio__android_common__okio_lib(iHashCode);
        return iHashCode;
    }

    public String hex() {
        char[] cArr = new char[getData$external__okio__android_common__okio_lib().length * 2];
        int i = 0;
        for (byte b : getData$external__okio__android_common__okio_lib()) {
            int i2 = i + 1;
            cArr[i] = okio.internal.ByteString.getHEX_DIGIT_CHARS()[(b >> 4) & 15];
            i += 2;
            cArr[i2] = okio.internal.ByteString.getHEX_DIGIT_CHARS()[b & FastPairConstants.GO_INTENT_MAX];
        }
        return StringsKt__StringsJVMKt.concatToString(cArr);
    }

    public ByteString hmac$external__okio__android_common__okio_lib(String str, ByteString byteString) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            return new ByteString(mac.doFinal(this.data));
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public ByteString hmacSha1(ByteString byteString) {
        return hmac$external__okio__android_common__okio_lib("HmacSHA1", byteString);
    }

    public ByteString hmacSha256(ByteString byteString) {
        return hmac$external__okio__android_common__okio_lib("HmacSHA256", byteString);
    }

    public ByteString hmacSha512(ByteString byteString) {
        return hmac$external__okio__android_common__okio_lib("HmacSHA512", byteString);
    }

    public int indexOf(byte[] bArr, int i) {
        int length = getData$external__okio__android_common__okio_lib().length - bArr.length;
        int iMax = Math.max(i, 0);
        if (iMax > length) {
            return -1;
        }
        while (!SegmentedByteString.arrayRangeEquals(getData$external__okio__android_common__okio_lib(), iMax, bArr, 0, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public byte[] internalArray$external__okio__android_common__okio_lib() {
        return getData$external__okio__android_common__okio_lib();
    }

    public byte internalGet$external__okio__android_common__okio_lib(int i) {
        return getData$external__okio__android_common__okio_lib()[i];
    }

    public int lastIndexOf(byte[] bArr, int i) {
        for (int iMin = Math.min(SegmentedByteString.resolveDefaultParameter(this, i), getData$external__okio__android_common__okio_lib().length - bArr.length); -1 < iMin; iMin--) {
            if (SegmentedByteString.arrayRangeEquals(getData$external__okio__android_common__okio_lib(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public final ByteString md5() {
        return digest$external__okio__android_common__okio_lib("MD5");
    }

    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        return i >= 0 && i <= getData$external__okio__android_common__okio_lib().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && SegmentedByteString.arrayRangeEquals(getData$external__okio__android_common__okio_lib(), i, bArr, i2, i3);
    }

    public final void setHashCode$external__okio__android_common__okio_lib(int i) {
        this.hashCode = i;
    }

    public final void setUtf8$external__okio__android_common__okio_lib(String str) {
        this.utf8 = str;
    }

    public final ByteString sha1() {
        return digest$external__okio__android_common__okio_lib("SHA-1");
    }

    public final ByteString sha256() {
        return digest$external__okio__android_common__okio_lib("SHA-256");
    }

    public final ByteString sha512() {
        return digest$external__okio__android_common__okio_lib("SHA-512");
    }

    public final boolean startsWith(ByteString byteString) {
        return rangeEquals(0, byteString, 0, byteString.getSize$external__okio__android_common__okio_lib());
    }

    public String string(Charset charset) {
        return new String(this.data, charset);
    }

    public ByteString substring(int i, int i2) {
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(this, i2);
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m("beginIndex < 0");
            return null;
        }
        if (iResolveDefaultParameter > getData$external__okio__android_common__okio_lib().length) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(getData$external__okio__android_common__okio_lib().length, "endIndex > length(", ")"));
            return null;
        }
        if (iResolveDefaultParameter - i >= 0) {
            return (i == 0 && iResolveDefaultParameter == getData$external__okio__android_common__okio_lib().length) ? this : new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(getData$external__okio__android_common__okio_lib(), i, iResolveDefaultParameter));
        }
        Path$$ExternalSyntheticBUOutline0.m("endIndex < beginIndex");
        return null;
    }

    public ByteString toAsciiLowercase() {
        for (int i = 0; i < getData$external__okio__android_common__okio_lib().length; i++) {
            byte b = getData$external__okio__android_common__okio_lib()[i];
            if (b >= 65 && b <= 90) {
                byte[] data$external__okio__android_common__okio_lib = getData$external__okio__android_common__okio_lib();
                byte[] bArrCopyOf = Arrays.copyOf(data$external__okio__android_common__okio_lib, data$external__okio__android_common__okio_lib.length);
                bArrCopyOf[i] = (byte) (b + BtDirectAdvertiseSetting.FLAG_DEVICE_STATE);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + BtDirectAdvertiseSetting.FLAG_DEVICE_STATE);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    public ByteString toAsciiUppercase() {
        for (int i = 0; i < getData$external__okio__android_common__okio_lib().length; i++) {
            byte b = getData$external__okio__android_common__okio_lib()[i];
            if (b >= 97 && b <= 122) {
                byte[] data$external__okio__android_common__okio_lib = getData$external__okio__android_common__okio_lib();
                byte[] bArrCopyOf = Arrays.copyOf(data$external__okio__android_common__okio_lib, data$external__okio__android_common__okio_lib.length);
                bArrCopyOf[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArrCopyOf[i2] = (byte) (b2 - 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] toByteArray() {
        byte[] data$external__okio__android_common__okio_lib = getData$external__okio__android_common__okio_lib();
        return Arrays.copyOf(data$external__okio__android_common__okio_lib, data$external__okio__android_common__okio_lib.length);
    }

    public String toString() {
        if (getData$external__okio__android_common__okio_lib().length == 0) {
            return "[size=0]";
        }
        int iAccess$codePointIndexToCharIndex = okio.internal.ByteString.access$codePointIndexToCharIndex(getData$external__okio__android_common__okio_lib());
        if (iAccess$codePointIndexToCharIndex != -1) {
            String strUtf8 = utf8();
            String strReplace = StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(strUtf8.substring(0, iAccess$codePointIndexToCharIndex), "\\", "\\\\", false), OplusKeyguardSimInputViewController.LINE_BREAKS, "\\n", false), "\r", "\\r", false);
            return iAccess$codePointIndexToCharIndex < strUtf8.length() ? MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(getData$external__okio__android_common__okio_lib().length, "[size=", " text=", strReplace, "…]") : Bundler$$ExternalSyntheticOutline0.m("[text=", strReplace, "]");
        }
        if (getData$external__okio__android_common__okio_lib().length <= 64) {
            return Bundler$$ExternalSyntheticOutline0.m("[hex=", hex(), "]");
        }
        int length = getData$external__okio__android_common__okio_lib().length;
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(this, 64);
        if (iResolveDefaultParameter > getData$external__okio__android_common__okio_lib().length) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(getData$external__okio__android_common__okio_lib().length, "endIndex > length(", ")"));
            return null;
        }
        if (iResolveDefaultParameter < 0) {
            Path$$ExternalSyntheticBUOutline0.m("endIndex < beginIndex");
            return null;
        }
        if (iResolveDefaultParameter != getData$external__okio__android_common__okio_lib().length) {
            this = new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(getData$external__okio__android_common__okio_lib(), 0, iResolveDefaultParameter));
        }
        return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(length, "[size=", " hex=", this.hex(), "…]");
    }

    public String utf8() {
        String utf8$external__okio__android_common__okio_lib = getUtf8$external__okio__android_common__okio_lib();
        if (utf8$external__okio__android_common__okio_lib != null) {
            return utf8$external__okio__android_common__okio_lib;
        }
        String utf8String = _JvmPlatformKt.toUtf8String(internalArray$external__okio__android_common__okio_lib());
        setUtf8$external__okio__android_common__okio_lib(utf8String);
        return utf8String;
    }

    public void write(OutputStream outputStream) throws IOException {
        outputStream.write(this.data);
    }

    public void write$external__okio__android_common__okio_lib(Buffer buffer, int i, int i2) {
        okio.internal.ByteString.commonWrite(this, buffer, i, i2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        @Deprecated
        /* renamed from: -deprecated_decodeBase64, reason: not valid java name */
        public final ByteString m11167deprecated_decodeBase64(String str) {
            return decodeBase64(str);
        }

        @Deprecated
        /* renamed from: -deprecated_decodeHex, reason: not valid java name */
        public final ByteString m11168deprecated_decodeHex(String str) {
            return decodeHex(str);
        }

        @Deprecated
        /* renamed from: -deprecated_encodeString, reason: not valid java name */
        public final ByteString m11169deprecated_encodeString(String str, Charset charset) {
            return encodeString(str, charset);
        }

        @Deprecated
        /* renamed from: -deprecated_encodeUtf8, reason: not valid java name */
        public final ByteString m11170deprecated_encodeUtf8(String str) {
            return encodeUtf8(str);
        }

        @Deprecated
        /* renamed from: -deprecated_of, reason: not valid java name */
        public final ByteString m11171deprecated_of(ByteBuffer byteBuffer) {
            return of(byteBuffer);
        }

        @Deprecated
        /* renamed from: -deprecated_read, reason: not valid java name */
        public final ByteString m11173deprecated_read(InputStream inputStream, int i) {
            return read(inputStream, i);
        }

        public final ByteString decodeBase64(String str) {
            byte[] bArrDecodeBase64ToArray = Base64.decodeBase64ToArray(str);
            if (bArrDecodeBase64ToArray != null) {
                return new ByteString(bArrDecodeBase64ToArray);
            }
            return null;
        }

        public final ByteString decodeHex(String str) {
            if (str.length() % 2 != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1((Object) "Unexpected hex string: ".concat(str));
                return null;
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (okio.internal.ByteString.access$decodeHexDigit(str.charAt(i2 + 1)) + (okio.internal.ByteString.access$decodeHexDigit(str.charAt(i2)) << 4));
            }
            return new ByteString(bArr);
        }

        public final ByteString encodeString(String str, Charset charset) {
            return new ByteString(str.getBytes(charset));
        }

        public final ByteString encodeUtf8(String str) {
            ByteString byteString = new ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
            byteString.setUtf8$external__okio__android_common__okio_lib(str);
            return byteString;
        }

        public final ByteString of(byte[] bArr, int i, int i2) {
            int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(bArr, i2);
            SegmentedByteString.checkOffsetAndCount(bArr.length, i, iResolveDefaultParameter);
            return new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(bArr, i, iResolveDefaultParameter + i));
        }

        public final ByteString read(InputStream inputStream, int i) throws IOException {
            if (i < 0) {
                Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "byteCount < 0: "));
                return null;
            }
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 == -1) {
                    Path$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                i2 += i3;
            }
            return new ByteString(bArr);
        }

        @Deprecated
        /* renamed from: -deprecated_of, reason: not valid java name */
        public final ByteString m11172deprecated_of(byte[] bArr, int i, int i2) {
            return of(bArr, i, i2);
        }

        public final ByteString of(byte... bArr) {
            return new ByteString(Arrays.copyOf(bArr, bArr.length));
        }

        public final ByteString of(ByteBuffer byteBuffer) {
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new ByteString(bArr);
        }
    }

    public static final ByteString of(byte... bArr) {
        return Companion.of(bArr);
    }

    public static final ByteString of(byte[] bArr, int i, int i2) {
        return Companion.of(bArr, i, i2);
    }

    public final boolean startsWith(byte[] bArr) {
        return rangeEquals(0, bArr, 0, bArr.length);
    }

    public final boolean endsWith(byte[] bArr) {
        return rangeEquals(getSize$external__okio__android_common__okio_lib() - bArr.length, bArr, 0, bArr.length);
    }

    public boolean rangeEquals(int i, ByteString byteString, int i2, int i3) {
        return byteString.rangeEquals(i2, getData$external__okio__android_common__okio_lib(), i, i3);
    }

    public final int indexOf(ByteString byteString, int i) {
        return indexOf(byteString.internalArray$external__okio__android_common__okio_lib(), i);
    }

    public final int indexOf(byte[] bArr) {
        return indexOf(bArr, 0);
    }

    public final int indexOf(ByteString byteString) {
        return indexOf(byteString, 0);
    }

    public final int lastIndexOf(byte[] bArr) {
        return lastIndexOf(bArr, SegmentedByteString.getDEFAULT__ByteString_size());
    }

    public final int lastIndexOf(ByteString byteString, int i) {
        return lastIndexOf(byteString.internalArray$external__okio__android_common__okio_lib(), i);
    }

    public final int lastIndexOf(ByteString byteString) {
        return lastIndexOf$default(this, byteString);
    }

    public final ByteString substring(int i) {
        return substring$default(i, this, 0, 2);
    }

    public final ByteString substring() {
        return substring$default(0, this, 0, 3);
    }
}
