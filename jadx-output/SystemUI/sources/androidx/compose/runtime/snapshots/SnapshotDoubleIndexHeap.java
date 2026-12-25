package androidx.compose.runtime.snapshots;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.navigationevent.NavigationEventProcessor$$ExternalSyntheticBUOutline0;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SnapshotDoubleIndexHeap {
    public int firstFreeHandle;
    private int[] handles;
    public int size;
    private long[] values = SnapshotId_jvmKt.snapshotIdArrayWithCapacity(16);
    private int[] index = new int[16];

    public SnapshotDoubleIndexHeap() {
        int[] iArr = new int[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            iArr[i] = i2;
            i = i2;
        }
        this.handles = iArr;
    }

    public final int add(long j) {
        int i = this.size + 1;
        int length = this.values.length;
        if (i > length) {
            int i2 = length * 2;
            long[] jArrSnapshotIdArrayWithCapacity = SnapshotId_jvmKt.snapshotIdArrayWithCapacity(i2);
            int[] iArr = new int[i2];
            long[] jArr = this.values;
            ArraysKt___ArraysJvmKt.copyInto(jArr, jArrSnapshotIdArrayWithCapacity, 0, 0, jArr.length);
            ArraysKt___ArraysJvmKt.copyInto$default(0, 0, this.index, iArr, 14);
            this.values = jArrSnapshotIdArrayWithCapacity;
            this.index = iArr;
        }
        int i3 = this.size;
        this.size = i3 + 1;
        int length2 = this.handles.length;
        if (this.firstFreeHandle >= length2) {
            int i4 = length2 * 2;
            int[] iArr2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                iArr2[i5] = i6;
                i5 = i6;
            }
            ArraysKt___ArraysJvmKt.copyInto$default(0, 0, this.handles, iArr2, 14);
            this.handles = iArr2;
        }
        int i7 = this.firstFreeHandle;
        int[] iArr3 = this.handles;
        this.firstFreeHandle = iArr3[i7];
        long[] jArr2 = this.values;
        jArr2[i3] = j;
        this.index[i3] = i7;
        iArr3[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (Intrinsics.compare(jArr2[i8], j) <= 0) {
                break;
            }
            swap(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    public final int getSize() {
        return this.size;
    }

    public final long lowestOrDefault(long j) {
        return this.size > 0 ? this.values[0] : j;
    }

    public final void remove(int i) {
        int i2 = this.handles[i];
        swap(i2, this.size - 1);
        this.size--;
        long[] jArr = this.values;
        long j = jArr[i2];
        int i3 = i2;
        while (i3 > 0) {
            int i4 = ((i3 + 1) >> 1) - 1;
            if (Intrinsics.compare(jArr[i4], j) <= 0) {
                break;
            }
            swap(i4, i3);
            i3 = i4;
        }
        long[] jArr2 = this.values;
        int i5 = this.size >> 1;
        while (i2 < i5) {
            int i6 = (i2 + 1) << 1;
            int i7 = i6 - 1;
            if (i6 < this.size && Intrinsics.compare(jArr2[i6], jArr2[i7]) < 0) {
                if (Intrinsics.compare(jArr2[i6], jArr2[i2]) >= 0) {
                    break;
                }
                swap(i6, i2);
                i2 = i6;
            } else {
                if (Intrinsics.compare(jArr2[i7], jArr2[i2]) >= 0) {
                    break;
                }
                swap(i7, i2);
                i2 = i7;
            }
        }
        this.handles[i] = this.firstFreeHandle;
        this.firstFreeHandle = i;
    }

    public final void swap(int i, int i2) {
        long[] jArr = this.values;
        int[] iArr = this.index;
        int[] iArr2 = this.handles;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }

    public final void validate() {
        int i = this.size;
        int i2 = 1;
        while (i2 < i) {
            int i3 = i2 + 1;
            long[] jArr = this.values;
            if (Intrinsics.compare(jArr[(i3 >> 1) - 1], jArr[i2]) > 0) {
                NavigationEventProcessor$$ExternalSyntheticBUOutline0.m("Index ", i2, " is out of place");
                return;
            }
            i2 = i3;
        }
    }

    public final void validateHandle(int i, long j) {
        int i2 = this.handles[i];
        if (this.index[i2] != i) {
            NavigationEventProcessor$$ExternalSyntheticBUOutline0.m("Index for handle ", i, " is corrupted");
        } else {
            if (this.values[i2] == j) {
                return;
            }
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Value for handle ", " was ");
            sbM.append(this.values[i2]);
            sbM.append(" but was supposed to be ");
            sbM.append(j);
            throw new IllegalStateException(sbM.toString().toString());
        }
    }
}
