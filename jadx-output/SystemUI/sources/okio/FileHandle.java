package okio;

import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import java.io.Closeable;
import java.io.EOFException;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class FileHandle implements Closeable {
    public boolean closed;
    private final ReentrantLock lock = _JvmPlatformKt.newLock();
    public int openStreamCount;
    public final boolean readWrite;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FileHandleSink implements Sink {
        public boolean closed;
        private final FileHandle fileHandle;
        public long position;

        public FileHandleSink(FileHandle fileHandle, long j) {
            this.fileHandle = fileHandle;
            this.position = j;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            ReentrantLock lock = this.fileHandle.getLock();
            lock.lock();
            try {
                FileHandle fileHandle = this.fileHandle;
                int i = fileHandle.openStreamCount - 1;
                fileHandle.openStreamCount = i;
                if (i == 0) {
                    if (fileHandle.closed) {
                        lock.unlock();
                        this.fileHandle.protectedClose();
                    }
                }
            } finally {
                lock.unlock();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() {
            if (this.closed) {
                Path$$ExternalSyntheticBUOutline0.m$1("closed");
            } else {
                this.fileHandle.protectedFlush();
            }
        }

        public final boolean getClosed() {
            return this.closed;
        }

        public final FileHandle getFileHandle() {
            return this.fileHandle;
        }

        public final long getPosition() {
            return this.position;
        }

        public final void setClosed(boolean z) {
            this.closed = z;
        }

        public final void setPosition(long j) {
            this.position = j;
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return Timeout.NONE;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j) {
            if (this.closed) {
                Path$$ExternalSyntheticBUOutline0.m$1("closed");
            } else {
                this.fileHandle.writeNoCloseCheck(this.position, buffer, j);
                this.position += j;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FileHandleSource implements Source {
        public boolean closed;
        private final FileHandle fileHandle;
        public long position;

        public FileHandleSource(FileHandle fileHandle, long j) {
            this.fileHandle = fileHandle;
            this.position = j;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            ReentrantLock lock = this.fileHandle.getLock();
            lock.lock();
            try {
                FileHandle fileHandle = this.fileHandle;
                int i = fileHandle.openStreamCount - 1;
                fileHandle.openStreamCount = i;
                if (i == 0) {
                    if (fileHandle.closed) {
                        lock.unlock();
                        this.fileHandle.protectedClose();
                    }
                }
            } finally {
                lock.unlock();
            }
        }

        public final boolean getClosed() {
            return this.closed;
        }

        public final FileHandle getFileHandle() {
            return this.fileHandle;
        }

        public final long getPosition() {
            return this.position;
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) {
            if (this.closed) {
                Path$$ExternalSyntheticBUOutline0.m$1("closed");
                return 0L;
            }
            long noCloseCheck = this.fileHandle.readNoCloseCheck(this.position, buffer, j);
            if (noCloseCheck != -1) {
                this.position += noCloseCheck;
            }
            return noCloseCheck;
        }

        public final void setClosed(boolean z) {
            this.closed = z;
        }

        public final void setPosition(long j) {
            this.position = j;
        }

        @Override // okio.Source
        public Timeout timeout() {
            return Timeout.NONE;
        }
    }

    public FileHandle(boolean z) {
        this.readWrite = z;
    }

    public final Sink appendingSink() {
        return sink(size());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                return;
            }
            this.closed = true;
            if (this.openStreamCount != 0) {
                return;
            }
            reentrantLock.unlock();
            protectedClose();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ReentrantLock getLock() {
        return this.lock;
    }

    public final boolean getReadWrite() {
        return this.readWrite;
    }

    public final long position(Source source) {
        long j;
        if (source instanceof RealBufferedSource) {
            RealBufferedSource realBufferedSource = (RealBufferedSource) source;
            j = realBufferedSource.bufferField.size;
            source = realBufferedSource.source;
        } else {
            j = 0;
        }
        if (!(source instanceof FileHandleSource) || ((FileHandleSource) source).getFileHandle() != this) {
            Path$$ExternalSyntheticBUOutline0.m("source was not created by this FileHandle");
            return 0L;
        }
        FileHandleSource fileHandleSource = (FileHandleSource) source;
        if (!fileHandleSource.getClosed()) {
            return fileHandleSource.getPosition() - j;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("closed");
        return 0L;
    }

    public abstract void protectedClose();

    public abstract void protectedFlush();

    public abstract int protectedRead(long j, byte[] bArr, int i, int i2);

    public abstract long protectedSize();

    public abstract void protectedWrite(long j, byte[] bArr, int i, int i2);

    public final int read(long j, byte[] bArr, int i, int i2) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            return protectedRead(j, bArr, i, i2);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long readNoCloseCheck(long j, Buffer buffer, long j2) {
        if (j2 < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j2, "byteCount < 0: "));
            return 0L;
        }
        long j3 = j2 + j;
        long j4 = j;
        while (true) {
            if (j4 >= j3) {
                break;
            }
            Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(1);
            int iProtectedRead = protectedRead(j4, segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit, (int) Math.min(j3 - j4, 8192 - r7));
            if (iProtectedRead == -1) {
                if (segmentWritableSegment$external__okio__android_common__okio_lib.pos == segmentWritableSegment$external__okio__android_common__okio_lib.limit) {
                    buffer.head = segmentWritableSegment$external__okio__android_common__okio_lib.pop();
                    SegmentPool.recycle(segmentWritableSegment$external__okio__android_common__okio_lib);
                }
                if (j == j4) {
                    return -1L;
                }
            } else {
                segmentWritableSegment$external__okio__android_common__okio_lib.limit += iProtectedRead;
                long j5 = iProtectedRead;
                j4 += j5;
                buffer.setSize$external__okio__android_common__okio_lib(buffer.size + j5);
            }
        }
        return j4 - j;
    }

    public final void reposition(Source source, long j) throws EOFException {
        if (!(source instanceof RealBufferedSource)) {
            if (source instanceof FileHandleSource) {
                FileHandleSource fileHandleSource = (FileHandleSource) source;
                if (fileHandleSource.getFileHandle() == this) {
                    if (fileHandleSource.getClosed()) {
                        Path$$ExternalSyntheticBUOutline0.m$1("closed");
                        return;
                    } else {
                        fileHandleSource.setPosition(j);
                        return;
                    }
                }
            }
            Path$$ExternalSyntheticBUOutline0.m("source was not created by this FileHandle");
            return;
        }
        RealBufferedSource realBufferedSource = (RealBufferedSource) source;
        Source source2 = realBufferedSource.source;
        if (source2 instanceof FileHandleSource) {
            FileHandleSource fileHandleSource2 = (FileHandleSource) source2;
            if (fileHandleSource2.getFileHandle() == this) {
                if (fileHandleSource2.getClosed()) {
                    Path$$ExternalSyntheticBUOutline0.m$1("closed");
                    return;
                }
                long j2 = realBufferedSource.bufferField.size;
                long position = j - (fileHandleSource2.getPosition() - j2);
                if (0 <= position && position < j2) {
                    realBufferedSource.skip(position);
                    return;
                }
                Buffer buffer = realBufferedSource.bufferField;
                buffer.skip(buffer.size);
                fileHandleSource2.setPosition(j);
                return;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m("source was not created by this FileHandle");
    }

    public final Sink sink(long j) {
        if (!this.readWrite) {
            Path$$ExternalSyntheticBUOutline0.m$1("file handle is read-only");
            return null;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            this.openStreamCount++;
            reentrantLock.unlock();
            return new FileHandleSink(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            return protectedSize();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Source source(long j) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            this.openStreamCount++;
            reentrantLock.unlock();
            return new FileHandleSource(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void write(long j, byte[] bArr, int i, int i2) {
        if (!this.readWrite) {
            Path$$ExternalSyntheticBUOutline0.m$1("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            protectedWrite(j, bArr, i, i2);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void writeNoCloseCheck(long j, Buffer buffer, long j2) {
        SegmentedByteString.checkOffsetAndCount(buffer.size, 0L, j2);
        long j3 = j + j2;
        long j4 = j;
        while (j4 < j3) {
            Segment segment = buffer.head;
            segment.getClass();
            int iMin = (int) Math.min(j3 - j4, segment.limit - segment.pos);
            FileHandle fileHandle = this;
            fileHandle.protectedWrite(j4, segment.data, segment.pos, iMin);
            segment.pos += iMin;
            long j5 = iMin;
            j4 += j5;
            buffer.setSize$external__okio__android_common__okio_lib(buffer.size - j5);
            if (segment.pos == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
            this = fileHandle;
        }
    }

    public final long read(long j, Buffer buffer, long j2) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.closed) {
                reentrantLock.unlock();
                return readNoCloseCheck(j, buffer, j2);
            }
            throw new IllegalStateException("closed");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void write(long j, Buffer buffer, long j2) {
        if (this.readWrite) {
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                if (!this.closed) {
                    reentrantLock.unlock();
                    writeNoCloseCheck(j, buffer, j2);
                    return;
                }
                throw new IllegalStateException("closed");
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m$1("file handle is read-only");
    }

    public final long position(Sink sink) {
        long j;
        if (sink instanceof RealBufferedSink) {
            RealBufferedSink realBufferedSink = (RealBufferedSink) sink;
            j = realBufferedSink.bufferField.size;
            sink = realBufferedSink.sink;
        } else {
            j = 0;
        }
        if ((sink instanceof FileHandleSink) && ((FileHandleSink) sink).getFileHandle() == this) {
            FileHandleSink fileHandleSink = (FileHandleSink) sink;
            if (!fileHandleSink.getClosed()) {
                return fileHandleSink.getPosition() + j;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("closed");
            return 0L;
        }
        Path$$ExternalSyntheticBUOutline0.m("sink was not created by this FileHandle");
        return 0L;
    }

    public final void reposition(Sink sink, long j) {
        if (sink instanceof RealBufferedSink) {
            RealBufferedSink realBufferedSink = (RealBufferedSink) sink;
            Sink sink2 = realBufferedSink.sink;
            if ((sink2 instanceof FileHandleSink) && ((FileHandleSink) sink2).getFileHandle() == this) {
                FileHandleSink fileHandleSink = (FileHandleSink) sink2;
                if (!fileHandleSink.getClosed()) {
                    realBufferedSink.emit();
                    fileHandleSink.setPosition(j);
                    return;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m$1("closed");
                    return;
                }
            }
            Path$$ExternalSyntheticBUOutline0.m("sink was not created by this FileHandle");
            return;
        }
        if ((sink instanceof FileHandleSink) && ((FileHandleSink) sink).getFileHandle() == this) {
            FileHandleSink fileHandleSink2 = (FileHandleSink) sink;
            if (!fileHandleSink2.getClosed()) {
                fileHandleSink2.setPosition(j);
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("closed");
                return;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m("sink was not created by this FileHandle");
    }
}
