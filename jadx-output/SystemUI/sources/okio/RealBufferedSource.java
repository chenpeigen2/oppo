package okio;

import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RealBufferedSource implements BufferedSource {
    public final Buffer bufferField = new Buffer();
    public boolean closed;
    public final Source source;

    public RealBufferedSource(Source source) {
        this.source = source;
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer buffer() {
        return this.bufferField;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        Buffer buffer = this.bufferField;
        buffer.skip(buffer.size);
    }

    @Override // okio.BufferedSource
    public final boolean exhausted() {
        if (!this.closed) {
            return this.bufferField.exhausted() && this.source.read(this.bufferField, 8192L) == -1;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("closed");
        return false;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer getBuffer() {
        return this.bufferField;
    }

    public final long indexOf(long j, long j2) {
        long jMax = 0;
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return 0L;
        }
        if (0 > j2) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        while (jMax < j2) {
            long jIndexOf = this.bufferField.indexOf(jMax, j2);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            Buffer buffer = this.bufferField;
            long j3 = buffer.size;
            if (j3 >= j2 || this.source.read(buffer, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j3);
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public long indexOfElement(ByteString byteString, long j) {
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return 0L;
        }
        while (true) {
            long jIndexOfElement = this.bufferField.indexOfElement(byteString, j);
            if (jIndexOfElement != -1) {
                return jIndexOfElement;
            }
            Buffer buffer = this.bufferField;
            long j2 = buffer.size;
            if (this.source.read(buffer, 8192L) == -1) {
                return -1L;
            }
            j = Math.max(j, j2);
        }
    }

    @Override // okio.BufferedSource
    public InputStream inputStream() {
        return new InputStream() { // from class: okio.RealBufferedSource.inputStream.1
            @Override // java.io.InputStream
            public final int available() throws IOException {
                RealBufferedSource realBufferedSource = RealBufferedSource.this;
                if (!realBufferedSource.closed) {
                    return (int) Math.min(realBufferedSource.bufferField.size, 2147483647L);
                }
                Path$$ExternalSyntheticBUOutline0.m$2("closed");
                return 0;
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                RealBufferedSource.this.close();
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws IOException {
                if (RealBufferedSource.this.closed) {
                    Path$$ExternalSyntheticBUOutline0.m$2("closed");
                    return 0;
                }
                SegmentedByteString.checkOffsetAndCount(bArr.length, i, i2);
                RealBufferedSource realBufferedSource = RealBufferedSource.this;
                Buffer buffer = realBufferedSource.bufferField;
                if (buffer.size == 0 && realBufferedSource.source.read(buffer, 8192L) == -1) {
                    return -1;
                }
                return RealBufferedSource.this.bufferField.read(bArr, i, i2);
            }

            public final String toString() {
                return RealBufferedSource.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public final long transferTo(OutputStream outputStream) throws IOException {
                if (RealBufferedSource.this.closed) {
                    Path$$ExternalSyntheticBUOutline0.m$2("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    RealBufferedSource realBufferedSource = RealBufferedSource.this;
                    Buffer buffer = realBufferedSource.bufferField;
                    if (buffer.size == 0 && realBufferedSource.source.read(buffer, 8192L) == -1) {
                        return j;
                    }
                    Buffer buffer2 = RealBufferedSource.this.bufferField;
                    long j2 = buffer2.size;
                    j += j2;
                    buffer2.writeTo(outputStream, j2);
                }
            }

            @Override // java.io.InputStream
            public final int read() throws IOException {
                RealBufferedSource realBufferedSource = RealBufferedSource.this;
                if (!realBufferedSource.closed) {
                    Buffer buffer = realBufferedSource.bufferField;
                    if (buffer.size == 0 && realBufferedSource.source.read(buffer, 8192L) == -1) {
                        return -1;
                    }
                    return RealBufferedSource.this.bufferField.readByte() & FastPairConstants.GO_INTENT_NOT_SET;
                }
                Path$$ExternalSyntheticBUOutline0.m$2("closed");
                return 0;
            }
        };
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.closed;
    }

    @Override // okio.BufferedSource
    public BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public boolean rangeEquals(long j, ByteString byteString, int i, int i2) {
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return false;
        }
        if (j >= 0 && i >= 0 && i2 >= 0 && byteString.getSize$external__okio__android_common__okio_lib() - i >= i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = i3 + j;
                if (request(1 + j2) && this.bufferField.getByte(j2) == byteString.internalGet$external__okio__android_common__okio_lib(i + i3)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // okio.BufferedSource, okio.Source
    public long read(Buffer buffer, long j) {
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return 0L;
        }
        Buffer buffer2 = this.bufferField;
        if (buffer2.size == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.source.read(buffer2, 8192L) == -1) {
                return -1L;
            }
        }
        return this.bufferField.read(buffer, Math.min(j, this.bufferField.size));
    }

    @Override // okio.BufferedSource
    public long readAll(Sink sink) {
        Buffer buffer;
        long j = 0;
        while (true) {
            long j2 = this.source.read(this.bufferField, 8192L);
            buffer = this.bufferField;
            if (j2 == -1) {
                break;
            }
            long jCompleteSegmentByteCount = buffer.completeSegmentByteCount();
            if (jCompleteSegmentByteCount > 0) {
                j += jCompleteSegmentByteCount;
                sink.write(this.bufferField, jCompleteSegmentByteCount);
            }
        }
        long j3 = buffer.size;
        if (j3 <= 0) {
            return j;
        }
        long j4 = j + j3;
        sink.write(buffer, j3);
        return j4;
    }

    @Override // okio.BufferedSource
    public final byte readByte() throws EOFException {
        require(1L);
        return this.bufferField.readByte();
    }

    @Override // okio.BufferedSource
    public byte[] readByteArray() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readByteArray();
    }

    @Override // okio.BufferedSource
    public ByteString readByteString() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readByteString();
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] bArr) throws EOFException {
        try {
            require(bArr.length);
            this.bufferField.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                Buffer buffer = this.bufferField;
                long j = buffer.size;
                if (j <= 0) {
                    throw e;
                }
                int i2 = buffer.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // okio.BufferedSource
    public final int readIntLe() throws EOFException {
        require(4L);
        return this.bufferField.readIntLe();
    }

    @Override // okio.BufferedSource
    public final long readLongLe() throws EOFException {
        require(8L);
        return this.bufferField.readLongLe();
    }

    @Override // okio.BufferedSource
    public final short readShortLe() throws EOFException {
        require(2L);
        return this.bufferField.readShortLe();
    }

    @Override // okio.BufferedSource
    public String readString(Charset charset) {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readString(charset);
    }

    @Override // okio.BufferedSource
    public String readUtf8() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readUtf8();
    }

    @Override // okio.BufferedSource
    public String readUtf8Line() {
        long jIndexOf = indexOf(0L, Long.MAX_VALUE);
        Buffer buffer = this.bufferField;
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(buffer, jIndexOf);
        }
        long j = buffer.size;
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
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jIndexOf = indexOf(0L, j2);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this.bufferField, jIndexOf);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && this.bufferField.getByte(j2 - 1) == 13 && request(1 + j2) && this.bufferField.getByte(j2) == 10) {
            return okio.internal.Buffer.readUtf8Line(this.bufferField, j2);
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = this.bufferField;
        buffer2.copyTo(buffer, 0L, Math.min(32L, buffer2.size));
        StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(Math.min(this.bufferField.size, j), "\\n not found: limit=", " content=", buffer.readByteString().hex());
        sbM.append("…");
        throw new EOFException(sbM.toString());
    }

    @Override // okio.BufferedSource
    public final boolean request(long j) {
        Buffer buffer;
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
            return false;
        }
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return false;
        }
        do {
            buffer = this.bufferField;
            if (buffer.size >= j) {
                return true;
            }
        } while (this.source.read(buffer, 8192L) != -1);
        return false;
    }

    @Override // okio.BufferedSource
    public final void require(long j) throws EOFException {
        if (request(j)) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m();
    }

    @Override // okio.BufferedSource
    public int select(Options options) throws EOFException {
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return 0;
        }
        while (true) {
            int iSelectPrefix = okio.internal.Buffer.selectPrefix(this.bufferField, options, true);
            if (iSelectPrefix != -2) {
                if (iSelectPrefix != -1) {
                    this.bufferField.skip(options.getByteStrings$external__okio__android_common__okio_lib()[iSelectPrefix].getSize$external__okio__android_common__okio_lib());
                    return iSelectPrefix;
                }
            } else if (this.source.read(this.bufferField, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // okio.BufferedSource
    public final void skip(long j) {
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return;
        }
        while (j > 0) {
            Buffer buffer = this.bufferField;
            if (buffer.size == 0 && this.source.read(buffer, 8192L) == -1) {
                Path$$ExternalSyntheticBUOutline0.m();
                return;
            } else {
                long jMin = Math.min(j, this.bufferField.size);
                this.bufferField.skip(jMin);
                j -= jMin;
            }
        }
    }

    @Override // okio.BufferedSource, okio.Source
    public Timeout timeout() {
        return this.source.timeout();
    }

    public String toString() {
        return "buffer(" + this.source + ")";
    }

    @Override // okio.BufferedSource
    public byte[] readByteArray(long j) throws EOFException {
        require(j);
        return this.bufferField.readByteArray(j);
    }

    @Override // okio.BufferedSource
    public ByteString readByteString(long j) throws EOFException {
        require(j);
        return this.bufferField.readByteString(j);
    }

    @Override // okio.BufferedSource
    public String readString(long j, Charset charset) throws EOFException {
        require(j);
        return this.bufferField.readString(j, charset);
    }

    @Override // okio.BufferedSource
    public String readUtf8(long j) throws EOFException {
        require(j);
        return this.bufferField.readUtf8(j);
    }

    @Override // okio.BufferedSource
    public void readFully(Buffer buffer, long j) throws EOFException {
        try {
            require(j);
            this.bufferField.readFully(buffer, j);
        } catch (EOFException e) {
            buffer.writeAll(this.bufferField);
            throw e;
        }
    }

    @Override // okio.BufferedSource
    public long indexOfElement(ByteString byteString) {
        return indexOfElement(byteString, 0L);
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
    public boolean rangeEquals(long j, ByteString byteString) {
        return rangeEquals(j, byteString, 0, byteString.getSize$external__okio__android_common__okio_lib());
    }

    @Override // okio.BufferedSource
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSource
    public int read(byte[] bArr, int i, int i2) {
        long j = i2;
        SegmentedByteString.checkOffsetAndCount(bArr.length, i, j);
        Buffer buffer = this.bufferField;
        if (buffer.size == 0) {
            if (i2 == 0) {
                return 0;
            }
            if (this.source.read(buffer, 8192L) == -1) {
                return -1;
            }
        }
        return this.bufferField.read(bArr, i, (int) Math.min(j, this.bufferField.size));
    }

    @Override // okio.BufferedSource
    public long indexOf(ByteString byteString) {
        return indexOf(byteString, 0L);
    }

    @Override // okio.BufferedSource
    public long indexOf(ByteString byteString, long j) {
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return 0L;
        }
        while (true) {
            long jIndexOf = this.bufferField.indexOf(byteString, j);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            Buffer buffer = this.bufferField;
            long j2 = buffer.size;
            if (this.source.read(buffer, 8192L) == -1) {
                return -1L;
            }
            j = Math.max(j, (j2 - byteString.getSize$external__okio__android_common__okio_lib()) + 1);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        Buffer buffer = this.bufferField;
        if (buffer.size == 0 && this.source.read(buffer, 8192L) == -1) {
            return -1;
        }
        return this.bufferField.read(byteBuffer);
    }

    @Override // okio.BufferedSource
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }
}
