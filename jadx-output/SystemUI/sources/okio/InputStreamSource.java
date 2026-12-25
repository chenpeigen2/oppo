package okio;

import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class InputStreamSource implements Source {
    private final InputStream input;
    private final Timeout timeout;

    public InputStreamSource(InputStream inputStream, Timeout timeout) {
        this.input = inputStream;
        this.timeout = timeout;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.input.close();
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
            return 0L;
        }
        try {
            this.timeout.throwIfReached();
            Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(1);
            int i = this.input.read(segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit, (int) Math.min(j, 8192 - segmentWritableSegment$external__okio__android_common__okio_lib.limit));
            if (i != -1) {
                segmentWritableSegment$external__okio__android_common__okio_lib.limit += i;
                long j2 = i;
                buffer.setSize$external__okio__android_common__okio_lib(buffer.size + j2);
                return j2;
            }
            if (segmentWritableSegment$external__okio__android_common__okio_lib.pos != segmentWritableSegment$external__okio__android_common__okio_lib.limit) {
                return -1L;
            }
            buffer.head = segmentWritableSegment$external__okio__android_common__okio_lib.pop();
            SegmentPool.recycle(segmentWritableSegment$external__okio__android_common__okio_lib);
            return -1L;
        } catch (AssertionError e) {
            if (Okio.isAndroidGetsocknameError(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.timeout;
    }

    public String toString() {
        return "source(" + this.input + ")";
    }
}
