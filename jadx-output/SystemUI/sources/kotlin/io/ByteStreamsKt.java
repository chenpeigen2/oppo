package kotlin.io;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.ByteIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ByteStreamsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.io.ByteStreamsKt$iterator$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 extends ByteIterator {
        public /* synthetic */ BufferedInputStream $this_iterator;
        public boolean finished;
        public int nextByte;
        public boolean nextPrepared;

        public final boolean getFinished() {
            return this.finished;
        }

        public final int getNextByte() {
            return this.nextByte;
        }

        public final boolean getNextPrepared() {
            return this.nextPrepared;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() throws IOException {
            prepareNext();
            return !this.finished;
        }

        @Override // kotlin.collections.ByteIterator
        public final byte nextByte() throws IOException {
            prepareNext();
            if (this.finished) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Input stream is over.");
                return (byte) 0;
            }
            byte b = (byte) this.nextByte;
            this.nextPrepared = false;
            return b;
        }

        public final void prepareNext() throws IOException {
            if (this.nextPrepared || this.finished) {
                return;
            }
            int i = this.$this_iterator.read();
            this.nextByte = i;
            this.nextPrepared = true;
            this.finished = i == -1;
        }

        public final void setFinished(boolean z) {
            this.finished = z;
        }

        public final void setNextByte(int i) {
            this.nextByte = i;
        }

        public final void setNextPrepared(boolean z) {
            this.nextPrepared = z;
        }
    }

    public static final long copyTo(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    public static /* synthetic */ long copyTo$default(InputStream inputStream, OutputStream outputStream) {
        return copyTo(inputStream, outputStream, 8192);
    }

    public static final ByteIterator iterator(BufferedInputStream bufferedInputStream) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_iterator = bufferedInputStream;
        anonymousClass1.nextByte = -1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final byte[] readBytes(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        copyTo$default(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    @Deprecated
    public static final byte[] readBytes(InputStream inputStream, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i, inputStream.available()));
        copyTo$default(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
