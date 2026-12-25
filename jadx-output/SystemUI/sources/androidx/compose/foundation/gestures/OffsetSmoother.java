package androidx.compose.foundation.gestures;

import androidx.collection.MutableLongList;
import androidx.collection.internal.RuntimeHelpersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OffsetSmoother {
    private MutableLongList eventRotatingArray = new MutableLongList();
    public int eventRotatingIndex;

    public final void reset() {
        this.eventRotatingIndex = 0;
        this.eventRotatingArray._size = 0;
    }

    /* renamed from: smoothEventPosition-MK-Hz9U, reason: not valid java name */
    public final long m309smoothEventPositionMKHz9U(long j) {
        MutableLongList mutableLongList = this.eventRotatingArray;
        int i = mutableLongList._size;
        if (i == 3) {
            int i2 = this.eventRotatingIndex;
            this.eventRotatingIndex = i2 + 1;
            if (i2 < 0 || i2 >= i) {
                RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
            }
            long[] jArr = mutableLongList.content;
            long j2 = jArr[i2];
            jArr[i2] = j;
        } else {
            mutableLongList.add(j);
        }
        if (this.eventRotatingIndex == 3) {
            this.eventRotatingIndex = 0;
        }
        MutableLongList mutableLongList2 = this.eventRotatingArray;
        long[] jArr2 = mutableLongList2.content;
        int i3 = mutableLongList2._size;
        float fIntBitsToFloat = 0.0f;
        float fIntBitsToFloat2 = 0.0f;
        for (int i4 = 0; i4 < i3; i4++) {
            fIntBitsToFloat2 += Float.intBitsToFloat((int) (jArr2[i4] >> 32));
        }
        float f = fIntBitsToFloat2 / mutableLongList2._size;
        MutableLongList mutableLongList3 = this.eventRotatingArray;
        long[] jArr3 = mutableLongList3.content;
        int i5 = mutableLongList3._size;
        for (int i6 = 0; i6 < i5; i6++) {
            fIntBitsToFloat += Float.intBitsToFloat((int) (4294967295L & jArr3[i6]));
        }
        float f2 = fIntBitsToFloat / mutableLongList3._size;
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }
}
