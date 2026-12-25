package okio.internal;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function3;
import okio.Buffer;
import okio.ByteString;
import okio.C2373SegmentedByteString;
import okio.Path$$ExternalSyntheticBUOutline0;
import okio.Segment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i, int i2, int i3) {
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final void commonCopyInto(C2373SegmentedByteString c2373SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        long j = i3;
        okio.SegmentedByteString.checkOffsetAndCount(c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib(), i, j);
        okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i2, j);
        int i4 = i3 + i;
        int iSegment = segment(c2373SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment - 1];
            int i6 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment] - i5;
            int i7 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            int i8 = (i - i5) + i7;
            ArraysKt___ArraysJvmKt.copyInto(c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib()[iSegment], bArr, i2, i8, i8 + iMin);
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C2373SegmentedByteString c2373SegmentedByteString, Object obj) {
        if (obj == c2373SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.getSize$external__okio__android_common__okio_lib() == c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib() && c2373SegmentedByteString.rangeEquals(0, byteString, 0, c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C2373SegmentedByteString c2373SegmentedByteString) {
        return c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length - 1];
    }

    public static final int commonHashCode(C2373SegmentedByteString c2373SegmentedByteString) {
        int hashCode$external__okio__android_common__okio_lib = c2373SegmentedByteString.getHashCode$external__okio__android_common__okio_lib();
        if (hashCode$external__okio__android_common__okio_lib != 0) {
            return hashCode$external__okio__android_common__okio_lib;
        }
        int length = c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[length + i];
            int i5 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[i];
            byte[] bArr = c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        c2373SegmentedByteString.setHashCode$external__okio__android_common__okio_lib(i2);
        return i2;
    }

    public static final byte commonInternalGet(C2373SegmentedByteString c2373SegmentedByteString, int i) {
        okio.SegmentedByteString.checkOffsetAndCount(c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length - 1], i, 1L);
        int iSegment = segment(c2373SegmentedByteString, i);
        return c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib()[iSegment][(i - (iSegment == 0 ? 0 : c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment - 1])) + c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length + iSegment]];
    }

    public static final boolean commonRangeEquals(C2373SegmentedByteString c2373SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c2373SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment - 1];
            int i6 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment] - i5;
            int i7 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!okio.SegmentedByteString.arrayRangeEquals(c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib()[iSegment], (i - i5) + i7, bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C2373SegmentedByteString c2373SegmentedByteString, int i, int i2) {
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c2373SegmentedByteString, i2);
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "beginIndex=", " < 0"));
            return null;
        }
        if (iResolveDefaultParameter > c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib()) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MutableVectorKt$$ExternalSyntheticOutline0.m("endIndex=", iResolveDefaultParameter, c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib(), " > length(", ")"));
            return null;
        }
        int i3 = iResolveDefaultParameter - i;
        if (i3 < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(iResolveDefaultParameter, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && iResolveDefaultParameter == c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib()) {
            return c2373SegmentedByteString;
        }
        if (i == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c2373SegmentedByteString, i);
        int iSegment2 = segment(c2373SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) ArraysKt___ArraysJvmKt.copyOfRange(c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i4 = iSegment;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr.length] = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length + i4];
                if (i4 == iSegment2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iSegment != 0 ? c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i - i7) + iArr[length];
        return new C2373SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C2373SegmentedByteString c2373SegmentedByteString) {
        byte[] bArr = new byte[c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib()];
        int length = c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[length + i];
            int i5 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[i];
            int i6 = i5 - i2;
            ArraysKt___ArraysJvmKt.copyInto(c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final void commonWrite(C2373SegmentedByteString c2373SegmentedByteString, Buffer buffer, int i, int i2) {
        int i3 = i + i2;
        int iSegment = segment(c2373SegmentedByteString, i);
        while (i < i3) {
            int i4 = iSegment == 0 ? 0 : c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment - 1];
            int i5 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment] - i4;
            int i6 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length + iSegment];
            int iMin = Math.min(i3, i5 + i4) - i;
            int i7 = (i - i4) + i6;
            Segment segment = new Segment(c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib()[iSegment], i7, i7 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                segment2.getClass();
                Segment segment3 = segment2.prev;
                segment3.getClass();
                segment3.push(segment);
            }
            i += iMin;
            iSegment++;
        }
        buffer.setSize$external__okio__android_common__okio_lib(buffer.size + i2);
    }

    public static final void forEachSegment(C2373SegmentedByteString c2373SegmentedByteString, Function3 function3) {
        int length = c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[length + i];
            int i4 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[i];
            function3.invoke(c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    public static final int segment(C2373SegmentedByteString c2373SegmentedByteString, int i) {
        int iBinarySearch = binarySearch(c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib(), i + 1, 0, c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public static final boolean commonRangeEquals(C2373SegmentedByteString c2373SegmentedByteString, int i, ByteString byteString, int i2, int i3) {
        if (i < 0 || i > c2373SegmentedByteString.getSize$external__okio__android_common__okio_lib() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c2373SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment - 1];
            int i6 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[iSegment] - i5;
            int i7 = c2373SegmentedByteString.getDirectory$external__okio__android_common__okio_lib()[c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!byteString.rangeEquals(i2, c2373SegmentedByteString.getSegments$external__okio__android_common__okio_lib()[iSegment], (i - i5) + i7, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }
}
