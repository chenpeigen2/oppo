package okio.internal;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.heytap.accessory.bean.BtDirectAdvertiseSetting;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.io.EOFException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function2;
import okio.Buffer;
import okio.ByteString;
import okio.C2373SegmentedByteString;
import okio.Options;
import okio.Path$$ExternalSyntheticBUOutline0;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio._JvmPlatformKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: okio.internal.-Buffer, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class Buffer {
    private static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    private static final long[] DigitCountToLargestValue = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    public static final int access$countDigitsIn(long j) {
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        return iNumberOfLeadingZeros + (j > DigitCountToLargestValue[iNumberOfLeadingZeros] ? 1 : 0);
    }

    public static final void commonClear(okio.Buffer buffer) throws EOFException {
        buffer.skip(buffer.size);
    }

    public static final void commonClose(Buffer.UnsafeCursor unsafeCursor) {
        if (unsafeCursor.buffer == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("not attached to a buffer");
            return;
        }
        unsafeCursor.buffer = null;
        unsafeCursor.setSegment$external__okio__android_common__okio_lib(null);
        unsafeCursor.offset = -1L;
        unsafeCursor.data = null;
        unsafeCursor.start = -1;
        unsafeCursor.end = -1;
    }

    public static final long commonCompleteSegmentByteCount(okio.Buffer buffer) {
        long j = buffer.size;
        if (j == 0) {
            return 0L;
        }
        Segment segment = buffer.head;
        segment.getClass();
        Segment segment2 = segment.prev;
        segment2.getClass();
        return (segment2.limit >= 8192 || !segment2.owner) ? j : j - (r2 - segment2.pos);
    }

    public static final okio.Buffer commonCopy(okio.Buffer buffer) {
        okio.Buffer buffer2 = new okio.Buffer();
        if (buffer.size == 0) {
            return buffer2;
        }
        Segment segment = buffer.head;
        segment.getClass();
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer2.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            segment3.getClass();
            segment2.getClass();
            segment3.push(segment2.sharedCopy());
        }
        buffer2.setSize$external__okio__android_common__okio_lib(buffer.size);
        return buffer2;
    }

    public static final okio.Buffer commonCopyTo(okio.Buffer buffer, okio.Buffer buffer2, long j, long j2) {
        long j3 = j;
        SegmentedByteString.checkOffsetAndCount(buffer.size, j3, j2);
        if (j2 != 0) {
            buffer2.setSize$external__okio__android_common__okio_lib(buffer2.size + j2);
            Segment segment = buffer.head;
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
                Segment segment3 = buffer2.head;
                if (segment3 == null) {
                    segmentSharedCopy.prev = segmentSharedCopy;
                    segmentSharedCopy.next = segmentSharedCopy;
                    buffer2.head = segmentSharedCopy;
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
        return buffer;
    }

    public static final boolean commonEquals(okio.Buffer buffer, Object obj) {
        if (buffer == obj) {
            return true;
        }
        if (!(obj instanceof okio.Buffer)) {
            return false;
        }
        long j = buffer.size;
        okio.Buffer buffer2 = (okio.Buffer) obj;
        if (j != buffer2.size) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        Segment segment = buffer.head;
        segment.getClass();
        Segment segment2 = buffer2.head;
        segment2.getClass();
        int i = segment.pos;
        int i2 = segment2.pos;
        long j2 = 0;
        while (j2 < buffer.size) {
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

    public static final long commonExpandBuffer(Buffer.UnsafeCursor unsafeCursor, int i) {
        if (i <= 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "minByteCount <= 0: "));
            return 0L;
        }
        if (i > 8192) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "minByteCount > Segment.SIZE: "));
            return 0L;
        }
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("not attached to a buffer");
            return 0L;
        }
        if (!unsafeCursor.readWrite) {
            Path$$ExternalSyntheticBUOutline0.m$1("expandBuffer() only permitted for read/write buffers");
            return 0L;
        }
        long j = buffer.size;
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(i);
        int i2 = 8192 - segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        segmentWritableSegment$external__okio__android_common__okio_lib.limit = 8192;
        long j2 = i2;
        buffer.setSize$external__okio__android_common__okio_lib(j + j2);
        unsafeCursor.setSegment$external__okio__android_common__okio_lib(segmentWritableSegment$external__okio__android_common__okio_lib);
        unsafeCursor.offset = j;
        unsafeCursor.data = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        unsafeCursor.start = 8192 - i2;
        unsafeCursor.end = 8192;
        return j2;
    }

    public static final byte commonGet(okio.Buffer buffer, long j) {
        SegmentedByteString.checkOffsetAndCount(buffer.size, j, 1L);
        Segment segment = buffer.head;
        segment.getClass();
        long j2 = buffer.size;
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

    public static final int commonHashCode(okio.Buffer buffer) {
        Segment segment = buffer.head;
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
        } while (segment != buffer.head);
        return i;
    }

    public static final long commonIndexOf(okio.Buffer buffer, ByteString byteString, long j) {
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
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        long j4 = buffer.size;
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
            long j6 = (buffer.size - size$external__okio__android_common__okio_lib) + 1;
            while (j3 < j6) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (segment.pos + j6) - j3);
                for (int i = (int) ((segment.pos + j2) - j3); i < iMin; i++) {
                    if (bArr[i] == b && rangeEquals(segment, i + 1, bArrInternalArray$external__okio__android_common__okio_lib, 1, size$external__okio__android_common__okio_lib)) {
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
        long j8 = (buffer.size - size$external__okio__android_common__okio_lib2) + 1;
        while (j4 < j8) {
            byte[] bArr2 = segment.data;
            long j9 = j7;
            int iMin2 = (int) Math.min(segment.limit, (segment.pos + j8) - j4);
            for (int i2 = (int) ((segment.pos + j2) - j4); i2 < iMin2; i2++) {
                if (bArr2[i2] == b2 && rangeEquals(segment, i2 + 1, bArrInternalArray$external__okio__android_common__okio_lib2, 1, size$external__okio__android_common__okio_lib2)) {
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

    public static final long commonIndexOfElement(okio.Buffer buffer, ByteString byteString, long j) {
        long j2 = 0;
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "fromIndex < 0: "));
            return 0L;
        }
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        long j3 = buffer.size;
        if (j3 - j < j) {
            while (j3 > j) {
                segment = segment.prev;
                segment.getClass();
                j3 -= segment.limit - segment.pos;
            }
            if (byteString.getSize$external__okio__android_common__okio_lib() == 2) {
                byte bInternalGet$external__okio__android_common__okio_lib = byteString.internalGet$external__okio__android_common__okio_lib(0);
                byte bInternalGet$external__okio__android_common__okio_lib2 = byteString.internalGet$external__okio__android_common__okio_lib(1);
                while (j3 < buffer.size) {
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
                while (j3 < buffer.size) {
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
            while (j2 < buffer.size) {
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
            while (j2 < buffer.size) {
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

    public static final int commonNext(Buffer.UnsafeCursor unsafeCursor) {
        long j = unsafeCursor.offset;
        okio.Buffer buffer = unsafeCursor.buffer;
        buffer.getClass();
        if (j != buffer.size) {
            long j2 = unsafeCursor.offset;
            return j2 == -1 ? unsafeCursor.seek(0L) : unsafeCursor.seek(j2 + (unsafeCursor.end - unsafeCursor.start));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("no more bytes");
        return 0;
    }

    public static final boolean commonRangeEquals(okio.Buffer buffer, long j, ByteString byteString, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || buffer.size - j < i2 || byteString.getSize$external__okio__android_common__okio_lib() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (buffer.getByte(i3 + j) != byteString.internalGet$external__okio__android_common__okio_lib(i + i3)) {
                return false;
            }
        }
        return true;
    }

    public static final int commonRead(okio.Buffer buffer, byte[] bArr, int i, int i2) {
        SegmentedByteString.checkOffsetAndCount(bArr.length, i, i2);
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.limit - segment.pos);
        byte[] bArr2 = segment.data;
        int i3 = segment.pos;
        ArraysKt___ArraysJvmKt.copyInto(bArr2, bArr, i, i3, i3 + iMin);
        segment.pos += iMin;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size - iMin);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public static final long commonReadAll(okio.Buffer buffer, Sink sink) {
        long j = buffer.size;
        if (j > 0) {
            sink.write(buffer, j);
        }
        return j;
    }

    public static final Buffer.UnsafeCursor commonReadAndWriteUnsafe(okio.Buffer buffer, Buffer.UnsafeCursor unsafeCursor) {
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("already attached to a buffer");
            return null;
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = true;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final byte commonReadByte(okio.Buffer buffer) throws EOFException {
        if (buffer.size == 0) {
            Path$$ExternalSyntheticBUOutline0.m();
            return (byte) 0;
        }
        Segment segment = buffer.head;
        segment.getClass();
        int i = segment.pos;
        int i2 = segment.limit;
        int i3 = i + 1;
        byte b = segment.data[i];
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size - 1);
        if (i3 != i2) {
            segment.pos = i3;
            return b;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return b;
    }

    public static final byte[] commonReadByteArray(okio.Buffer buffer, long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount: "));
            return null;
        }
        if (buffer.size < j) {
            Path$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        byte[] bArr = new byte[(int) j];
        buffer.readFully(bArr);
        return bArr;
    }

    public static final ByteString commonReadByteString(okio.Buffer buffer, long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount: "));
            return null;
        }
        if (buffer.size < j) {
            Path$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (j < 4096) {
            return new ByteString(buffer.readByteArray(j));
        }
        ByteString byteStringSnapshot = buffer.snapshot((int) j);
        buffer.skip(j);
        return byteStringSnapshot;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        r0 = new okio.Buffer().writeDecimalLong(r8).writeByte((int) r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        throw new java.lang.NumberFormatException(android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m("Number too large: ", r0.readUtf8()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long commonReadDecimalLong(okio.Buffer r19) throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.commonReadDecimalLong(okio.Buffer):long");
    }

    public static final void commonReadFully(okio.Buffer buffer, byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = buffer.read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                Path$$ExternalSyntheticBUOutline0.m();
                return;
            }
            i += i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f A[EDGE_INSN: B:43:0x008f->B:37:0x008f BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long commonReadHexadecimalUnsignedLong(okio.Buffer r14) throws java.io.EOFException {
        /*
            long r0 = r14.size
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L97
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            okio.Segment r6 = r14.head
            r6.getClass()
            byte[] r7 = r6.data
            int r8 = r6.pos
            int r9 = r6.limit
        L16:
            if (r8 >= r9) goto L7b
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L25
            r11 = 57
            if (r10 > r11) goto L25
            int r11 = r10 + (-48)
            goto L3a
        L25:
            r11 = 97
            if (r10 < r11) goto L30
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L30
            int r11 = r10 + (-87)
            goto L3a
        L30:
            r11 = 65
            if (r10 < r11) goto L67
            r11 = 70
            if (r10 > r11) goto L67
            int r11 = r10 + (-55)
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L16
        L4a:
            okio.Buffer r14 = new okio.Buffer
            r14.<init>()
            okio.Buffer r14 = r14.writeHexadecimalUnsignedLong(r4)
            okio.Buffer r14 = r14.writeByte(r10)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r14 = r14.readUtf8()
            java.lang.String r1 = "Number too large: "
            java.lang.String r14 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r1, r14)
            r0.<init>(r14)
            throw r0
        L67:
            if (r0 == 0) goto L6b
            r1 = 1
            goto L7b
        L6b:
            java.lang.NumberFormatException r14 = new java.lang.NumberFormatException
            java.lang.String r0 = okio.SegmentedByteString.toHexString(r10)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r1, r0)
            r14.<init>(r0)
            throw r14
        L7b:
            if (r8 != r9) goto L87
            okio.Segment r7 = r6.pop()
            r14.head = r7
            okio.SegmentPool.recycle(r6)
            goto L89
        L87:
            r6.pos = r8
        L89:
            if (r1 != 0) goto L8f
            okio.Segment r6 = r14.head
            if (r6 != 0) goto Lb
        L8f:
            long r1 = r14.size
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.setSize$external__okio__android_common__okio_lib(r1)
            return r4
        L97:
            okio.Path$$ExternalSyntheticBUOutline0.m()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.commonReadHexadecimalUnsignedLong(okio.Buffer):long");
    }

    public static final int commonReadInt(okio.Buffer buffer) throws EOFException {
        if (buffer.size < 4) {
            Path$$ExternalSyntheticBUOutline0.m();
            return 0;
        }
        Segment segment = buffer.head;
        segment.getClass();
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 4) {
            return (buffer.readByte() & FastPairConstants.GO_INTENT_NOT_SET) | ((buffer.readByte() & FastPairConstants.GO_INTENT_NOT_SET) << 24) | ((buffer.readByte() & FastPairConstants.GO_INTENT_NOT_SET) << 16) | ((buffer.readByte() & FastPairConstants.GO_INTENT_NOT_SET) << 8);
        }
        byte[] bArr = segment.data;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & FastPairConstants.GO_INTENT_NOT_SET) << 16) | ((bArr[i] & FastPairConstants.GO_INTENT_NOT_SET) << 24) | ((bArr[i + 2] & FastPairConstants.GO_INTENT_NOT_SET) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & FastPairConstants.GO_INTENT_NOT_SET) | i4;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size - 4);
        if (i5 != i2) {
            segment.pos = i5;
            return i6;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return i6;
    }

    public static final long commonReadLong(okio.Buffer buffer) throws EOFException {
        if (buffer.size < 8) {
            Path$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        Segment segment = buffer.head;
        segment.getClass();
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 8) {
            return ((buffer.readInt() & 4294967295L) << 32) | (4294967295L & buffer.readInt());
        }
        byte[] bArr = segment.data;
        int i3 = i + 7;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (bArr[i3] & 255);
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size - 8);
        if (i4 != i2) {
            segment.pos = i4;
            return j2;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return j2;
    }

    public static final short commonReadShort(okio.Buffer buffer) throws EOFException {
        if (buffer.size < 2) {
            Path$$ExternalSyntheticBUOutline0.m();
            return (short) 0;
        }
        Segment segment = buffer.head;
        segment.getClass();
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 2) {
            return (short) ((buffer.readByte() & FastPairConstants.GO_INTENT_NOT_SET) | ((buffer.readByte() & FastPairConstants.GO_INTENT_NOT_SET) << 8));
        }
        byte[] bArr = segment.data;
        int i3 = i + 1;
        int i4 = (bArr[i] & FastPairConstants.GO_INTENT_NOT_SET) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & FastPairConstants.GO_INTENT_NOT_SET) | i4;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size - 2);
        if (i5 == i2) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i5;
        }
        return (short) i6;
    }

    public static final Buffer.UnsafeCursor commonReadUnsafe(okio.Buffer buffer, Buffer.UnsafeCursor unsafeCursor) {
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("already attached to a buffer");
            return null;
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = false;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final String commonReadUtf8(okio.Buffer buffer, long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount: "));
            return null;
        }
        if (buffer.size < j) {
            Path$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (j == 0) {
            return "";
        }
        Segment segment = buffer.head;
        segment.getClass();
        int i = segment.pos;
        if (i + j > segment.limit) {
            byte[] byteArray = buffer.readByteArray(j);
            return _Utf8Kt.commonToUtf8String(byteArray, 0, byteArray.length);
        }
        int i2 = (int) j;
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i, i + i2);
        segment.pos += i2;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size - j);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return strCommonToUtf8String;
    }

    public static final int commonReadUtf8CodePoint(okio.Buffer buffer) throws EOFException {
        int i;
        int i2;
        int i3;
        if (buffer.size == 0) {
            Path$$ExternalSyntheticBUOutline0.m();
            return 0;
        }
        byte b = buffer.getByte(0L);
        if ((b & BtDirectAdvertiseSetting.FLAG_PAIRING_STATE) == 0) {
            i = b & 127;
            i3 = 0;
            i2 = 1;
        } else if ((b & 224) == 192) {
            i = b & 31;
            i2 = 2;
            i3 = 128;
        } else if ((b & 240) == 224) {
            i = b & FastPairConstants.GO_INTENT_MAX;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((b & 248) != 240) {
                buffer.skip(1L);
                return 65533;
            }
            i = b & 7;
            i2 = 4;
            i3 = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        long j = buffer.size;
        long j2 = i2;
        if (j < j2) {
            String hexString = SegmentedByteString.toHexString(b);
            StringBuilder sb = new StringBuilder("size < ");
            sb.append(i2);
            sb.append(IssueRecordingState.TAG_TITLE_DELIMITER);
            sb.append(j);
            throw new EOFException(Fragment$5$$ExternalSyntheticOutline0.m(" (to read code point prefixed 0x", hexString, ")", sb));
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j3 = i4;
            byte b2 = buffer.getByte(j3);
            if ((b2 & 192) != 128) {
                buffer.skip(j3);
                return 65533;
            }
            i = (i << 6) | (b2 & 63);
        }
        buffer.skip(j2);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public static final String commonReadUtf8Line(okio.Buffer buffer) {
        long jIndexOf = buffer.indexOf(0L, Long.MAX_VALUE);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        long j = buffer.size;
        if (j != 0) {
            return buffer.readUtf8(j);
        }
        return null;
    }

    public static final String commonReadUtf8LineStrict(okio.Buffer buffer, long j) throws EOFException {
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jIndexOf = buffer.indexOf(0L, j2);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (j2 < buffer.size && buffer.getByte(j2 - 1) == 13 && buffer.getByte(j2) == 10) {
            return readUtf8Line(buffer, j2);
        }
        okio.Buffer buffer2 = new okio.Buffer();
        buffer.copyTo(buffer2, 0L, Math.min(32L, buffer.size));
        StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(Math.min(buffer.size, j), "\\n not found: limit=", " content=", buffer2.readByteString().hex());
        sbM.append("…");
        throw new EOFException(sbM.toString());
    }

    public static final long commonResizeBuffer(Buffer.UnsafeCursor unsafeCursor, long j) {
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("not attached to a buffer");
            return 0L;
        }
        if (!unsafeCursor.readWrite) {
            Path$$ExternalSyntheticBUOutline0.m$1("resizeBuffer() only permitted for read/write buffers");
            return 0L;
        }
        long j2 = buffer.size;
        if (j <= j2) {
            if (j < 0) {
                Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "newSize < 0: "));
                return 0L;
            }
            long j3 = j2 - j;
            while (true) {
                if (j3 <= 0) {
                    break;
                }
                Segment segment = buffer.head;
                segment.getClass();
                Segment segment2 = segment.prev;
                segment2.getClass();
                int i = segment2.limit;
                long j4 = i - segment2.pos;
                if (j4 > j3) {
                    segment2.limit = i - ((int) j3);
                    break;
                }
                buffer.head = segment2.pop();
                SegmentPool.recycle(segment2);
                j3 -= j4;
            }
            unsafeCursor.setSegment$external__okio__android_common__okio_lib(null);
            unsafeCursor.offset = j;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            boolean z = true;
            while (j5 > 0) {
                Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(1);
                int iMin = (int) Math.min(j5, 8192 - segmentWritableSegment$external__okio__android_common__okio_lib.limit);
                segmentWritableSegment$external__okio__android_common__okio_lib.limit += iMin;
                j5 -= iMin;
                if (z) {
                    unsafeCursor.setSegment$external__okio__android_common__okio_lib(segmentWritableSegment$external__okio__android_common__okio_lib);
                    unsafeCursor.offset = j2;
                    unsafeCursor.data = segmentWritableSegment$external__okio__android_common__okio_lib.data;
                    int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
                    unsafeCursor.start = i2 - iMin;
                    unsafeCursor.end = i2;
                    z = false;
                }
            }
        }
        buffer.setSize$external__okio__android_common__okio_lib(j);
        return j2;
    }

    public static final int commonSeek(Buffer.UnsafeCursor unsafeCursor, long j) {
        Segment segmentPush;
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = buffer.size;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    unsafeCursor.setSegment$external__okio__android_common__okio_lib(null);
                    unsafeCursor.offset = j;
                    unsafeCursor.data = null;
                    unsafeCursor.start = -1;
                    unsafeCursor.end = -1;
                    return -1;
                }
                Segment segment$external__okio__android_common__okio_lib = buffer.head;
                long j3 = 0;
                if (unsafeCursor.getSegment$external__okio__android_common__okio_lib() != null) {
                    long j4 = unsafeCursor.offset;
                    int i = unsafeCursor.start;
                    unsafeCursor.getSegment$external__okio__android_common__okio_lib().getClass();
                    long j5 = j4 - (i - r9.pos);
                    if (j5 > j) {
                        segmentPush = segment$external__okio__android_common__okio_lib;
                        segment$external__okio__android_common__okio_lib = unsafeCursor.getSegment$external__okio__android_common__okio_lib();
                        j2 = j5;
                    } else {
                        segmentPush = unsafeCursor.getSegment$external__okio__android_common__okio_lib();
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
                if (unsafeCursor.readWrite) {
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
                unsafeCursor.setSegment$external__okio__android_common__okio_lib(segmentPush);
                unsafeCursor.offset = j;
                segmentPush.getClass();
                unsafeCursor.data = segmentPush.data;
                int i2 = segmentPush.pos + ((int) (j - j3));
                unsafeCursor.start = i2;
                int i3 = segmentPush.limit;
                unsafeCursor.end = i3;
                return i3 - i2;
            }
        }
        long j7 = buffer.size;
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "offset=", " > size=");
        sbM.append(j7);
        throw new ArrayIndexOutOfBoundsException(sbM.toString());
    }

    public static final int commonSelect(okio.Buffer buffer, Options options) throws EOFException {
        int iSelectPrefix = selectPrefix(buffer, options, false);
        if (iSelectPrefix == -1) {
            return -1;
        }
        buffer.skip(options.getByteStrings$external__okio__android_common__okio_lib()[iSelectPrefix].getSize$external__okio__android_common__okio_lib());
        return iSelectPrefix;
    }

    public static final void commonSkip(okio.Buffer buffer, long j) throws EOFException {
        while (j > 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                Path$$ExternalSyntheticBUOutline0.m();
                return;
            }
            int iMin = (int) Math.min(j, segment.limit - segment.pos);
            long j2 = iMin;
            buffer.setSize$external__okio__android_common__okio_lib(buffer.size - j2);
            j -= j2;
            int i = segment.pos + iMin;
            segment.pos = i;
            if (i == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public static final ByteString commonSnapshot(okio.Buffer buffer, int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        SegmentedByteString.checkOffsetAndCount(buffer.size, 0L, i);
        Segment segment = buffer.head;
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
        Segment segment2 = buffer.head;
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

    public static final Segment commonWritableSegment(okio.Buffer buffer, int i) {
        if (i < 1 || i > 8192) {
            Path$$ExternalSyntheticBUOutline0.m("unexpected capacity");
            return null;
        }
        Segment segment = buffer.head;
        if (segment != null) {
            segment.getClass();
            Segment segment2 = segment.prev;
            segment2.getClass();
            return (segment2.limit + i > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        buffer.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    public static final void commonWrite(okio.Buffer buffer, okio.Buffer buffer2, long j) {
        Segment segment;
        if (buffer2 == buffer) {
            Path$$ExternalSyntheticBUOutline0.m("source == this");
            return;
        }
        SegmentedByteString.checkOffsetAndCount(buffer2.size, 0L, j);
        while (j > 0) {
            Segment segment2 = buffer2.head;
            segment2.getClass();
            int i = segment2.limit;
            buffer2.head.getClass();
            if (j < i - r1.pos) {
                Segment segment3 = buffer.head;
                if (segment3 != null) {
                    segment3.getClass();
                    segment = segment3.prev;
                } else {
                    segment = null;
                }
                if (segment != null && segment.owner) {
                    if ((segment.limit + j) - (segment.shared ? 0 : segment.pos) <= 8192) {
                        Segment segment4 = buffer2.head;
                        segment4.getClass();
                        segment4.writeTo(segment, (int) j);
                        buffer2.setSize$external__okio__android_common__okio_lib(buffer2.size - j);
                        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + j);
                        return;
                    }
                }
                Segment segment5 = buffer2.head;
                segment5.getClass();
                buffer2.head = segment5.split((int) j);
            }
            Segment segment6 = buffer2.head;
            segment6.getClass();
            long j2 = segment6.limit - segment6.pos;
            buffer2.head = segment6.pop();
            Segment segment7 = buffer.head;
            if (segment7 == null) {
                buffer.head = segment6;
                segment6.prev = segment6;
                segment6.next = segment6;
            } else {
                segment7.getClass();
                Segment segment8 = segment7.prev;
                segment8.getClass();
                segment8.push(segment6).compact();
            }
            buffer2.setSize$external__okio__android_common__okio_lib(buffer2.size - j2);
            buffer.setSize$external__okio__android_common__okio_lib(buffer.size + j2);
            j -= j2;
        }
    }

    public static final long commonWriteAll(okio.Buffer buffer, Source source) {
        long j = 0;
        while (true) {
            long j2 = source.read(buffer, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    public static final okio.Buffer commonWriteByte(okio.Buffer buffer, int i) {
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(1);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        segmentWritableSegment$external__okio__android_common__okio_lib.limit = i2 + 1;
        bArr[i2] = (byte) i;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 1);
        return buffer;
    }

    public static final okio.Buffer commonWriteDecimalLong(okio.Buffer buffer, long j) {
        boolean z;
        if (j == 0) {
            return buffer.writeByte(48);
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return buffer.writeUtf8("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        int iAccess$countDigitsIn = access$countDigitsIn(j);
        if (z) {
            iAccess$countDigitsIn++;
        }
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(iAccess$countDigitsIn);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i = segmentWritableSegment$external__okio__android_common__okio_lib.limit + iAccess$countDigitsIn;
        while (j != 0) {
            i--;
            bArr[i] = getHEX_DIGIT_BYTES()[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i - 1] = 45;
        }
        segmentWritableSegment$external__okio__android_common__okio_lib.limit += iAccess$countDigitsIn;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + iAccess$countDigitsIn);
        return buffer;
    }

    public static final okio.Buffer commonWriteHexadecimalUnsignedLong(okio.Buffer buffer, long j) {
        if (j == 0) {
            return buffer.writeByte(48);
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
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(i);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = getHEX_DIGIT_BYTES()[(int) (15 & j)];
            j >>>= 4;
        }
        segmentWritableSegment$external__okio__android_common__okio_lib.limit += i;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + i);
        return buffer;
    }

    public static final okio.Buffer commonWriteInt(okio.Buffer buffer, int i) {
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(4);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        segmentWritableSegment$external__okio__android_common__okio_lib.limit = i2 + 4;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 4);
        return buffer;
    }

    public static final okio.Buffer commonWriteLong(okio.Buffer buffer, long j) {
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(8);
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
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 8);
        return buffer;
    }

    public static final okio.Buffer commonWriteShort(okio.Buffer buffer, int i) {
        Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(2);
        byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
        int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        segmentWritableSegment$external__okio__android_common__okio_lib.limit = i2 + 2;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 2);
        return buffer;
    }

    public static final okio.Buffer commonWriteUtf8(okio.Buffer buffer, String str, int i, int i2) {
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
                Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(1);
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
                buffer.setSize$external__okio__android_common__okio_lib(buffer.size + i6);
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$external__okio__android_common__okio_lib2 = buffer.writableSegment$external__okio__android_common__okio_lib(2);
                    byte[] bArr2 = segmentWritableSegment$external__okio__android_common__okio_lib2.data;
                    int i7 = segmentWritableSegment$external__okio__android_common__okio_lib2.limit;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$external__okio__android_common__okio_lib2.limit = i7 + 2;
                    buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$external__okio__android_common__okio_lib3 = buffer.writableSegment$external__okio__android_common__okio_lib(3);
                    byte[] bArr3 = segmentWritableSegment$external__okio__android_common__okio_lib3.data;
                    int i8 = segmentWritableSegment$external__okio__android_common__okio_lib3.limit;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$external__okio__android_common__okio_lib3.limit = i8 + 3;
                    buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 3);
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        buffer.writeByte(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        Segment segmentWritableSegment$external__okio__android_common__okio_lib4 = buffer.writableSegment$external__okio__android_common__okio_lib(4);
                        byte[] bArr4 = segmentWritableSegment$external__okio__android_common__okio_lib4.data;
                        int i11 = segmentWritableSegment$external__okio__android_common__okio_lib4.limit;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        segmentWritableSegment$external__okio__android_common__okio_lib4.limit = i11 + 4;
                        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 4);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return buffer;
    }

    public static final okio.Buffer commonWriteUtf8CodePoint(okio.Buffer buffer, int i) {
        if (i < 128) {
            buffer.writeByte(i);
            return buffer;
        }
        if (i < 2048) {
            Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(2);
            byte[] bArr = segmentWritableSegment$external__okio__android_common__okio_lib.data;
            int i2 = segmentWritableSegment$external__okio__android_common__okio_lib.limit;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            segmentWritableSegment$external__okio__android_common__okio_lib.limit = i2 + 2;
            buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 2);
            return buffer;
        }
        if (55296 <= i && i < 57344) {
            buffer.writeByte(63);
            return buffer;
        }
        if (i < 65536) {
            Segment segmentWritableSegment$external__okio__android_common__okio_lib2 = buffer.writableSegment$external__okio__android_common__okio_lib(3);
            byte[] bArr2 = segmentWritableSegment$external__okio__android_common__okio_lib2.data;
            int i3 = segmentWritableSegment$external__okio__android_common__okio_lib2.limit;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            segmentWritableSegment$external__okio__android_common__okio_lib2.limit = i3 + 3;
            buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 3);
            return buffer;
        }
        if (i > 1114111) {
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Unexpected code point: 0x", SegmentedByteString.toHexString(i)));
            return null;
        }
        Segment segmentWritableSegment$external__okio__android_common__okio_lib3 = buffer.writableSegment$external__okio__android_common__okio_lib(4);
        byte[] bArr3 = segmentWritableSegment$external__okio__android_common__okio_lib3.data;
        int i4 = segmentWritableSegment$external__okio__android_common__okio_lib3.limit;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        segmentWritableSegment$external__okio__android_common__okio_lib3.limit = i4 + 4;
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + 4);
        return buffer;
    }

    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static final boolean rangeEquals(Segment segment, int i, byte[] bArr, int i2, int i3) {
        int i4 = segment.limit;
        byte[] bArr2 = segment.data;
        while (i2 < i3) {
            if (i == i4) {
                segment = segment.next;
                segment.getClass();
                byte[] bArr3 = segment.data;
                bArr2 = bArr3;
                i = segment.pos;
                i4 = segment.limit;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String readUtf8Line(okio.Buffer buffer, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (buffer.getByte(j2) == 13) {
                String utf8 = buffer.readUtf8(j2);
                buffer.skip(2L);
                return utf8;
            }
        }
        String utf82 = buffer.readUtf8(j);
        buffer.skip(1L);
        return utf82;
    }

    public static final <T> T seek(okio.Buffer buffer, long j, Function2 function2) {
        Segment segment = buffer.head;
        if (segment == null) {
            return (T) function2.invoke(null, -1L);
        }
        long j2 = buffer.size;
        if (j2 - j < j) {
            while (j2 > j) {
                segment = segment.prev;
                segment.getClass();
                j2 -= segment.limit - segment.pos;
            }
            return (T) function2.invoke(segment, Long.valueOf(j2));
        }
        long j3 = 0;
        while (true) {
            long j4 = (segment.limit - segment.pos) + j3;
            if (j4 > j) {
                return (T) function2.invoke(segment, Long.valueOf(j3));
            }
            segment = segment.next;
            segment.getClass();
            j3 = j4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099 A[LOOP:0: B:8:0x001a->B:46:0x0099, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int selectPrefix(okio.Buffer r17, okio.Options r18, boolean r19) {
        /*
            r0 = r17
            okio.Segment r0 = r0.head
            r1 = -2
            r2 = -1
            if (r0 != 0) goto Lc
            if (r19 == 0) goto Lb
            return r1
        Lb:
            return r2
        Lc:
            byte[] r3 = r0.data
            int r4 = r0.pos
            int r5 = r0.limit
            int[] r6 = r18.getTrie$external__okio__android_common__okio_lib()
            r7 = 0
            r9 = r0
            r10 = r2
            r8 = r7
        L1a:
            int r11 = r8 + 1
            r12 = r6[r8]
            int r8 = r8 + 2
            r11 = r6[r11]
            if (r11 == r2) goto L25
            r10 = r11
        L25:
            if (r9 != 0) goto L28
            goto L58
        L28:
            r11 = 0
            if (r12 >= 0) goto L71
            int r12 = r12 * (-1)
            int r13 = r12 + r8
        L2f:
            int r12 = r4 + 1
            r4 = r3[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r14 = r8 + 1
            r8 = r6[r8]
            if (r4 == r8) goto L3c
            goto L7b
        L3c:
            if (r14 != r13) goto L40
            r4 = 1
            goto L41
        L40:
            r4 = r7
        L41:
            if (r12 != r5) goto L61
            r9.getClass()
            okio.Segment r3 = r9.next
            r3.getClass()
            int r5 = r3.pos
            byte[] r8 = r3.data
            int r9 = r3.limit
            if (r3 != r0) goto L5b
            if (r4 == 0) goto L58
            r3 = r8
            r8 = r11
            goto L64
        L58:
            if (r19 == 0) goto L7b
            return r1
        L5b:
            r16 = r8
            r8 = r3
            r3 = r16
            goto L64
        L61:
            r8 = r9
            r9 = r5
            r5 = r12
        L64:
            if (r4 == 0) goto L6c
            r4 = r6[r14]
            r13 = r5
            r5 = r9
            r9 = r8
            goto L96
        L6c:
            r4 = r5
            r5 = r9
            r9 = r8
            r8 = r14
            goto L2f
        L71:
            int r13 = r4 + 1
            r4 = r3[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r14 = r8 + r12
        L79:
            if (r8 != r14) goto L7c
        L7b:
            return r10
        L7c:
            r15 = r6[r8]
            if (r4 != r15) goto L9d
            int r8 = r8 + r12
            r4 = r6[r8]
            if (r13 != r5) goto L96
            okio.Segment r9 = r9.next
            r9.getClass()
            int r3 = r9.pos
            byte[] r5 = r9.data
            int r8 = r9.limit
            r13 = r3
            r3 = r5
            r5 = r8
            if (r9 != r0) goto L96
            r9 = r11
        L96:
            if (r4 < 0) goto L99
            return r4
        L99:
            int r8 = -r4
            r4 = r13
            goto L1a
        L9d:
            int r8 = r8 + 1
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.selectPrefix(okio.Buffer, okio.Options, boolean):int");
    }

    public static final void commonReadFully(okio.Buffer buffer, okio.Buffer buffer2, long j) throws EOFException {
        long j2 = buffer.size;
        if (j2 >= j) {
            buffer2.write(buffer, j);
        } else {
            buffer2.write(buffer, j2);
            Path$$ExternalSyntheticBUOutline0.m();
        }
    }

    public static final byte[] commonReadByteArray(okio.Buffer buffer) {
        return buffer.readByteArray(buffer.size);
    }

    public static final int commonRead(okio.Buffer buffer, byte[] bArr) {
        return buffer.read(bArr, 0, bArr.length);
    }

    public static final ByteString commonReadByteString(okio.Buffer buffer) {
        return buffer.readByteString(buffer.size);
    }

    public static final long commonRead(okio.Buffer buffer, okio.Buffer buffer2, long j) {
        if (j >= 0) {
            long j2 = buffer.size;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            buffer2.write(buffer, j);
            return j;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "byteCount < 0: "));
        return 0L;
    }

    public static final ByteString commonSnapshot(okio.Buffer buffer) {
        long j = buffer.size;
        if (j <= 2147483647L) {
            return buffer.snapshot((int) j);
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "size > Int.MAX_VALUE: "));
        return null;
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, ByteString byteString, int i, int i2) {
        byteString.write$external__okio__android_common__okio_lib(buffer, i, i2);
        return buffer;
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, byte[] bArr) {
        return buffer.write(bArr, 0, bArr.length);
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, byte[] bArr, int i, int i2) {
        long j = i2;
        SegmentedByteString.checkOffsetAndCount(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            Segment segmentWritableSegment$external__okio__android_common__okio_lib = buffer.writableSegment$external__okio__android_common__okio_lib(1);
            int iMin = Math.min(i3 - i, 8192 - segmentWritableSegment$external__okio__android_common__okio_lib.limit);
            int i4 = i + iMin;
            ArraysKt___ArraysJvmKt.copyInto(bArr, segmentWritableSegment$external__okio__android_common__okio_lib.data, segmentWritableSegment$external__okio__android_common__okio_lib.limit, i, i4);
            segmentWritableSegment$external__okio__android_common__okio_lib.limit += iMin;
            i = i4;
        }
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + j);
        return buffer;
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, Source source, long j) throws EOFException {
        while (j > 0) {
            long j2 = source.read(buffer, j);
            if (j2 == -1) {
                Path$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            j -= j2;
        }
        return buffer;
    }

    public static final long commonIndexOf(okio.Buffer buffer, byte b, long j, long j2) {
        Segment segment;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (0 <= j3 && j3 <= j4) {
            long j6 = buffer.size;
            if (j4 > j6) {
                j4 = j6;
            }
            long j7 = -1;
            if (j3 == j4 || (segment = buffer.head) == null) {
                return -1L;
            }
            if (j6 - j3 < j3) {
                while (j6 > j3) {
                    segment = segment.prev;
                    segment.getClass();
                    j6 -= segment.limit - segment.pos;
                }
                while (j6 < j4) {
                    byte[] bArr = segment.data;
                    long j8 = j7;
                    int iMin = (int) Math.min(segment.limit, (segment.pos + j4) - j6);
                    for (int i = (int) ((segment.pos + j3) - j6); i < iMin; i++) {
                        if (bArr[i] == b) {
                            return (i - segment.pos) + j6;
                        }
                    }
                    j6 += segment.limit - segment.pos;
                    segment = segment.next;
                    segment.getClass();
                    j7 = j8;
                    j3 = j6;
                }
                return j7;
            }
            while (true) {
                long j9 = (segment.limit - segment.pos) + j5;
                if (j9 > j3) {
                    break;
                }
                segment = segment.next;
                segment.getClass();
                j5 = j9;
            }
            while (j5 < j4) {
                byte[] bArr2 = segment.data;
                int iMin2 = (int) Math.min(segment.limit, (segment.pos + j4) - j5);
                for (int i2 = (int) ((segment.pos + j3) - j5); i2 < iMin2; i2++) {
                    if (bArr2[i2] == b) {
                        return (i2 - segment.pos) + j5;
                    }
                }
                j5 += segment.limit - segment.pos;
                segment = segment.next;
                segment.getClass();
                j3 = j5;
            }
            return -1L;
        }
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(buffer.size, "size=", " fromIndex=");
        sbM.append(j3);
        sbM.append(" toIndex=");
        sbM.append(j4);
        throw new IllegalArgumentException(sbM.toString().toString());
    }
}
