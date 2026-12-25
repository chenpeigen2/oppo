package androidx.compose.ui.node;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Snake {
    /* renamed from: addDiagonalToStack-impl, reason: not valid java name */
    public static final void m3999addDiagonalToStackimpl(int[] iArr, IntStack intStack) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[3] - i2;
        int iMin = iArr[2] - i;
        if (i3 != iMin) {
            iMin = Math.min(iMin, i3);
            int i4 = iArr[4];
            int i5 = i4 != 0 ? 1 : 0;
            int i6 = iArr[3];
            int i7 = iArr[1];
            int i8 = i6 - i7;
            int i9 = iArr[2];
            int i10 = iArr[0];
            i += (i5 | (i8 > i9 - i10 ? 1 : 0)) ^ 1;
            i2 += (((i6 - i7 > i9 - i10 ? 1 : 0) ^ 1) | (i4 != 0 ? 1 : 0)) ^ 1;
        }
        intStack.pushDiagonal(i, i2, iMin);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int[] m4000constructorimpl(int[] iArr) {
        return iArr;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4001toStringimpl(int[] iArr) {
        StringBuilder sb = new StringBuilder("Snake(");
        sb.append(iArr[0]);
        sb.append(',');
        sb.append(iArr[1]);
        sb.append(',');
        sb.append(iArr[2]);
        sb.append(',');
        sb.append(iArr[3]);
        sb.append(',');
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, iArr[4] != 0, ')');
    }
}
