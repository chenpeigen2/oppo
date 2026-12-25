package okio;

import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CipherSink implements Sink {
    public final int blockSize;
    private final Cipher cipher;
    public boolean closed;
    private final BufferedSink sink;

    public CipherSink(BufferedSink bufferedSink, Cipher cipher) {
        this.sink = bufferedSink;
        this.cipher = cipher;
        int blockSize = cipher.getBlockSize();
        this.blockSize = blockSize;
        if (blockSize > 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) cipher, "Block cipher required ");
        throw null;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.closed) {
            return;
        }
        this.closed = true;
        int outputSize = this.cipher.getOutputSize(0);
        Throwable th = null;
        if (outputSize != 0) {
            BufferedSink bufferedSink = this.sink;
            if (outputSize > 8192) {
                try {
                    bufferedSink.write(this.cipher.doFinal());
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                Buffer buffer = bufferedSink.getBuffer();
                Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(outputSize);
                try {
                    int iDoFinal = this.cipher.doFinal(segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit);
                    segmentWritableSegment$external__okio__android_common__okio_lib.limit += iDoFinal;
                    buffer.setSize$external__okio__android_common__okio_lib(buffer.size + iDoFinal);
                } catch (Throwable th3) {
                    th = th3;
                }
                if (segmentWritableSegment$external__okio__android_common__okio_lib.pos == segmentWritableSegment$external__okio__android_common__okio_lib.limit) {
                    buffer.head = segmentWritableSegment$external__okio__android_common__okio_lib.pop();
                    SegmentPool.recycle(segmentWritableSegment$external__okio__android_common__okio_lib);
                }
            }
        }
        try {
            this.sink.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
        this.sink.flush();
    }

    public final Cipher getCipher() {
        return this.cipher;
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return this.sink.timeout();
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) throws ShortBufferException {
        int i;
        SegmentedByteString.checkOffsetAndCount(buffer.size, 0L, j);
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return;
        }
        for (long j2 = j; j2 > 0; j2 -= i) {
            Segment segment = buffer.head;
            segment.getClass();
            int iMin = (int) Math.min(j2, segment.limit - segment.pos);
            Buffer buffer2 = this.sink.getBuffer();
            int outputSize = this.cipher.getOutputSize(iMin);
            i = iMin;
            while (true) {
                if (outputSize > 8192) {
                    int i2 = this.blockSize;
                    if (i <= i2) {
                        this.sink.write(this.cipher.update(buffer.readByteArray(j2)));
                        i = (int) j2;
                        break;
                    } else {
                        i -= i2;
                        outputSize = this.cipher.getOutputSize(i);
                    }
                } else {
                    Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer2.writableSegment$external__okio__android_common__okio_lib(outputSize);
                    int iUpdate = this.cipher.update(segment.data, segment.pos, i, segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit);
                    segmentWritableSegment$external__okio__android_common__okio_lib.limit += iUpdate;
                    buffer2.setSize$external__okio__android_common__okio_lib(buffer2.size + iUpdate);
                    if (segmentWritableSegment$external__okio__android_common__okio_lib.pos == segmentWritableSegment$external__okio__android_common__okio_lib.limit) {
                        buffer2.head = segmentWritableSegment$external__okio__android_common__okio_lib.pop();
                        SegmentPool.recycle(segmentWritableSegment$external__okio__android_common__okio_lib);
                    }
                    this.sink.emitCompleteSegments();
                    buffer.setSize$external__okio__android_common__okio_lib(buffer.size - i);
                    int i3 = segment.pos + i;
                    segment.pos = i3;
                    if (i3 == segment.limit) {
                        buffer.head = segment.pop();
                        SegmentPool.recycle(segment);
                    }
                }
            }
        }
    }
}
