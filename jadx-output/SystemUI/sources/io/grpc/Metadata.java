package io.grpc;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.datastore.preferences.protobuf.ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0;
import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.io.BaseEncoding$Alphabet;
import com.google.common.io.BaseEncoding$Base64Encoding;
import com.google.common.io.BaseEncoding$StandardBaseEncoding;
import com.google.common.math.IntMath;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Metadata {
    public static final BaseEncoding$Base64Encoding BASE64_ENCODING_OMIT_PADDING;
    public Object[] namesAndValues;
    public int size;
    public static final Logger logger = Logger.getLogger(Metadata.class.getName());
    public static final AnonymousClass2 ASCII_STRING_MARSHALLER = new AnonymousClass2();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.Metadata$2, reason: invalid class name */
    public final class AnonymousClass2 implements AsciiMarshaller {
        @Override // io.grpc.Metadata.AsciiMarshaller
        public final Object parseAsciiString(String str) {
            return str;
        }

        @Override // io.grpc.Metadata.AsciiMarshaller
        public final String toAsciiString(Object obj) {
            return (String) obj;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AsciiKey extends Key {
        public AsciiMarshaller marshaller;

        @Override // io.grpc.Metadata.Key
        public final Object parseBytes(byte[] bArr) {
            return this.marshaller.parseAsciiString(new String(bArr, Charsets.US_ASCII));
        }

        @Override // io.grpc.Metadata.Key
        public final byte[] toBytes(Object obj) {
            String asciiString = this.marshaller.toAsciiString(obj);
            asciiString.getClass();
            return asciiString.getBytes(Charsets.US_ASCII);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AsciiMarshaller {
        Object parseAsciiString(String str);

        String toAsciiString(Object obj);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TrustedAsciiKey extends Key {
        public TrustedAsciiMarshaller marshaller;

        @Override // io.grpc.Metadata.Key
        public final Object parseBytes(byte[] bArr) {
            return this.marshaller.parseAsciiString(bArr);
        }

        @Override // io.grpc.Metadata.Key
        public final byte[] toBytes(Object obj) {
            byte[] bArrMo10816toAsciiString = this.marshaller.mo10816toAsciiString(obj);
            bArrMo10816toAsciiString.getClass();
            return bArrMo10816toAsciiString;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TrustedAsciiMarshaller {
        Object parseAsciiString(byte[] bArr);

        /* renamed from: toAsciiString */
        byte[] mo10816toAsciiString(Object obj);
    }

    static {
        BaseEncoding$Base64Encoding baseEncoding$Base64Encoding = BaseEncoding$StandardBaseEncoding.BASE64;
        if (baseEncoding$Base64Encoding.paddingChar != null) {
            baseEncoding$Base64Encoding = new BaseEncoding$Base64Encoding(baseEncoding$Base64Encoding.alphabet, (Character) null);
        }
        BASE64_ENCODING_OMIT_PADDING = baseEncoding$Base64Encoding;
    }

    public final void discardAll(Key key) {
        if (this.size == 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = this.size;
            if (i >= i3) {
                Arrays.fill(this.namesAndValues, i2 * 2, i3 * 2, (Object) null);
                this.size = i2;
                return;
            }
            if (!Arrays.equals(key.nameBytes, name(i))) {
                byte[] bArrName = name(i);
                Object[] objArr = this.namesAndValues;
                int i4 = i2 * 2;
                objArr[i4] = bArrName;
                Object obj = objArr[(i * 2) + 1];
                if (objArr instanceof byte[][]) {
                    Object[] objArr2 = new Object[objArr.length];
                    int i5 = this.size;
                    if (i5 != 0) {
                        System.arraycopy(objArr, 0, objArr2, 0, i5 * 2);
                    }
                    this.namesAndValues = objArr2;
                }
                this.namesAndValues[i4 + 1] = obj;
                i2++;
            }
            i++;
        }
    }

    public final Object get(Key key) {
        int i = this.size;
        do {
            i--;
            if (i < 0) {
                return null;
            }
        } while (!Arrays.equals(key.nameBytes, name(i)));
        Object obj = this.namesAndValues[(i * 2) + 1];
        if (obj instanceof byte[]) {
            return key.parseBytes((byte[]) obj);
        }
        obj.getClass();
        Status$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final byte[] name(int i) {
        return (byte[]) this.namesAndValues[i * 2];
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void put(io.grpc.Metadata.Key r5, java.lang.Object r6) {
        /*
            r4 = this;
            r5.getClass()
            r6.getClass()
            int r0 = r4.size
            int r1 = r0 * 2
            r2 = 0
            if (r1 == 0) goto L16
            java.lang.Object[] r3 = r4.namesAndValues
            if (r3 == 0) goto L13
            int r3 = r3.length
            goto L14
        L13:
            r3 = r2
        L14:
            if (r1 != r3) goto L2e
        L16:
            int r0 = r0 * 4
            r1 = 8
            int r0 = java.lang.Math.max(r0, r1)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int r1 = r4.size
            if (r1 != 0) goto L25
            goto L2c
        L25:
            java.lang.Object[] r3 = r4.namesAndValues
            int r1 = r1 * 2
            java.lang.System.arraycopy(r3, r2, r0, r2, r1)
        L2c:
            r4.namesAndValues = r0
        L2e:
            int r0 = r4.size
            byte[] r1 = r5.nameBytes
            java.lang.Object[] r2 = r4.namesAndValues
            int r3 = r0 * 2
            r2[r3] = r1
            byte[] r5 = r5.toBytes(r6)
            java.lang.Object[] r6 = r4.namesAndValues
            int r0 = r0 * 2
            int r0 = r0 + 1
            r6[r0] = r5
            int r5 = r4.size
            int r5 = r5 + 1
            r4.size = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.Metadata.put(io.grpc.Metadata$Key, java.lang.Object):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.size; i++) {
            if (i != 0) {
                sb.append(',');
            }
            byte[] bArrName = name(i);
            Charset charset = Charsets.US_ASCII;
            String str = new String(bArrName, charset);
            sb.append(str);
            sb.append('=');
            boolean zEndsWith = str.endsWith("-bin");
            Object[] objArr = this.namesAndValues;
            if (zEndsWith) {
                Object obj = objArr[(i * 2) + 1];
                if (!(obj instanceof byte[])) {
                    ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
                    throw null;
                }
                byte[] bArr = (byte[]) obj;
                BaseEncoding$Base64Encoding baseEncoding$Base64Encoding = BASE64_ENCODING_OMIT_PADDING;
                baseEncoding$Base64Encoding.getClass();
                int length = bArr.length;
                Preconditions.checkPositionIndexes(0, length, bArr.length);
                BaseEncoding$Alphabet baseEncoding$Alphabet = baseEncoding$Base64Encoding.alphabet;
                int i2 = baseEncoding$Alphabet.charsPerChunk;
                int i3 = baseEncoding$Alphabet.bytesPerChunk;
                RoundingMode roundingMode = RoundingMode.CEILING;
                StringBuilder sb2 = new StringBuilder(IntMath.divide(length, i3) * i2);
                try {
                    baseEncoding$Base64Encoding.encodeTo(sb2, bArr, length);
                    sb.append(sb2.toString());
                } catch (IOException e) {
                    throw new AssertionError(e);
                }
            } else {
                Object obj2 = objArr[(i * 2) + 1];
                if (!(obj2 instanceof byte[])) {
                    ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(obj2);
                    throw null;
                }
                sb.append(new String((byte[]) obj2, charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Key {
        public static final BitSet VALID_T_CHARS;
        public final Object marshaller;
        public final String name;
        public final byte[] nameBytes;

        static {
            BitSet bitSet = new BitSet(127);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
                bitSet.set(c);
            }
            for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
                bitSet.set(c2);
            }
            VALID_T_CHARS = bitSet;
        }

        public Key(Object obj, boolean z, String str) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Preconditions.checkArgument(!lowerCase.isEmpty(), "token must have at least 1 tchar");
            if (lowerCase.equals("connection")) {
                Metadata.logger.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
            }
            for (int i = 0; i < lowerCase.length(); i++) {
                char cCharAt = lowerCase.charAt(i);
                if ((!z || cCharAt != ':' || i != 0) && !VALID_T_CHARS.get(cCharAt)) {
                    Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
                    throw null;
                }
            }
            this.name = lowerCase;
            this.nameBytes = lowerCase.getBytes(Charsets.US_ASCII);
            this.marshaller = obj;
        }

        public static AsciiKey of(String str, AsciiMarshaller asciiMarshaller) {
            AsciiKey asciiKey = new AsciiKey(asciiMarshaller, false, str);
            Preconditions.checkArgument(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            asciiMarshaller.getClass();
            asciiKey.marshaller = asciiMarshaller;
            VarHandle.storeStoreFence();
            return asciiKey;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.name.equals(((Key) obj).name);
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public abstract Object parseBytes(byte[] bArr);

        public abstract byte[] toBytes(Object obj);

        public final String toString() {
            return DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder("Key{name='"), this.name, "'}");
        }

        public static TrustedAsciiKey of(String str, boolean z, TrustedAsciiMarshaller trustedAsciiMarshaller) {
            TrustedAsciiKey trustedAsciiKey = new TrustedAsciiKey(trustedAsciiMarshaller, z, str);
            Preconditions.checkArgument(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            trustedAsciiKey.marshaller = trustedAsciiMarshaller;
            VarHandle.storeStoreFence();
            return trustedAsciiKey;
        }
    }
}
