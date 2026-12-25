package androidx.compose.ui.text.input;

import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PartialGapBuffer {
    public static final Companion Companion = new Companion();
    private GapBuffer buffer;
    private String text;
    public int bufStart = -1;
    public int bufEnd = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PartialGapBuffer(String str) {
        this.text = str;
    }

    public final char get(int i) {
        GapBuffer gapBuffer = this.buffer;
        if (gapBuffer != null && i >= this.bufStart) {
            int iGapLength = gapBuffer.capacity - gapBuffer.gapLength();
            int i2 = this.bufStart;
            return i < iGapLength + i2 ? gapBuffer.get(i - i2) : this.text.charAt(i - ((iGapLength - this.bufEnd) + i2));
        }
        return this.text.charAt(i);
    }

    public final int getLength() {
        GapBuffer gapBuffer = this.buffer;
        String str = this.text;
        if (gapBuffer == null) {
            return str.length();
        }
        return (gapBuffer.capacity - gapBuffer.gapLength()) + (str.length() - (this.bufEnd - this.bufStart));
    }

    public final String getText() {
        return this.text;
    }

    public final void replace(int i, int i2, String str) {
        if (i > i2) {
            InlineClassHelperKt.throwIllegalArgumentException("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("start must be non-negative, but was " + i);
        }
        GapBuffer gapBuffer = this.buffer;
        if (gapBuffer != null) {
            int i3 = this.bufStart;
            int i4 = i - i3;
            int i5 = i2 - i3;
            if (i4 >= 0 && i5 <= gapBuffer.capacity - gapBuffer.gapLength()) {
                gapBuffer.replace(i4, i5, str);
                return;
            }
            this.text = toString();
            this.buffer = null;
            this.bufStart = -1;
            this.bufEnd = -1;
            replace(i, i2, str);
            return;
        }
        int iMax = Math.max(255, str.length() + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i, 64);
        int iMin2 = Math.min(this.text.length() - i2, 64);
        int i6 = i - iMin;
        GapBuffer_jvmAndAndroidKt.toCharArray(this.text, cArr, 0, i6, i);
        int i7 = iMax - iMin2;
        int i8 = iMin2 + i2;
        GapBuffer_jvmAndAndroidKt.toCharArray(this.text, cArr, i7, i2, i8);
        GapBuffer_jvmAndAndroidKt.toCharArray(str, cArr, iMin, 0, str.length());
        this.buffer = new GapBuffer(cArr, str.length() + iMin, i7);
        this.bufStart = i6;
        this.bufEnd = i8;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public String toString() {
        GapBuffer gapBuffer = this.buffer;
        String str = this.text;
        if (gapBuffer == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str, 0, this.bufStart);
        gapBuffer.append(sb);
        String str2 = this.text;
        sb.append((CharSequence) str2, this.bufEnd, str2.length());
        return sb.toString();
    }
}
