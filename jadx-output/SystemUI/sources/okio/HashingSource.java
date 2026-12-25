package okio;

import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HashingSource extends ForwardingSource {
    public static final Companion Companion = new Companion();
    private final Mac mac;
    private final MessageDigest messageDigest;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final HashingSource hmacSha1(Source source, ByteString byteString) {
            return new HashingSource(source, byteString, "HmacSHA1");
        }

        public final HashingSource hmacSha256(Source source, ByteString byteString) {
            return new HashingSource(source, byteString, "HmacSHA256");
        }

        public final HashingSource hmacSha512(Source source, ByteString byteString) {
            return new HashingSource(source, byteString, "HmacSHA512");
        }

        public final HashingSource md5(Source source) {
            return new HashingSource(source, "MD5");
        }

        public final HashingSource sha1(Source source) {
            return new HashingSource(source, "SHA-1");
        }

        public final HashingSource sha256(Source source) {
            return new HashingSource(source, "SHA-256");
        }

        public final HashingSource sha512(Source source) {
            return new HashingSource(source, "SHA-512");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSource(Source source, ByteString byteString, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            this(source, mac);
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static final HashingSource hmacSha1(Source source, ByteString byteString) {
        return Companion.hmacSha1(source, byteString);
    }

    public static final HashingSource hmacSha256(Source source, ByteString byteString) {
        return Companion.hmacSha256(source, byteString);
    }

    public static final HashingSource hmacSha512(Source source, ByteString byteString) {
        return Companion.hmacSha512(source, byteString);
    }

    public static final HashingSource md5(Source source) {
        return Companion.md5(source);
    }

    public static final HashingSource sha1(Source source) {
        return Companion.sha1(source);
    }

    public static final HashingSource sha256(Source source) {
        return Companion.sha256(source);
    }

    public static final HashingSource sha512(Source source) {
        return Companion.sha512(source);
    }

    @Deprecated
    /* renamed from: -deprecated_hash, reason: not valid java name */
    public final ByteString m11179deprecated_hash() {
        return hash();
    }

    public final ByteString hash() throws IllegalStateException {
        byte[] bArrDoFinal;
        MessageDigest messageDigest = this.messageDigest;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.mac;
            mac.getClass();
            bArrDoFinal = mac.doFinal();
        }
        bArrDoFinal.getClass();
        return new ByteString(bArrDoFinal);
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(Buffer buffer, long j) throws IllegalStateException {
        long j2 = super.read(buffer, j);
        if (j2 != -1) {
            long j3 = buffer.size;
            long j4 = j3 - j2;
            Segment segment = buffer.head;
            segment.getClass();
            while (j3 > j4) {
                segment = segment.prev;
                segment.getClass();
                j3 -= segment.limit - segment.pos;
            }
            while (j3 < buffer.size) {
                int i = (int) ((segment.pos + j4) - j3);
                MessageDigest messageDigest = this.messageDigest;
                if (messageDigest != null) {
                    messageDigest.update(segment.data, i, segment.limit - i);
                } else {
                    Mac mac = this.mac;
                    mac.getClass();
                    mac.update(segment.data, i, segment.limit - i);
                }
                j4 = (segment.limit - segment.pos) + j3;
                segment = segment.next;
                segment.getClass();
                j3 = j4;
            }
        }
        return j2;
    }

    public HashingSource(Source source, String str) {
        this(source, MessageDigest.getInstance(str));
    }

    public HashingSource(Source source, Mac mac) {
        super(source);
        this.mac = mac;
        this.messageDigest = null;
    }

    public HashingSource(Source source, MessageDigest messageDigest) {
        super(source);
        this.messageDigest = messageDigest;
        this.mac = null;
    }
}
