package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PartialGapBuffer implements CharSequence {
    public static final Companion Companion = new Companion();
    private GapBuffer buffer;
    private CharSequence text;
    public int bufStart = -1;
    public int bufEnd = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PartialGapBuffer(CharSequence charSequence) {
        this.text = charSequence;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        GapBuffer gapBuffer = this.buffer;
        if (gapBuffer != null && i >= this.bufStart) {
            int iGapLength = gapBuffer.capacity - gapBuffer.gapLength();
            int i2 = this.bufStart;
            return i < iGapLength + i2 ? gapBuffer.get(i - i2) : this.text.charAt(i - ((iGapLength - this.bufEnd) + i2));
        }
        return this.text.charAt(i);
    }

    public final boolean contentEquals(CharSequence charSequence) {
        return Intrinsics.areEqual(toString(), charSequence.toString());
    }

    public int getLength() {
        GapBuffer gapBuffer = this.buffer;
        CharSequence charSequence = this.text;
        if (gapBuffer == null) {
            return charSequence.length();
        }
        return (gapBuffer.capacity - gapBuffer.gapLength()) + (charSequence.length() - (this.bufEnd - this.bufStart));
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final void replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (i > i2) {
            InlineClassHelperKt.throwIllegalArgumentException("start=" + i + " > end=" + i2);
        }
        if (i3 > i4) {
            InlineClassHelperKt.throwIllegalArgumentException("textStart=" + i3 + " > textEnd=" + i4);
        }
        if (i < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("start must be non-negative, but was " + i);
        }
        if (i3 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("textStart must be non-negative, but was " + i3);
        }
        GapBuffer gapBuffer = this.buffer;
        int i5 = i4 - i3;
        if (gapBuffer != null) {
            int i6 = this.bufStart;
            int i7 = i - i6;
            int i8 = i2 - i6;
            if (i7 >= 0 && i8 <= gapBuffer.capacity - gapBuffer.gapLength()) {
                gapBuffer.replace(i7, i8, charSequence, i3, i4);
                return;
            }
            this.text = toString();
            this.buffer = null;
            this.bufStart = -1;
            this.bufEnd = -1;
            replace(i, i2, charSequence, i3, i4);
            return;
        }
        int iMax = Math.max(255, i5 + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i, 64);
        int iMin2 = Math.min(this.text.length() - i2, 64);
        int i9 = i - iMin;
        ToCharArray_androidKt.toCharArray(this.text, cArr, 0, i9, i);
        int i10 = iMax - iMin2;
        int i11 = iMin2 + i2;
        ToCharArray_androidKt.toCharArray(this.text, cArr, i10, i2, i11);
        ToCharArray_androidKt.toCharArray(charSequence, cArr, iMin, i3, i4);
        this.buffer = new GapBuffer(cArr, iMin + i5, i10);
        this.bufStart = i9;
        this.bufEnd = i11;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return toString().subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        GapBuffer gapBuffer = this.buffer;
        CharSequence charSequence = this.text;
        if (gapBuffer == null) {
            return charSequence.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, this.bufStart);
        gapBuffer.append(sb);
        CharSequence charSequence2 = this.text;
        sb.append(charSequence2, this.bufEnd, charSequence2.length());
        return sb.toString();
    }
}
