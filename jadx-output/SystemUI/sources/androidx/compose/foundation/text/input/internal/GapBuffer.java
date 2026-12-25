package androidx.compose.foundation.text.input.internal;

import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GapBuffer {
    private char[] buffer;
    public int capacity;
    public int gapEnd;
    public int gapStart;

    public GapBuffer(char[] cArr, int i, int i2) {
        this.capacity = cArr.length;
        this.buffer = cArr;
        this.gapStart = i;
        this.gapEnd = i2;
    }

    public final void append(StringBuilder sb) {
        sb.append(this.buffer, 0, this.gapStart);
        char[] cArr = this.buffer;
        int i = this.gapEnd;
        sb.append(cArr, i, this.capacity - i);
    }

    public final int gapLength() {
        return this.gapEnd - this.gapStart;
    }

    public final char get(int i) {
        int i2 = this.gapStart;
        char[] cArr = this.buffer;
        return i < i2 ? cArr[i] : cArr[(i - i2) + this.gapEnd];
    }

    public final void replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        int i5 = i4 - i3;
        int i6 = i5 - (i2 - i);
        if (i6 > gapLength()) {
            int iGapLength = i6 - gapLength();
            int i7 = this.capacity;
            do {
                i7 *= 2;
            } while (i7 - this.capacity < iGapLength);
            char[] cArr = new char[i7];
            ArraysKt___ArraysJvmKt.copyInto(this.buffer, cArr, 0, 0, this.gapStart);
            int i8 = this.capacity;
            int i9 = this.gapEnd;
            int i10 = i8 - i9;
            int i11 = i7 - i10;
            ArraysKt___ArraysJvmKt.copyInto(this.buffer, cArr, i11, i9, i10 + i9);
            this.buffer = cArr;
            this.capacity = i7;
            this.gapEnd = i11;
        }
        int i12 = this.gapStart;
        if (i < i12 && i2 <= i12) {
            int i13 = i12 - i2;
            char[] cArr2 = this.buffer;
            ArraysKt___ArraysJvmKt.copyInto(cArr2, cArr2, this.gapEnd - i13, i2, i12);
            this.gapStart = i;
            this.gapEnd -= i13;
        } else if (i >= i12 || i2 < i12) {
            int iGapLength2 = gapLength() + i;
            int iGapLength3 = gapLength() + i2;
            int i14 = this.gapEnd;
            char[] cArr3 = this.buffer;
            ArraysKt___ArraysJvmKt.copyInto(cArr3, cArr3, this.gapStart, i14, iGapLength2);
            this.gapStart += iGapLength2 - i14;
            this.gapEnd = iGapLength3;
        } else {
            this.gapEnd = gapLength() + i2;
            this.gapStart = i;
        }
        ToCharArray_androidKt.toCharArray(charSequence, this.buffer, this.gapStart, i3, i4);
        this.gapStart += i5;
    }

    public String toString() {
        return "";
    }
}
