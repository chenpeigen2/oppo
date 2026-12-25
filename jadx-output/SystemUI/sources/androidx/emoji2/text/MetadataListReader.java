package androidx.emoji2.text;

import androidx.emoji2.text.flatbuffer.MetadataList;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MetadataListReader {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ByteBufferReader implements OpenTypeReader {
        public ByteBuffer mByteBuffer;

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            return this.mByteBuffer.position();
        }

        public final void skip(int i) {
            ByteBuffer byteBuffer = this.mByteBuffer;
            byteBuffer.position(byteBuffer.position() + i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OffsetInfo {
        public long mLength;
        public long mStartOffset;

        public long getLength() {
            return this.mLength;
        }

        public long getStartOffset() {
            return this.mStartOffset;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OpenTypeReader {
        long getPosition();
    }

    public static MetadataList read(ByteBuffer byteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        ByteBufferReader byteBufferReader = new ByteBufferReader();
        byteBufferReader.mByteBuffer = byteBufferDuplicate;
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        VarHandle.storeStoreFence();
        byteBufferReader.skip(4);
        int i = byteBufferDuplicate.getShort() & 65535;
        String str = "Cannot read metadata.";
        if (i > 100) {
            Path$$ExternalSyntheticBUOutline0.m$2("Cannot read metadata.");
            return null;
        }
        byteBufferReader.skip(6);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                j = -1;
                break;
            }
            int i4 = byteBufferReader.mByteBuffer.getInt();
            byteBufferReader.skip(4);
            j = byteBufferReader.mByteBuffer.getInt() & 4294967295L;
            byteBufferReader.skip(4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j != -1) {
            byteBufferReader.skip((int) (j - byteBufferReader.getPosition()));
            byteBufferReader.skip(12);
            long j2 = byteBufferReader.mByteBuffer.getInt() & 4294967295L;
            while (i2 < j2) {
                int i5 = byteBufferReader.mByteBuffer.getInt();
                long j3 = byteBufferReader.mByteBuffer.getInt() & 4294967295L;
                String str2 = str;
                long j4 = byteBufferReader.mByteBuffer.getInt() & 4294967295L;
                if (1164798569 == i5 || 1701669481 == i5) {
                    OffsetInfo offsetInfo = new OffsetInfo();
                    offsetInfo.mStartOffset = j3 + j;
                    offsetInfo.mLength = j4;
                    VarHandle.storeStoreFence();
                    byteBufferDuplicate.position((int) offsetInfo.getStartOffset());
                    MetadataList metadataList = new MetadataList();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    metadataList.bb = byteBufferDuplicate;
                    metadataList.bb_pos = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    metadataList.vtable_start = i6;
                    metadataList.vtable_size = metadataList.bb.getShort(i6);
                    return metadataList;
                }
                i2++;
                str = str2;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m$2(str);
        return null;
    }
}
