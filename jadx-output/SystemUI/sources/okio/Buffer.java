package okio;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    public Segment head;
    public long size;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class UnsafeCursor implements Closeable {
        public Buffer buffer;
        public byte[] data;
        public boolean readWrite;
        private Segment segment;
        public long offset = -1;
        public int start = -1;
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.buffer == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("not attached to a buffer");
                return;
            }
            this.buffer = null;
            setSegment$external__okio__android_common__okio_lib(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final Segment getSegment$external__okio__android_common__okio_lib() {
            return this.segment;
        }

        public final int seek(long j) {
            Segment segmentPush;
            Buffer buffer = this.buffer;
            if (buffer == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("not attached to a buffer");
                return 0;
            }
            if (j >= -1) {
                long j2 = buffer.size;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        setSegment$external__okio__android_common__okio_lib(null);
                        this.offset = j;
                        this.data = null;
                        this.start = -1;
                        this.end = -1;
                        return -1;
                    }
                    Segment segment$external__okio__android_common__okio_lib = buffer.head;
                    long j3 = 0;
                    if (getSegment$external__okio__android_common__okio_lib() != null) {
                        long j4 = this.offset;
                        int i = this.start;
                        getSegment$external__okio__android_common__okio_lib().getClass();
                        long j5 = j4 - (i - r9.pos);
                        if (j5 > j) {
                            segmentPush = segment$external__okio__android_common__okio_lib;
                            segment$external__okio__android_common__okio_lib = getSegment$external__okio__android_common__okio_lib();
                            j2 = j5;
                        } else {
                            segmentPush = getSegment$external__okio__android_common__okio_lib();
                            j3 = j5;
                        }
                    } else {
                        segmentPush = segment$external__okio__android_common__okio_lib;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            segmentPush.getClass();
                            long j6 = (segmentPush.limit - segmentPush.pos) + j3;
                            if (j < j6) {
                                break;
                            }
                            segmentPush = segmentPush.next;
                            j3 = j6;
                        }
                    } else {
                        while (j2 > j) {
                            segment$external__okio__android_common__okio_lib.getClass();
                            segment$external__okio__android_common__okio_lib = segment$external__okio__android_common__okio_lib.prev;
                            segment$external__okio__android_common__okio_lib.getClass();
                            j2 -= segment$external__okio__android_common__okio_lib.limit - segment$external__okio__android_common__okio_lib.pos;
                        }
                        segmentPush = segment$external__okio__android_common__okio_lib;
                        j3 = j2;
                    }
                    if (this.readWrite) {
                        segmentPush.getClass();
                        if (segmentPush.shared) {
                            Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                            if (buffer.head == segmentPush) {
                                buffer.head = segmentUnsharedCopy;
                            }
                            segmentPush = segmentPush.push(segmentUnsharedCopy);
                            Segment segment = segmentPush.prev;
                            segment.getClass();
                            segment.pop();
                        }
                    }
                    setSegment$external__okio__android_common__okio_lib(segmentPush);
                    this.offset = j;
                    segmentPush.getClass();
                    this.data = segmentPush.data;
                    int i2 = segmentPush.pos + ((int) (j - j3));
                    this.start = i2;
                    int i3 = segmentPush.limit;
                    this.end = i3;
                    return i3 - i2;
                }
            }
            long j7 = buffer.size;
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "offset=", " > size=");
            sbM.append(j7);
            throw new ArrayIndexOutOfBoundsException(sbM.toString());
        }

        public final void setSegment$external__okio__android_common__okio_lib(Segment segment) {
            this.segment = segment;
        }
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer buffer() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, okio.Sink
    public final void close() {
    }

    public final long completeSegmentByteCount() {
        long j = this.size;
        if (j == 0) {
            return 0L;
        }
        Segment segment = this.head;
        segment.getClass();
        Segment segment2 = segment.prev;
        segment2.getClass();
        return (segment2.limit >= 8192 || !segment2.owner) ? j : j - (r2 - segment2.pos);
    }

    public final Buffer copy() {
        Buffer buffer = new Buffer();
        if (this.size == 0) {
            return buffer;
        }
        Segment segment = this.head;
        segment.getClass();
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            segment3.getClass();
            segment2.getClass();
            segment3.push(segment2.sharedCopy());
        }
        buffer.setSize$external__okio__android_common__okio_lib(this.size);
        return buffer;
    }

    public final Buffer copyTo(Buffer buffer, long j, long j2) {
        long j3 = j;
        SegmentedByteString.checkOffsetAndCount(this.size, j3, j2);
        if (j2 != 0) {
            buffer.setSize$external__okio__android_common__okio_lib(buffer.size + j2);
            Segment segment = this.head;
            while (true) {
                segment.getClass();
                int i = segment.limit;
                int i2 = segment.pos;
                if (j3 < i - i2) {
                    break;
                }
                j3 -= i - i2;
                segment = segment.next;
            }
            Segment segment2 = segment;
            long j4 = j2;
            while (j4 > 0) {
                segment2.getClass();
                Segment segmentSharedCopy = segment2.sharedCopy();
                int i3 = segmentSharedCopy.pos + ((int) j3);
                segmentSharedCopy.pos = i3;
                segmentSharedCopy.limit = Math.min(i3 + ((int) j4), segmentSharedCopy.limit);
                Segment segment3 = buffer.head;
                if (segment3 == null) {
                    segmentSharedCopy.prev = segmentSharedCopy;
                    segmentSharedCopy.next = segmentSharedCopy;
                    buffer.head = segmentSharedCopy;
                } else {
                    segment3.getClass();
                    Segment segment4 = segment3.prev;
                    segment4.getClass();
                    segment4.push(segmentSharedCopy);
                }
                j4 -= segmentSharedCopy.limit - segmentSharedCopy.pos;
                segment2 = segment2.next;
                j3 = 0;
            }
        }
        return this;
    }

    public final ByteString digest(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        Segment segment = this.head;
        if (segment != null) {
            byte[] bArr = segment.data;
            int i = segment.pos;
            messageDigest.update(bArr, i, segment.limit - i);
            Segment segment2 = segment.next;
            segment2.getClass();
            while (segment2 != segment) {
                byte[] bArr2 = segment2.data;
                int i2 = segment2.pos;
                messageDigest.update(bArr2, i2, segment2.limit - i2);
                segment2 = segment2.next;
                segment2.getClass();
            }
        }
        return new ByteString(messageDigest.digest());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        long j = this.size;
        Buffer buffer = (Buffer) obj;
        if (j != buffer.size) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        Segment segment = this.head;
        segment.getClass();
        Segment segment2 = buffer.head;
        segment2.getClass();
        int i = segment.pos;
        int i2 = segment2.pos;
        long j2 = 0;
        while (j2 < this.size) {
            long jMin = Math.min(segment.limit - i, segment2.limit - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (segment.data[i] != segment2.data[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == segment.limit) {
                segment = segment.next;
                segment.getClass();
                i = segment.pos;
            }
            if (i2 == segment2.limit) {
                segment2 = segment2.next;
                segment2.getClass();
                i2 = segment2.pos;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // okio.BufferedSource
    public final boolean exhausted() {
        return this.size == 0;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer getBuffer() {
        return this;
    }

    public final byte getByte(long j) {
        SegmentedByteString.checkOffsetAndCount(this.size, j, 1L);
        Segment segment = this.head;
        segment.getClass();
        long j2 = this.size;
        if (j2 - j < j) {
            while (j2 > j) {
                segment = segment.prev;
                segment.getClass();
                j2 -= segment.limit - segment.pos;
            }
            return segment.data[(int) ((segment.pos + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = segment.limit;
            int i2 = segment.pos;
            long j4 = (i - i2) + j3;
            if (j4 > j) {
                return segment.data[(int) ((i2 + j) - j3)];
            }
            segment = segment.next;
            segment.getClass();
            j3 = j4;
        }
    }

    public final int hashCode() {
        Segment segment = this.head;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.limit;
            for (int i3 = segment.pos; i3 < i2; i3++) {
                i = (i * 31) + segment.data[i3];
            }
            segment = segment.next;
            segment.getClass();
        } while (segment != this.head);
        return i;
    }

    public final ByteString hmac(String str, ByteString byteString) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.internalArray$external__okio__android_common__okio_lib(), str));
            Segment segment = this.head;
            if (segment != null) {
                byte[] bArr = segment.data;
                int i = segment.pos;
                mac.update(bArr, i, segment.limit - i);
                Segment segment2 = segment.next;
                segment2.getClass();
                while (segment2 != segment) {
                    byte[] bArr2 = segment2.data;
                    int i2 = segment2.pos;
                    mac.update(bArr2, i2, segment2.limit - i2);
                    segment2 = segment2.next;
                    segment2.getClass();
                }
            }
            return new ByteString(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final ByteString hmacSha1(ByteString byteString) {
        return hmac("HmacSHA1", byteString);
    }

    public final ByteString hmacSha256(ByteString byteString) {
        return hmac("HmacSHA256", byteString);
    }

    public final ByteString hmacSha512(ByteString byteString) {
        return hmac("HmacSHA512", byteString);
    }

    @Override // okio.BufferedSource
    public long indexOf(ByteString byteString, long j) {
        long j2 = j;
        long j3 = 0;
        if (byteString.getSize$external__okio__android_common__okio_lib() <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("bytes is empty");
            return 0L;
        }
        if (j2 < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j2, "fromIndex < 0: "));
            return 0L;
        }
        Segment segment = this.head;
        if (segment == null) {
            return -1L;
        }
        long j4 = this.size;
        if (j4 - j2 >= j2) {
            while (true) {
                long j5 = (segment.limit - segment.pos) + j3;
                if (j5 > j2) {
                    break;
                }
                segment = segment.next;
                segment.getClass();
                j3 = j5;
            }
            byte[] bArrInternalArray$external__okio__android_common__okio_lib = byteString.internalArray$external__okio__android_common__okio_lib();
            byte b = bArrInternalArray$external__okio__android_common__okio_lib[0];
            int size$external__okio__android_common__okio_lib = byteString.getSize$external__okio__android_common__okio_lib();
            long j6 = (this.size - size$external__okio__android_common__okio_lib) + 1;
            while (j3 < j6) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (segment.pos + j6) - j3);
                for (int i = (int) ((segment.pos + j2) - j3); i < iMin; i++) {
                    if (bArr[i] == b && okio.internal.Buffer.rangeEquals(segment, i + 1, bArrInternalArray$external__okio__android_common__okio_lib, 1, size$external__okio__android_common__okio_lib)) {
                        return (i - segment.pos) + j3;
                    }
                }
                j3 += segment.limit - segment.pos;
                segment = segment.next;
                segment.getClass();
                j2 = j3;
            }
            return -1L;
        }
        while (j4 > j2) {
            segment = segment.prev;
            segment.getClass();
            j4 -= segment.limit - segment.pos;
        }
        byte[] bArrInternalArray$external__okio__android_common__okio_lib2 = byteString.internalArray$external__okio__android_common__okio_lib();
        byte b2 = bArrInternalArray$external__okio__android_common__okio_lib2[0];
        int size$external__okio__android_common__okio_lib2 = byteString.getSize$external__okio__android_common__okio_lib();
        long j7 = -1;
        long j8 = (this.size - size$external__okio__android_common__okio_lib2) + 1;
        while (j4 < j8) {
            byte[] bArr2 = segment.data;
            long j9 = j7;
            int iMin2 = (int) Math.min(segment.limit, (segment.pos + j8) - j4);
            for (int i2 = (int) ((segment.pos + j2) - j4); i2 < iMin2; i2++) {
                if (bArr2[i2] == b2 && okio.internal.Buffer.rangeEquals(segment, i2 + 1, bArrInternalArray$external__okio__android_common__okio_lib2, 1, size$external__okio__android_common__okio_lib2)) {
                    return (i2 - segment.pos) + j4;
                }
            }
            j4 += segment.limit - segment.pos;
            segment = segment.next;
            segment.getClass();
            j2 = j4;
            j7 = j9;
        }
        return j7;
    }

    @Override // okio.BufferedSource
    public long indexOfElement(ByteString byteString, long j) {
        long j2 = 0;
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "fromIndex < 0: "));
            return 0L;
        }
        Segment segment = this.head;
        if (segment == null) {
            return -1L;
        }
        long j3 = this.size;
        if (j3 - j < j) {
            while (j3 > j) {
                segment = segment.prev;
                segment.getClass();
                j3 -= segment.limit - segment.pos;
            }
            if (byteString.getSize$external__okio__android_common__okio_lib() == 2) {
                byte bInternalGet$external__okio__android_common__okio_lib = byteString.internalGet$external__okio__android_common__okio_lib(0);
                byte bInternalGet$external__okio__android_common__okio_lib2 = byteString.internalGet$external__okio__android_common__okio_lib(1);
                while (j3 < this.size) {
                    byte[] bArr = segment.data;
                    int i = segment.limit;
                    for (int i2 = (int) ((segment.pos + j) - j3); i2 < i; i2++) {
                        byte b = bArr[i2];
                        if (b == bInternalGet$external__okio__android_common__okio_lib || b == bInternalGet$external__okio__android_common__okio_lib2) {
                            return (i2 - segment.pos) + j3;
                        }
                    }
                    j3 += segment.limit - segment.pos;
                    segment = segment.next;
                    segment.getClass();
                    j = j3;
                }
            } else {
                byte[] bArrInternalArray$external__okio__android_common__okio_lib = byteString.internalArray$external__okio__android_common__okio_lib();
                while (j3 < this.size) {
                    byte[] bArr2 = segment.data;
                    int i3 = segment.limit;
                    for (int i4 = (int) ((segment.pos + j) - j3); i4 < i3; i4++) {
                        byte b2 = bArr2[i4];
                        for (byte b3 : bArrInternalArray$external__okio__android_common__okio_lib) {
                            if (b2 == b3) {
                                return (i4 - segment.pos) + j3;
                            }
                        }
                    }
                    j3 += segment.limit - segment.pos;
                    segment = segment.next;
                    segment.getClass();
                    j = j3;
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = (segment.limit - segment.pos) + j2;
            if (j4 > j) {
                break;
            }
            segment = segment.next;
            segment.getClass();
            j2 = j4;
        }
        if (byteString.getSize$external__okio__android_common__okio_lib() == 2) {
            byte bInternalGet$external__okio__android_common__okio_lib3 = byteString.internalGet$external__okio__android_common__okio_lib(0);
            byte bInternalGet$external__okio__android_common__okio_lib4 = byteString.internalGet$external__okio__android_common__okio_lib(1);
            while (j2 < this.size) {
                byte[] bArr3 = segment.data;
                int i5 = segment.limit;
                for (int i6 = (int) ((segment.pos + j) - j2); i6 < i5; i6++) {
                    byte b4 = bArr3[i6];
                    if (b4 == bInternalGet$external__okio__android_common__okio_lib3 || b4 == bInternalGet$external__okio__android_common__okio_lib4) {
                        return (i6 - segment.pos) + j2;
                    }
                }
                j2 += segment.limit - segment.pos;
                segment = segment.next;
                segment.getClass();
                j = j2;
            }
        } else {
            byte[] bArrInternalArray$external__okio__android_common__okio_lib2 = byteString.internalArray$external__okio__android_common__okio_lib();
            while (j2 < this.size) {
                byte[] bArr4 = segment.data;
                int i7 = segment.limit;
                for (int i8 = (int) ((segment.pos + j) - j2); i8 < i7; i8++) {
                    byte b5 = bArr4[i8];
                    for (byte b6 : bArrInternalArray$external__okio__android_common__okio_lib2) {
                        if (b5 == b6) {
                            return (i8 - segment.pos) + j2;
                        }
                    }
                }
                j2 += segment.limit - segment.pos;
                segment = segment.next;
                segment.getClass();
                j = j2;
            }
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public InputStream inputStream() {
        return new InputStream() { // from class: okio.Buffer.inputStream.1
            @Override // java.io.InputStream
            public final int available() {
                return (int) Math.min(Buffer.this.size, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.InputStream
            public final int read() {
                Buffer buffer = Buffer.this;
                if (buffer.size > 0) {
                    return buffer.readByte() & FastPairConstants.GO_INTENT_NOT_SET;
                }
                return -1;
            }

            public final String toString() {
                return Buffer.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) {
                return Buffer.this.read(bArr, i, i2);
            }
        };
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final ByteString md5() {
        return digest("MD5");
    }

    @Override // okio.BufferedSink
    public OutputStream outputStream() {
        return new OutputStream() { // from class: okio.Buffer.outputStream.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() {
            }

            public final String toString() {
                return Buffer.this + ".outputStream()";
            }

            @Override // java.io.OutputStream
            public final void write(int i) {
                Buffer.this.writeByte(i);
            }

            @Override // java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                Buffer.this.write(bArr, i, i2);
            }
        };
    }

    @Override // okio.BufferedSource
    public BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public boolean rangeEquals(long j, ByteString byteString, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.size - j < i2 || byteString.getSize$external__okio__android_common__okio_lib() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (getByte(i3 + j) != byteString.internalGet$external__okio__android_common__okio_lib(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.BufferedSource
    public int read(byte[] bArr, int i, int i2) {
        SegmentedByteString.checkOffsetAndCount(bArr.length, i, i2);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.limit - segment.pos);
        byte[] bArr2 = segment.data;
        int i3 = segment.pos;
        ArraysKt___ArraysJvmKt.copyInto(bArr2, bArr, i, i3, i3 + iMin);
        segment.pos += iMin;
        setSize$external__okio__android_common__okio_lib(this.size - iMin);
        if (segment.pos == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public long readAll(Sink sink) {
        long j = this.size;
        if (j > 0) {
            sink.write(this, j);
        }
        return j;
    }

    public final UnsafeCursor readAndWriteUnsafe() {
        return readAndWriteUnsafe(SegmentedByteString.getDEFAULT__new_UnsafeCursor());
    }

    @Override // okio.BufferedSource
    public final byte readByte() {
        if (this.size == 0) {
            Path$$ExternalSyntheticBUOutline0.m();
            return (byte) 0;
        }
        Segment segment = this.head;
        segment.getClass();
        int i = segment.pos;
        int i2 = segment.limit;
        int i3 = i + 1;
        byte b = segment.data[i];
        setSize$external__okio__android_common__okio_lib(this.size - 1);
        if (i3 != i2) {
            segment.pos = i3;
            return b;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return b;
    }

    @Override // okio.BufferedSource
    public byte[] readByteArray(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount: "));
            return null;
        }
        if (this.size < j) {
            Path$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.BufferedSource
    public ByteString readByteString(long j) {
        if (j < 0 || j > 2147483647L) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount: "));
            return null;
        }
        if (this.size < j) {
            Path$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (j < 4096) {
            return new ByteString(readByteArray(j));
        }
        ByteString byteStringSnapshot = snapshot((int) j);
        skip(j);
        return byteStringSnapshot;
    }

    public final void readFrom(InputStream inputStream, long j, boolean z) throws IOException {
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(1);
            int i = inputStream.read(segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit, (int) Math.min(j, 8192 - segmentWritableSegment$external__okio__android_common__okio_lib.limit));
            if (i == -1) {
                if (segmentWritableSegment$external__okio__android_common__okio_lib.pos == segmentWritableSegment$external__okio__android_common__okio_lib.limit) {
                    this.head = segmentWritableSegment$external__okio__android_common__okio_lib.pop();
                    SegmentPool.recycle(segmentWritableSegment$external__okio__android_common__okio_lib);
                }
                if (z) {
                    return;
                }
                Path$$ExternalSyntheticBUOutline0.m();
                return;
            }
            segmentWritableSegment$external__okio__android_common__okio_lib.limit += i;
            long j2 = i;
            this.size += j2;
            j -= j2;
        }
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                Path$$ExternalSyntheticBUOutline0.m();
                return;
            }
            i += i2;
        }
    }

    public final int readInt() throws EOFException {
        if (this.size < 4) {
            Path$$ExternalSyntheticBUOutline0.m();
            return 0;
        }
        Segment segment = this.head;
        segment.getClass();
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 4) {
            return (readByte() & FastPairConstants.GO_INTENT_NOT_SET) | ((readByte() & FastPairConstants.GO_INTENT_NOT_SET) << 24) | ((readByte() & FastPairConstants.GO_INTENT_NOT_SET) << 16) | ((readByte() & FastPairConstants.GO_INTENT_NOT_SET) << 8);
        }
        byte[] bArr = segment.data;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & FastPairConstants.GO_INTENT_NOT_SET) << 16) | ((bArr[i] & FastPairConstants.GO_INTENT_NOT_SET) << 24) | ((bArr[i + 2] & FastPairConstants.GO_INTENT_NOT_SET) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & FastPairConstants.GO_INTENT_NOT_SET) | i4;
        setSize$external__okio__android_common__okio_lib(this.size - 4);
        if (i5 != i2) {
            segment.pos = i5;
            return i6;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return i6;
    }

    @Override // okio.BufferedSource
    public final int readIntLe() {
        return SegmentedByteString.reverseBytes(readInt());
    }

    @Override // okio.BufferedSource
    public final long readLongLe() throws EOFException {
        long j;
        if (this.size < 8) {
            Path$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        Segment segment = this.head;
        segment.getClass();
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 8) {
            j = ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        } else {
            byte[] bArr = segment.data;
            int i3 = i + 7;
            long j2 = ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
            int i4 = i + 8;
            long j3 = j2 | (bArr[i3] & 255);
            setSize$external__okio__android_common__okio_lib(this.size - 8);
            if (i4 == i2) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i4;
            }
            j = j3;
        }
        return SegmentedByteString.reverseBytes(j);
    }

    @Override // okio.BufferedSource
    public final short readShortLe() throws EOFException {
        short s;
        if (this.size < 2) {
            Path$$ExternalSyntheticBUOutline0.m();
            return (short) 0;
        }
        Segment segment = this.head;
        segment.getClass();
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 2) {
            s = (short) ((readByte() & FastPairConstants.GO_INTENT_NOT_SET) | ((readByte() & FastPairConstants.GO_INTENT_NOT_SET) << 8));
        } else {
            byte[] bArr = segment.data;
            int i3 = i + 1;
            int i4 = (bArr[i] & FastPairConstants.GO_INTENT_NOT_SET) << 8;
            int i5 = i + 2;
            int i6 = (bArr[i3] & FastPairConstants.GO_INTENT_NOT_SET) | i4;
            setSize$external__okio__android_common__okio_lib(this.size - 2);
            if (i5 == i2) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i5;
            }
            s = (short) i6;
        }
        int i7 = SegmentedByteString.$r8$clinit;
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    @Override // okio.BufferedSource
    public String readString(long j, Charset charset) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount: "));
            return null;
        }
        if (this.size < j) {
            Path$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (j == 0) {
            return "";
        }
        Segment segment = this.head;
        segment.getClass();
        int i = segment.pos;
        if (i + j > segment.limit) {
            return new String(readByteArray(j), charset);
        }
        int i2 = (int) j;
        String str = new String(segment.data, i, i2, charset);
        int i3 = segment.pos + i2;
        segment.pos = i3;
        this.size -= j;
        if (i3 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return str;
    }

    public final UnsafeCursor readUnsafe() {
        return readUnsafe(SegmentedByteString.getDEFAULT__new_UnsafeCursor());
    }

    @Override // okio.BufferedSource
    public String readUtf8() {
        return readString(this.size, Charsets.UTF_8);
    }

    @Override // okio.BufferedSource
    public String readUtf8Line() {
        long jIndexOf = indexOf(0L, Long.MAX_VALUE);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this, jIndexOf);
        }
        long j = this.size;
        if (j != 0) {
            return readUtf8(j);
        }
        return null;
    }

    @Override // okio.BufferedSource
    public String readUtf8LineStrict(long j) throws EOFException {
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jIndexOf = indexOf(0L, j2);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this, jIndexOf);
        }
        if (j2 < this.size && getByte(j2 - 1) == 13 && getByte(j2) == 10) {
            return okio.internal.Buffer.readUtf8Line(this, j2);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32L, this.size));
        StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(Math.min(this.size, j), "\\n not found: limit=", " content=", buffer.readByteString().hex());
        sbM.append("…");
        throw new EOFException(sbM.toString());
    }

    @Override // okio.BufferedSource
    public final boolean request(long j) {
        return this.size >= j;
    }

    @Override // okio.BufferedSource
    public final void require(long j) throws EOFException {
        if (this.size >= j) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m();
    }

    @Override // okio.BufferedSource
    public int select(Options options) throws EOFException {
        int iSelectPrefix = okio.internal.Buffer.selectPrefix(this, options, false);
        if (iSelectPrefix == -1) {
            return -1;
        }
        skip(options.getByteStrings$external__okio__android_common__okio_lib()[iSelectPrefix].getSize$external__okio__android_common__okio_lib());
        return iSelectPrefix;
    }

    public final void setSize$external__okio__android_common__okio_lib(long j) {
        this.size = j;
    }

    public final ByteString sha1() {
        return digest("SHA-1");
    }

    public final ByteString sha256() {
        return digest("SHA-256");
    }

    public final ByteString sha512() {
        return digest("SHA-512");
    }

    @Override // okio.BufferedSource
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            Segment segment = this.head;
            if (segment == null) {
                Path$$ExternalSyntheticBUOutline0.m();
                return;
            }
            int iMin = (int) Math.min(j, segment.limit - segment.pos);
            long j2 = iMin;
            setSize$external__okio__android_common__okio_lib(this.size - j2);
            j -= j2;
            int i = segment.pos + iMin;
            segment.pos = i;
            if (i == segment.limit) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public final ByteString snapshot(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        SegmentedByteString.checkOffsetAndCount(this.size, 0L, i);
        Segment segment = this.head;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            segment.getClass();
            int i5 = segment.limit;
            int i6 = segment.pos;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            segment = segment.next;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        Segment segment2 = this.head;
        int i7 = 0;
        while (i2 < i) {
            segment2.getClass();
            bArr[i7] = segment2.data;
            i2 += segment2.limit - segment2.pos;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = segment2.pos;
            segment2.shared = true;
            i7++;
            segment2 = segment2.next;
        }
        return new C2373SegmentedByteString(bArr, iArr);
    }

    @Override // okio.BufferedSource, okio.Source
    public Timeout timeout() {
        return Timeout.NONE;
    }

    public String toString() {
        return snapshot().toString();
    }

    public final Segment writableSegment$external__okio__android_common__okio_lib(int i) {
        if (i < 1 || i > 8192) {
            Path$$ExternalSyntheticBUOutline0.m("unexpected capacity");
            return null;
        }
        Segment segment = this.head;
        if (segment != null) {
            segment.getClass();
            Segment segment2 = segment.prev;
            segment2.getClass();
            return (segment2.limit + i > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        this.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    @Override // okio.BufferedSink, okio.Sink
    public void write(Buffer buffer, long j) {
        Segment segment;
        if (buffer == this) {
            Path$$ExternalSyntheticBUOutline0.m("source == this");
            return;
        }
        SegmentedByteString.checkOffsetAndCount(buffer.size, 0L, j);
        while (j > 0) {
            Segment segment2 = buffer.head;
            segment2.getClass();
            int i = segment2.limit;
            buffer.head.getClass();
            if (j < i - r1.pos) {
                Segment segment3 = this.head;
                if (segment3 != null) {
                    segment3.getClass();
                    segment = segment3.prev;
                } else {
                    segment = null;
                }
                if (segment != null && segment.owner) {
                    if ((segment.limit + j) - (segment.shared ? 0 : segment.pos) <= 8192) {
                        Segment segment4 = buffer.head;
                        segment4.getClass();
                        segment4.writeTo(segment, (int) j);
                        buffer.setSize$external__okio__android_common__okio_lib(buffer.size - j);
                        setSize$external__okio__android_common__okio_lib(this.size + j);
                        return;
                    }
                }
                Segment segment5 = buffer.head;
                segment5.getClass();
                buffer.head = segment5.split((int) j);
            }
            Segment segment6 = buffer.head;
            segment6.getClass();
            long j2 = segment6.limit - segment6.pos;
            buffer.head = segment6.pop();
            Segment segment7 = this.head;
            if (segment7 == null) {
                this.head = segment6;
                segment6.prev = segment6;
                segment6.next = segment6;
            } else {
                segment7.getClass();
                Segment segment8 = segment7.prev;
                segment8.getClass();
                segment8.push(segment6).compact();
            }
            buffer.setSize$external__okio__android_common__okio_lib(buffer.size - j2);
            setSize$external__okio__android_common__okio_lib(this.size + j2);
            j -= j2;
        }
    }

    @Override // okio.BufferedSink
    public long writeAll(Source source) {
        long j = 0;
        while (true) {
            long j2 = source.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // okio.BufferedSink
    public Buffer writeByte(int i) {
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(1);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        segmentWritableSegment$external__okio__android_common__okio_lib.limit = i2 + 1;
        bArr[i2] = (byte) i;
        setSize$external__okio__android_common__okio_lib(this.size + 1);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeDecimalLong(long j) {
        boolean z;
        if (j == 0) {
            return writeByte(48);
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return writeUtf8("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        int iAccess$countDigitsIn = okio.internal.Buffer.access$countDigitsIn(j);
        if (z) {
            iAccess$countDigitsIn++;
        }
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(iAccess$countDigitsIn);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i = segmentWritableSegment$external__okio__android_common__okio_lib.limit + iAccess$countDigitsIn;
        while (j != 0) {
            i--;
            bArr[i] = okio.internal.Buffer.getHEX_DIGIT_BYTES()[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i - 1] = 45;
        }
        segmentWritableSegment$external__okio__android_common__okio_lib.limit += iAccess$countDigitsIn;
        setSize$external__okio__android_common__okio_lib(this.size + iAccess$countDigitsIn);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeHexadecimalUnsignedLong(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(i);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = okio.internal.Buffer.getHEX_DIGIT_BYTES()[(int) (15 & j)];
            j >>>= 4;
        }
        segmentWritableSegment$external__okio__android_common__okio_lib.limit += i;
        setSize$external__okio__android_common__okio_lib(this.size + i);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeInt(int i) {
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(4);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        segmentWritableSegment$external__okio__android_common__okio_lib.limit = i2 + 4;
        setSize$external__okio__android_common__okio_lib(this.size + 4);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeIntLe(int i) {
        return writeInt(SegmentedByteString.reverseBytes(i));
    }

    @Override // okio.BufferedSink
    public Buffer writeLong(long j) {
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(8);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        segmentWritableSegment$external__okio__android_common__okio_lib.limit = i + 8;
        setSize$external__okio__android_common__okio_lib(this.size + 8);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeLongLe(long j) {
        return writeLong(SegmentedByteString.reverseBytes(j));
    }

    @Override // okio.BufferedSink
    public Buffer writeShort(int i) {
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(2);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        segmentWritableSegment$external__okio__android_common__okio_lib.limit = i2 + 2;
        setSize$external__okio__android_common__okio_lib(this.size + 2);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeShortLe(int i) {
        short s = (short) i;
        int i2 = SegmentedByteString.$r8$clinit;
        return writeShort((int) ((short) (((s & 255) << 8) | ((65280 & s) >>> 8))));
    }

    @Override // okio.BufferedSink
    public Buffer writeString(String str, int i, int i2, Charset charset) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "beginIndex < 0: "));
            return null;
        }
        if (i2 < i) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i, "endIndex < beginIndex: ", " < "));
            return null;
        }
        if (i2 > str.length()) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, str.length(), "endIndex > string.length: ", " > "));
            return null;
        }
        if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
            return writeUtf8(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return write(bytes, 0, bytes.length);
    }

    public final Buffer writeTo(OutputStream outputStream, long j) throws IOException {
        SegmentedByteString.checkOffsetAndCount(this.size, 0L, j);
        Segment segment = this.head;
        long j2 = j;
        while (j2 > 0) {
            segment.getClass();
            int iMin = (int) Math.min(j2, segment.limit - segment.pos);
            outputStream.write(segment.data, segment.pos, iMin);
            int i = segment.pos + iMin;
            segment.pos = i;
            long j3 = iMin;
            this.size -= j3;
            j2 -= j3;
            if (i == segment.limit) {
                Segment segmentPop = segment.pop();
                this.head = segmentPop;
                SegmentPool.recycle(segment);
                segment = segmentPop;
            }
        }
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeUtf8(String str, int i, int i2) {
        char cCharAt;
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "beginIndex < 0: "));
            return null;
        }
        if (i2 < i) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i, "endIndex < beginIndex: ", " < "));
            return null;
        }
        if (i2 > str.length()) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, str.length(), "endIndex > string.length: ", " > "));
            return null;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(1);
                byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
                int i3 = segmentWritableSegment$external__okio__android_common__okio_lib.limit - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
                int i6 = (i3 + i) - i5;
                segmentWritableSegment$external__okio__android_common__okio_lib.limit = i5 + i6;
                setSize$external__okio__android_common__okio_lib(this.size + i6);
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$external__okio__android_common__okio_lib2 = writableSegment$external__okio__android_common__okio_lib(2);
                    byte[] bArr2 = segmentWritableSegment$external__okio__android_common__okio_lib2.data;
                    int i7 = segmentWritableSegment$external__okio__android_common__okio_lib2.limit;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$external__okio__android_common__okio_lib2.limit = i7 + 2;
                    setSize$external__okio__android_common__okio_lib(this.size + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$external__okio__android_common__okio_lib3 = writableSegment$external__okio__android_common__okio_lib(3);
                    byte[] bArr3 = segmentWritableSegment$external__okio__android_common__okio_lib3.data;
                    int i8 = segmentWritableSegment$external__okio__android_common__okio_lib3.limit;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$external__okio__android_common__okio_lib3.limit = i8 + 3;
                    setSize$external__okio__android_common__okio_lib(this.size + 3);
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        Segment segmentWritableSegment$external__okio__android_common__okio_lib4 = writableSegment$external__okio__android_common__okio_lib(4);
                        byte[] bArr4 = segmentWritableSegment$external__okio__android_common__okio_lib4.data;
                        int i11 = segmentWritableSegment$external__okio__android_common__okio_lib4.limit;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        segmentWritableSegment$external__okio__android_common__okio_lib4.limit = i11 + 4;
                        setSize$external__okio__android_common__okio_lib(this.size + 4);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeUtf8CodePoint(int i) {
        if (i < 128) {
            writeByte(i);
            return this;
        }
        if (i < 2048) {
            Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(2);
            byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
            int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            segmentWritableSegment$external__okio__android_common__okio_lib.limit = i2 + 2;
            setSize$external__okio__android_common__okio_lib(this.size + 2);
            return this;
        }
        if (55296 <= i && i < 57344) {
            writeByte(63);
            return this;
        }
        if (i < 65536) {
            Segment segmentWritableSegment$external__okio__android_common__okio_lib2 = writableSegment$external__okio__android_common__okio_lib(3);
            byte[] bArr2 = segmentWritableSegment$external__okio__android_common__okio_lib2.data;
            int i3 = segmentWritableSegment$external__okio__android_common__okio_lib2.limit;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            segmentWritableSegment$external__okio__android_common__okio_lib2.limit = i3 + 3;
            setSize$external__okio__android_common__okio_lib(this.size + 3);
            return this;
        }
        if (i > 1114111) {
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Unexpected code point: 0x", SegmentedByteString.toHexString(i)));
            return null;
        }
        Segment segmentWritableSegment$external__okio__android_common__okio_lib3 = writableSegment$external__okio__android_common__okio_lib(4);
        byte[] bArr3 = segmentWritableSegment$external__okio__android_common__okio_lib3.data;
        int i4 = segmentWritableSegment$external__okio__android_common__okio_lib3.limit;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        segmentWritableSegment$external__okio__android_common__okio_lib3.limit = i4 + 4;
        setSize$external__okio__android_common__okio_lib(this.size + 4);
        return this;
    }

    public Buffer clone() {
        return copy();
    }

    @Override // okio.BufferedSink
    public Buffer emit() {
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer emitCompleteSegments() {
        return this;
    }

    public final UnsafeCursor readAndWriteUnsafe(UnsafeCursor unsafeCursor) {
        return okio.internal.Buffer.commonReadAndWriteUnsafe(this, unsafeCursor);
    }

    public final UnsafeCursor readUnsafe(UnsafeCursor unsafeCursor) {
        return okio.internal.Buffer.commonReadUnsafe(this, unsafeCursor);
    }

    @Override // okio.BufferedSource
    public String readUtf8(long j) throws EOFException {
        return readString(j, Charsets.UTF_8);
    }

    @Override // okio.BufferedSource
    public void readFully(Buffer buffer, long j) throws EOFException {
        long j2 = this.size;
        if (j2 >= j) {
            buffer.write(this, j);
        } else {
            buffer.write(this, j2);
            Path$$ExternalSyntheticBUOutline0.m();
        }
    }

    @Override // okio.BufferedSource
    public <T> T select(TypedOptions typedOptions) {
        int iSelect = select(typedOptions.getOptions$external__okio__android_common__okio_lib());
        if (iSelect == -1) {
            return null;
        }
        return (T) typedOptions.get(iSelect);
    }

    @Override // okio.BufferedSource
    public byte[] readByteArray() {
        return readByteArray(this.size);
    }

    @Override // okio.BufferedSource
    public boolean rangeEquals(long j, ByteString byteString) {
        return rangeEquals(j, byteString, 0, byteString.getSize$external__okio__android_common__okio_lib());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), segment.limit - segment.pos);
        byteBuffer.put(segment.data, segment.pos, iMin);
        int i = segment.pos + iMin;
        segment.pos = i;
        this.size -= iMin;
        if (i == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public ByteString readByteString() {
        return readByteString(this.size);
    }

    @Override // okio.BufferedSource
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final Buffer writeTo(OutputStream outputStream) {
        return writeTo(outputStream, this.size);
    }

    @Override // okio.BufferedSource, okio.Source
    public long read(Buffer buffer, long j) {
        if (j >= 0) {
            long j2 = this.size;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            buffer.write(this, j);
            return j;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
        return 0L;
    }

    public final Buffer readFrom(InputStream inputStream, long j) throws IOException {
        if (j >= 0) {
            readFrom(inputStream, j, false);
            return this;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
        return null;
    }

    public final Buffer readFrom(InputStream inputStream) throws IOException {
        readFrom(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeString(String str, Charset charset) {
        return writeString(str, 0, str.length(), charset);
    }

    public final ByteString snapshot() {
        long j = this.size;
        if (j <= 2147483647L) {
            return snapshot((int) j);
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "size > Int.MAX_VALUE: "));
        return null;
    }

    @Override // okio.BufferedSource
    public String readString(Charset charset) {
        return readString(this.size, charset);
    }

    public final Buffer copyTo(OutputStream outputStream) {
        return copyTo(outputStream, 0L, this.size);
    }

    public final Buffer copyTo(OutputStream outputStream, long j) {
        return copyTo(outputStream, j, this.size - j);
    }

    public final Buffer copyTo(OutputStream outputStream, long j, long j2) throws IOException {
        long j3 = j;
        SegmentedByteString.checkOffsetAndCount(this.size, j3, j2);
        if (j2 != 0) {
            Segment segment = this.head;
            while (true) {
                segment.getClass();
                int i = segment.limit;
                int i2 = segment.pos;
                if (j3 < i - i2) {
                    break;
                }
                j3 -= i - i2;
                segment = segment.next;
            }
            Segment segment2 = segment;
            long j4 = j2;
            while (j4 > 0) {
                segment2.getClass();
                int i3 = (int) (segment2.pos + j3);
                int iMin = (int) Math.min(segment2.limit - i3, j4);
                outputStream.write(segment2.data, i3, iMin);
                j4 -= iMin;
                segment2 = segment2.next;
                j3 = 0;
            }
        }
        return this;
    }

    public final Buffer copyTo(Buffer buffer, long j) {
        return copyTo(buffer, j, this.size - j);
    }

    @Override // okio.BufferedSource
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSink
    public Buffer write(ByteString byteString) {
        byteString.write$external__okio__android_common__okio_lib(this, 0, byteString.getSize$external__okio__android_common__okio_lib());
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(1);
            int iMin = Math.min(i, 8192 - segmentWritableSegment$external__okio__android_common__okio_lib.limit);
            byteBuffer.get(segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit, iMin);
            i -= iMin;
            segmentWritableSegment$external__okio__android_common__okio_lib.limit += iMin;
        }
        this.size += iRemaining;
        return iRemaining;
    }

    @Override // okio.BufferedSink
    public Buffer write(ByteString byteString, int i, int i2) {
        byteString.write$external__okio__android_common__okio_lib(this, i, i2);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer write(byte[] bArr) {
        return write(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSink
    public Buffer write(byte[] bArr, int i, int i2) {
        long j = i2;
        SegmentedByteString.checkOffsetAndCount(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            Segment segmentWritableSegment$external__okio__android_common__okio_lib = writableSegment$external__okio__android_common__okio_lib(1);
            int iMin = Math.min(i3 - i, 8192 - segmentWritableSegment$external__okio__android_common__okio_lib.limit);
            int i4 = i + iMin;
            ArraysKt___ArraysJvmKt.copyInto(bArr, segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit, i, i4);
            segmentWritableSegment$external__okio__android_common__okio_lib.limit += iMin;
            i = i4;
        }
        setSize$external__okio__android_common__okio_lib(this.size + j);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer write(Source source, long j) throws EOFException {
        while (j > 0) {
            long j2 = source.read(this, j);
            if (j2 == -1) {
                Path$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            j -= j2;
        }
        return this;
    }

    public final long indexOf(long j, long j2) {
        Segment segment;
        long j3 = 0;
        if (0 <= j && j <= j2) {
            long j4 = this.size;
            if (j2 > j4) {
                j2 = j4;
            }
            if (j == j2 || (segment = this.head) == null) {
                return -1L;
            }
            if (j4 - j < j) {
                while (j4 > j) {
                    segment = segment.prev;
                    segment.getClass();
                    j4 -= segment.limit - segment.pos;
                }
                while (j4 < j2) {
                    byte[] bArr = segment.data;
                    int iMin = (int) Math.min(segment.limit, (segment.pos + j2) - j4);
                    for (int i = (int) ((segment.pos + j) - j4); i < iMin; i++) {
                        if (bArr[i] == 10) {
                            return (i - segment.pos) + j4;
                        }
                    }
                    j4 += segment.limit - segment.pos;
                    segment = segment.next;
                    segment.getClass();
                    j = j4;
                }
                return -1L;
            }
            while (true) {
                long j5 = (segment.limit - segment.pos) + j3;
                if (j5 > j) {
                    break;
                }
                segment = segment.next;
                segment.getClass();
                j3 = j5;
            }
            while (j3 < j2) {
                byte[] bArr2 = segment.data;
                int iMin2 = (int) Math.min(segment.limit, (segment.pos + j2) - j3);
                for (int i2 = (int) ((segment.pos + j) - j3); i2 < iMin2; i2++) {
                    if (bArr2[i2] == 10) {
                        return (i2 - segment.pos) + j3;
                    }
                }
                j3 += segment.limit - segment.pos;
                segment = segment.next;
                segment.getClass();
                j = j3;
            }
            return -1L;
        }
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(this.size, "size=", " fromIndex=");
        sbM.append(j);
        sbM.append(" toIndex=");
        sbM.append(j2);
        throw new IllegalArgumentException(sbM.toString().toString());
    }

    @Override // okio.BufferedSource
    public long indexOf(ByteString byteString) {
        return indexOf(byteString, 0L);
    }

    @Override // okio.BufferedSource
    public long indexOfElement(ByteString byteString) {
        return indexOfElement(byteString, 0L);
    }

    @Override // okio.BufferedSink
    public Buffer writeUtf8(String str) {
        return writeUtf8(str, 0, str.length());
    }
}
