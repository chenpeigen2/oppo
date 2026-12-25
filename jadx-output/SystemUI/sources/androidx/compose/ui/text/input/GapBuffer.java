package androidx.compose.ui.text.input;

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

    public final void replace(int i, int i2, String str) {
        int length = str.length() - (i2 - i);
        if (length > gapLength()) {
            int iGapLength = length - gapLength();
            int i3 = this.capacity;
            do {
                i3 *= 2;
            } while (i3 - this.capacity < iGapLength);
            char[] cArr = new char[i3];
            ArraysKt___ArraysJvmKt.copyInto(this.buffer, cArr, 0, 0, this.gapStart);
            int i4 = this.capacity;
            int i5 = this.gapEnd;
            int i6 = i4 - i5;
            int i7 = i3 - i6;
            ArraysKt___ArraysJvmKt.copyInto(this.buffer, cArr, i7, i5, i6 + i5);
            this.buffer = cArr;
            this.capacity = i3;
            this.gapEnd = i7;
        }
        int i8 = this.gapStart;
        if (i < i8 && i2 <= i8) {
            int i9 = i8 - i2;
            char[] cArr2 = this.buffer;
            ArraysKt___ArraysJvmKt.copyInto(cArr2, cArr2, this.gapEnd - i9, i2, i8);
            this.gapStart = i;
            this.gapEnd -= i9;
        } else if (i >= i8 || i2 < i8) {
            int iGapLength2 = gapLength() + i;
            int iGapLength3 = gapLength() + i2;
            int i10 = this.gapEnd;
            char[] cArr3 = this.buffer;
            ArraysKt___ArraysJvmKt.copyInto(cArr3, cArr3, this.gapStart, i10, iGapLength2);
            this.gapStart += iGapLength2 - i10;
            this.gapEnd = iGapLength3;
        } else {
            this.gapEnd = gapLength() + i2;
            this.gapStart = i;
        }
        GapBuffer_jvmAndAndroidKt.toCharArray(str, this.buffer, this.gapStart, 0, str.length());
        this.gapStart = str.length() + this.gapStart;
    }

    public String toString() {
        return "";
    }
}
