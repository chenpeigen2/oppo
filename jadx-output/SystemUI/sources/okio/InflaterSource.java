package okio;

import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class InflaterSource implements Source {
    public int bufferBytesHeldByInflater;
    public boolean closed;
    private final Inflater inflater;
    private final BufferedSource source;

    public InflaterSource(BufferedSource bufferedSource, Inflater inflater) {
        this.source = bufferedSource;
        this.inflater = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.inflater.end();
        this.closed = true;
        this.source.close();
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws DataFormatException, IOException {
        do {
            long orInflate = readOrInflate(buffer, j);
            if (orInflate > 0) {
                return orInflate;
            }
            if (this.inflater.finished() || this.inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.source.exhausted());
        throw new EOFException("source exhausted prematurely");
    }

    public final long readOrInflate(Buffer buffer, long j) throws DataFormatException, IOException {
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.closed) {
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(1);
                int iMin = (int) Math.min(j, 8192 - segmentWritableSegment$external__okio__android_common__okio_lib.limit);
                if (this.inflater.needsInput() && !this.source.exhausted()) {
                    Segment segment = this.source.getBuffer().head;
                    segment.getClass();
                    int i = segment.limit;
                    int i2 = segment.pos;
                    int i3 = i - i2;
                    this.bufferBytesHeldByInflater = i3;
                    this.inflater.setInput(segment.data, i2, i3);
                }
                int iInflate = this.inflater.inflate(segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit, iMin);
                int i4 = this.bufferBytesHeldByInflater;
                if (i4 != 0) {
                    int remaining = i4 - this.inflater.getRemaining();
                    this.bufferBytesHeldByInflater -= remaining;
                    this.source.skip(remaining);
                }
                if (iInflate > 0) {
                    segmentWritableSegment$external__okio__android_common__okio_lib.limit += iInflate;
                    long j2 = iInflate;
                    buffer.setSize$external__okio__android_common__okio_lib(buffer.size + j2);
                    return j2;
                }
                if (segmentWritableSegment$external__okio__android_common__okio_lib.pos == segmentWritableSegment$external__okio__android_common__okio_lib.limit) {
                    buffer.head = segmentWritableSegment$external__okio__android_common__okio_lib.pop();
                    SegmentPool.recycle(segmentWritableSegment$external__okio__android_common__okio_lib);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.source.timeout();
    }

    public InflaterSource(Source source, Inflater inflater) {
        this(Okio.buffer(source), inflater);
    }
}
