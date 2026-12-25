package okio;

import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import java.io.IOException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CipherSource implements Source {
    public final int blockSize;
    private final Buffer buffer;
    private final Cipher cipher;
    public boolean closed;

    /* renamed from: final, reason: not valid java name */
    public boolean f125final;
    private final BufferedSource source;

    public CipherSource(BufferedSource bufferedSource, Cipher cipher) {
        this.source = bufferedSource;
        this.cipher = cipher;
        int blockSize = cipher.getBlockSize();
        this.blockSize = blockSize;
        this.buffer = new Buffer();
        if (blockSize > 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) cipher, "Block cipher required ");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.closed = true;
        this.source.close();
    }

    public final Cipher getCipher() {
        return this.cipher;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        while (true) {
            if (this.buffer.size != 0 || this.f125final) {
                break;
            }
            if (this.source.exhausted()) {
                this.f125final = true;
                int outputSize = this.cipher.getOutputSize(0);
                if (outputSize != 0) {
                    Segment segmentWritableSegment$external__okio__android_common__okio_lib = this.buffer.writableSegment$external__okio__android_common__okio_lib(outputSize);
                    int iDoFinal = this.cipher.doFinal(segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.pos);
                    segmentWritableSegment$external__okio__android_common__okio_lib.limit += iDoFinal;
                    Buffer buffer2 = this.buffer;
                    buffer2.setSize$external__okio__android_common__okio_lib(buffer2.size + iDoFinal);
                    if (segmentWritableSegment$external__okio__android_common__okio_lib.pos == segmentWritableSegment$external__okio__android_common__okio_lib.limit) {
                        this.buffer.head = segmentWritableSegment$external__okio__android_common__okio_lib.pop();
                        SegmentPool.recycle(segmentWritableSegment$external__okio__android_common__okio_lib);
                    }
                }
            } else {
                Segment segment = this.source.getBuffer().head;
                segment.getClass();
                int i = segment.limit - segment.pos;
                int outputSize2 = this.cipher.getOutputSize(i);
                int i2 = i;
                while (true) {
                    if (outputSize2 > 8192) {
                        int i3 = this.blockSize;
                        if (i2 <= i3) {
                            this.f125final = true;
                            this.buffer.write(this.cipher.doFinal(this.source.readByteArray()));
                            break;
                        }
                        i2 -= i3;
                        outputSize2 = this.cipher.getOutputSize(i2);
                    } else {
                        Segment segmentWritableSegment$external__okio__android_common__okio_lib2 = this.buffer.writableSegment$external__okio__android_common__okio_lib(outputSize2);
                        int iUpdate = this.cipher.update(segment.data, segment.pos, i2, segmentWritableSegment$external__okio__android_common__okio_lib2.data, segmentWritableSegment$external__okio__android_common__okio_lib2.pos);
                        this.source.skip(i2);
                        segmentWritableSegment$external__okio__android_common__okio_lib2.limit += iUpdate;
                        Buffer buffer3 = this.buffer;
                        buffer3.setSize$external__okio__android_common__okio_lib(buffer3.size + iUpdate);
                        if (segmentWritableSegment$external__okio__android_common__okio_lib2.pos == segmentWritableSegment$external__okio__android_common__okio_lib2.limit) {
                            this.buffer.head = segmentWritableSegment$external__okio__android_common__okio_lib2.pop();
                            SegmentPool.recycle(segmentWritableSegment$external__okio__android_common__okio_lib2);
                        }
                    }
                }
            }
        }
        return this.buffer.read(buffer, j);
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.source.timeout();
    }
}
