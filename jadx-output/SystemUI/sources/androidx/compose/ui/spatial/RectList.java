package androidx.compose.ui.spatial;

import androidx.compose.ui.internal.InlineClassHelperKt;
import com.android.wm.shell.transition.Transitions;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RectList {
    public long[] items;
    public int itemsSize;
    public long[] stack;

    public final String debugString() {
        StringBuilder sb = new StringBuilder();
        long[] jArr = this.items;
        int i = this.itemsSize;
        for (int i2 = 0; i2 < jArr.length - 2 && i2 < i; i2 += 3) {
            long j = jArr[i2];
            long j2 = jArr[i2 + 1];
            long j3 = jArr[i2 + 2];
            StringBuilder sb2 = new StringBuilder("id=");
            sb2.append(((int) j3) & 33554431);
            sb2.append(", rect=[");
            sb2.append((int) (j >> 32));
            sb2.append(',');
            sb2.append((int) j);
            sb2.append(',');
            sb2.append((int) (j2 >> 32));
            sb2.append(',');
            RectList$$ExternalSyntheticOutline0.m((int) j2, 33554431 & ((int) (j3 >> 25)), "], parent=", ", lastChildOffset=", sb2);
            RectList$$ExternalSyntheticOutline0.m(((int) (j3 >> 50)) & Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY, ((int) (j3 >> 60)) & 1, ", updated=", ", focusable=", sb2);
            sb2.append(((int) (j3 >> 61)) & 1);
            sb2.append(", gesturable=");
            sb2.append(((int) (j3 >> 62)) & 1);
            sb.append(sb2.toString());
            sb.append('\n');
        }
        return sb.toString();
    }

    public final void findKNearestNeighbors(int i, int i2, int i3, int i4, int i5, int i6, Function6 function6) {
        int i7;
        int[] iArrNeighborsScoredByDistance$ui = neighborsScoredByDistance$ui(i, i3, i4, i5, i6);
        long[] jArr = this.items;
        int i8 = 1;
        int i9 = 0;
        int i10 = 0;
        while (i9 <= i2) {
            int iMin = Integer.MAX_VALUE;
            int i11 = 0;
            while (i11 < iArrNeighborsScoredByDistance$ui.length) {
                int i12 = iArrNeighborsScoredByDistance$ui[i11];
                if (i12 > i8) {
                    iMin = Math.min(iMin, i12);
                }
                if (i12 == i8) {
                    int i13 = i11 * 3;
                    long j = jArr[i13];
                    long j2 = jArr[i13 + 1];
                    i7 = i8;
                    function6.invoke(Integer.valueOf(i12), Integer.valueOf(((int) jArr[i13 + 2]) & 33554431), Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
                    i10++;
                    if (i10 == i2) {
                        return;
                    }
                } else {
                    i7 = i8;
                }
                i11++;
                i8 = i7;
            }
            i9++;
            i8 = iMin;
        }
    }

    public final void forEachFocusableIntersection(int i, int i2, int i3, int i4, Function1 function1) {
        long j = (i << 32) | (i2 & 4294967295L);
        long j2 = (i3 << 32) | (i4 & 4294967295L);
        long[] jArr = this.items;
        int i5 = this.itemsSize;
        for (int i6 = 0; i6 < jArr.length - 2 && i6 < i5; i6 += 3) {
            long j3 = jArr[i6 + 2];
            if ((((int) (j3 >> 61)) & 1) != 0) {
                if (((((j2 - jArr[i6]) - 4294967297L) | ((jArr[i6 + 1] - j) - 4294967297L)) & (-9223372034707292160L)) == 0) {
                    function1.invoke(Integer.valueOf(((int) j3) & 33554431));
                }
            }
        }
    }

    public final void forEachGesturableIntersection(int i, int i2, int i3, int i4, Function1 function1) {
        long j = (i << 32) | (i2 & 4294967295L);
        long j2 = (i3 << 32) | (i4 & 4294967295L);
        long[] jArr = this.items;
        int i5 = this.itemsSize;
        for (int i6 = 0; i6 < jArr.length - 2 && i6 < i5; i6 += 3) {
            long j3 = jArr[i6 + 2];
            if ((((int) (j3 >> 62)) & 1) != 0) {
                if (((((j2 - jArr[i6]) - 4294967297L) | ((jArr[i6 + 1] - j) - 4294967297L)) & (-9223372034707292160L)) == 0) {
                    function1.invoke(Integer.valueOf(((int) j3) & 33554431));
                }
            }
        }
    }

    public final void forEachIntersectingRectWithValueAt(int i, Function5 function5) {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        long j = jArr[i];
        long j2 = jArr[i + 1];
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            if (i3 != i) {
                long j3 = jArr[i3];
                long j4 = jArr[i3 + 1];
                if (((((j2 - j3) - 4294967297L) | ((j4 - j) - 4294967297L)) & (-9223372034707292160L)) == 0) {
                    function5.invoke(Integer.valueOf((int) (j3 >> 32)), Integer.valueOf((int) j3), Integer.valueOf((int) (j4 >> 32)), Integer.valueOf((int) j4), Integer.valueOf(((int) jArr[i3 + 2]) & 33554431));
                }
            }
        }
    }

    public final void forEachIntersection(int i, int i2, int i3, int i4, Function1 function1) {
        long j = (i << 32) | (i2 & 4294967295L);
        long j2 = (i3 << 32) | (i4 & 4294967295L);
        long[] jArr = this.items;
        int i5 = this.itemsSize;
        for (int i6 = 0; i6 < jArr.length - 2 && i6 < i5; i6 += 3) {
            if (((((j2 - jArr[i6]) - 4294967297L) | ((jArr[i6 + 1] - j) - 4294967297L)) & (-9223372034707292160L)) == 0) {
                function1.invoke(Integer.valueOf(((int) jArr[i6 + 2]) & 33554431));
            }
        }
    }

    public final void forEachRect(Function5 function5) {
        long[] jArr = this.items;
        int i = this.itemsSize;
        for (int i2 = 0; i2 < jArr.length - 2 && i2 < i; i2 += 3) {
            long j = jArr[i2];
            long j2 = jArr[i2 + 1];
            function5.invoke(Integer.valueOf(((int) jArr[i2 + 2]) & 33554431), Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
        }
    }

    public final void forEachUpdatedRect(Function3 function3) {
        long[] jArr = this.items;
        int i = this.itemsSize;
        for (int i2 = 0; i2 < jArr.length - 2 && i2 < i; i2 += 3) {
            long j = jArr[i2 + 2];
            if ((((int) (j >> 60)) & 1) != 0) {
                function3.invoke(Integer.valueOf(((int) j) & 33554431), Long.valueOf(jArr[i2]), Long.valueOf(jArr[i2 + 1]));
            }
        }
    }

    public final int getSize() {
        return this.itemsSize / 3;
    }

    public final int indexOf(int i) {
        int i2 = i & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                return i4;
            }
        }
        return -4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int insert(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3) {
        int i8 = i & 33554431;
        long[] jArr = this.items;
        int i9 = this.itemsSize;
        int i10 = i9 + 3;
        this.itemsSize = i10;
        int length = jArr.length;
        if (length <= i10) {
            int iMax = Math.max(length * 2, i10);
            this.items = Arrays.copyOf(jArr, iMax);
            this.stack = Arrays.copyOf(this.stack, iMax);
        }
        long[] jArr2 = this.items;
        jArr2[i9] = (i2 << 32) | (i3 & 4294967295L);
        jArr2[i9 + 1] = (i4 << 32) | (i5 & 4294967295L);
        int i11 = i6 & 33554431;
        jArr2[i9 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (Math.min(0, Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY) << 50) | (i11 << 25) | (i & 33554431);
        if (i6 == -1) {
            return i9;
        }
        if ((i7 != -4) == false) {
            InlineClassHelperKt.throwIllegalStateException("Inserted child " + i8 + " without valid parent index");
        }
        int i12 = i7 + 2;
        long j = jArr2[i12];
        if (!((33554431 & ((int) j)) == i11)) {
            InlineClassHelperKt.throwIllegalStateException("Inserted child " + i8 + " without valid parent index or parent " + i11 + " not found");
        }
        jArr2[i12] = (RectListKt.getEverythingButLastChildOffset() & j) | (Math.min((i9 - i7) / 3, Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY) << 50);
        return i9;
    }

    public final int[] neighborsScoredByDistance$ui(int i, int i2, int i3, int i4, int i5) {
        int iDistanceScoreAlongAxis;
        long[] jArr = this.items;
        int i6 = this.itemsSize / 3;
        int[] iArr = new int[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i7 * 3;
            if (i8 < 0 || i8 >= jArr.length - 1) {
                break;
            }
            long j = jArr[i8];
            long j2 = jArr[i8 + 1];
            int i9 = (int) (j >> 32);
            int i10 = (int) j;
            int i11 = (int) (j2 >> 32);
            int i12 = (int) j2;
            if (i == 0) {
                iDistanceScoreAlongAxis = RectListKt.distanceScoreAlongAxis(i3, i12, i4, i2, i11, i9);
            } else if (i == 1) {
                iDistanceScoreAlongAxis = RectListKt.distanceScoreAlongAxis(i10, i5, i4, i2, i11, i9);
            } else if (i == 2) {
                iDistanceScoreAlongAxis = RectListKt.distanceScoreAlongAxis(i2, i11, i5, i3, i12, i10);
            } else if (i != 3) {
                int i13 = RectListKt.$r8$clinit;
                iDistanceScoreAlongAxis = Integer.MAX_VALUE;
            } else {
                iDistanceScoreAlongAxis = RectListKt.distanceScoreAlongAxis(i9, i4, i5, i3, i12, i10);
            }
            iArr[i7] = iDistanceScoreAlongAxis;
        }
        return iArr;
    }

    public final void withRectAt(int i, Function4 function4) {
        long[] jArr = this.items;
        long j = jArr[i];
        long j2 = jArr[i + 1];
        function4.invoke(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
    }

    public final void withTopLeftBottomRightAt(int i, Function2 function2) {
        long[] jArr = this.items;
        function2.invoke(Long.valueOf(jArr[i]), Long.valueOf(jArr[i + 1]));
    }

    public final void forEachIntersection(int i, int i2, Function1 function1) {
        long j = (i2 & 4294967295L) | (i << 32);
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if (((((j - jArr[i4]) - 4294967297L) | ((jArr[i4 + 1] - j) - 4294967297L)) & (-9223372034707292160L)) == 0) {
                function1.invoke(Integer.valueOf(((int) jArr[i4 + 2]) & 33554431));
            }
        }
    }
}
