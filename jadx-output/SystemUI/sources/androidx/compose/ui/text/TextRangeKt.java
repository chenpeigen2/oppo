package androidx.compose.ui.text;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TextRangeKt {
    public static final long TextRange(int i, int i2) {
        if (i < 0 || i2 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("start and end cannot be negative. [start: " + i + ", end: " + i2 + ']');
        }
        long j = (i2 & 4294967295L) | (i << 32);
        TextRange.Companion companion = TextRange.Companion;
        return j;
    }

    /* renamed from: coerceIn-8ffj60Q, reason: not valid java name */
    public static final long m4222coerceIn8ffj60Q(int i, long j) {
        TextRange.Companion companion = TextRange.Companion;
        int i2 = (int) (j >> 32);
        int i3 = i2 < 0 ? 0 : i2;
        if (i3 > i) {
            i3 = i;
        }
        int i4 = (int) (4294967295L & j);
        int i5 = i4 >= 0 ? i4 : 0;
        if (i5 <= i) {
            i = i5;
        }
        return (i3 == i2 && i == i4) ? j : TextRange(i3, i);
    }

    /* renamed from: substring-FDrldGo, reason: not valid java name */
    public static final String m4223substringFDrldGo(CharSequence charSequence, long j) {
        return charSequence.subSequence(TextRange.m4218getMinimpl(j), TextRange.m4217getMaximpl(j)).toString();
    }
}
