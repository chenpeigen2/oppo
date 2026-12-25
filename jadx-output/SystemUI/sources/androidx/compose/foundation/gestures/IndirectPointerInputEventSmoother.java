package androidx.compose.foundation.gestures;

import androidx.collection.MutableObjectList;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IndirectPointerInputEventSmoother {
    public static final Companion Companion = new Companion();
    private MutableObjectList eventRotatingArray = new MutableObjectList();
    public int eventRotatingIndex;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: smoothEventPosition-tuRUvjQ, reason: not valid java name */
    public final long m304smoothEventPositiontuRUvjQ(IndirectPointerInputChange indirectPointerInputChange) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.m3397getPositionF1C5BW0() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (indirectPointerInputChange.m3397getPositionF1C5BW0() & 4294967295L));
        if (IndirectPointerInputDragCycleDetectorKt.changedToDownIgnoreConsumed(indirectPointerInputChange)) {
            this.eventRotatingIndex = 0;
            this.eventRotatingArray.clear();
        }
        if (!IndirectPointerInputDragCycleDetectorKt.access$changedToUpIgnoreConsumed(indirectPointerInputChange) && !IndirectPointerInputDragCycleDetectorKt.changedToDownIgnoreConsumed(indirectPointerInputChange)) {
            int size = this.eventRotatingArray.getSize();
            MutableObjectList mutableObjectList = this.eventRotatingArray;
            if (size == 3) {
                int i = this.eventRotatingIndex;
                this.eventRotatingIndex = i + 1;
                mutableObjectList.set(i, indirectPointerInputChange);
            } else {
                mutableObjectList.add(indirectPointerInputChange);
            }
            if (this.eventRotatingIndex == 3) {
                this.eventRotatingIndex = 0;
            }
            MutableObjectList mutableObjectList2 = this.eventRotatingArray;
            Object[] objArr = mutableObjectList2.content;
            int i2 = mutableObjectList2._size;
            float fIntBitsToFloat3 = 0.0f;
            float fIntBitsToFloat4 = 0.0f;
            for (int i3 = 0; i3 < i2; i3++) {
                fIntBitsToFloat4 += Float.intBitsToFloat((int) (((IndirectPointerInputChange) objArr[i3]).m3397getPositionF1C5BW0() >> 32));
            }
            fIntBitsToFloat = fIntBitsToFloat4 / mutableObjectList2.getSize();
            MutableObjectList mutableObjectList3 = this.eventRotatingArray;
            Object[] objArr2 = mutableObjectList3.content;
            int i4 = mutableObjectList3._size;
            for (int i5 = 0; i5 < i4; i5++) {
                fIntBitsToFloat3 += Float.intBitsToFloat((int) (((IndirectPointerInputChange) objArr2[i5]).m3397getPositionF1C5BW0() & 4294967295L));
            }
            fIntBitsToFloat2 = fIntBitsToFloat3 / mutableObjectList3.getSize();
        }
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }
}
