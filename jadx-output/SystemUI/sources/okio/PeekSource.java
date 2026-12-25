package okio;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PeekSource implements Source {
    private final Buffer buffer;
    public boolean closed;
    public int expectedPos;
    private Segment expectedSegment;
    public long pos;
    private final BufferedSource upstream;

    public PeekSource(BufferedSource bufferedSource) {
        this.upstream = bufferedSource;
        Buffer buffer = bufferedSource.getBuffer();
        this.buffer = buffer;
        Segment segment = buffer.head;
        this.expectedSegment = segment;
        this.expectedPos = segment != null ? segment.pos : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.closed = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(okio.Buffer r9, long r10) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L66
            boolean r3 = r8.closed
            if (r3 != 0) goto L60
            okio.Segment r3 = r8.expectedSegment
            if (r3 == 0) goto L24
            okio.Buffer r4 = r8.buffer
            okio.Segment r4 = r4.head
            if (r3 != r4) goto L1e
            int r3 = r8.expectedPos
            r4.getClass()
            int r4 = r4.pos
            if (r3 != r4) goto L1e
            goto L24
        L1e:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r0
        L24:
            if (r2 != 0) goto L27
            return r0
        L27:
            okio.BufferedSource r0 = r8.upstream
            long r1 = r8.pos
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L37
            r8 = -1
            return r8
        L37:
            okio.Segment r0 = r8.expectedSegment
            if (r0 != 0) goto L47
            okio.Buffer r0 = r8.buffer
            okio.Segment r0 = r0.head
            if (r0 == 0) goto L47
            r8.expectedSegment = r0
            int r0 = r0.pos
            r8.expectedPos = r0
        L47:
            okio.Buffer r0 = r8.buffer
            long r0 = r0.size
            long r2 = r8.pos
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            okio.Buffer r2 = r8.buffer
            long r4 = r8.pos
            r3 = r9
            r2.copyTo(r3, r4, r6)
            long r9 = r8.pos
            long r9 = r9 + r6
            r8.pos = r9
            return r6
        L60:
            java.lang.String r8 = "closed"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r0
        L66:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0.m(r10, r8)
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.PeekSource.read(okio.Buffer, long):long");
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.upstream.timeout();
    }
}
