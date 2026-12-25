package androidx.compose.foundation.text.input;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.internal.ChangeTracker;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldBufferKt {
    /* renamed from: adjustTextRange-vJH6DeI, reason: not valid java name */
    public static final long m811adjustTextRangevJH6DeI(int i, int i2, int i3, long j) {
        int i4;
        int iM4218getMinimpl = TextRange.m4218getMinimpl(j);
        int iM4217getMaximpl = TextRange.m4217getMaximpl(j);
        if (iM4217getMaximpl < i) {
            return j;
        }
        if (iM4218getMinimpl <= i && i2 <= iM4217getMaximpl) {
            i4 = i3 - (i2 - i);
            if (iM4218getMinimpl == iM4217getMaximpl) {
            }
            i = iM4217getMaximpl + i4;
            return TextRangeKt.TextRange(iM4218getMinimpl, i);
        }
        if (iM4218getMinimpl > i && iM4217getMaximpl < i2) {
            i += i3;
            iM4218getMinimpl = i;
        } else if (iM4218getMinimpl >= i2) {
            i4 = i3 - (i2 - i);
        } else if (i < iM4218getMinimpl) {
            iM4218getMinimpl = i + i3;
            i = (i3 - (i2 - i)) + iM4217getMaximpl;
        }
        return TextRangeKt.TextRange(iM4218getMinimpl, i);
        iM4218getMinimpl += i4;
        i = iM4217getMaximpl + i4;
        return TextRangeKt.TextRange(iM4218getMinimpl, i);
    }

    public static final void delete(TextFieldBuffer textFieldBuffer, int i, int i2) {
        textFieldBuffer.replace(i, i2, "");
    }

    public static final void findCommonPrefixAndSuffix(CharSequence charSequence, CharSequence charSequence2, Function4 function4) {
        int i;
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int i2 = 0;
        if (charSequence.length() <= 0 || charSequence2.length() <= 0) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            boolean z = false;
            while (true) {
                if (i2 == 0) {
                    if (charSequence.charAt(i3) == charSequence2.charAt(i)) {
                        i3++;
                        i++;
                    } else {
                        i2 = 1;
                    }
                }
                if (!z) {
                    if (charSequence.charAt(length - 1) == charSequence2.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z = true;
                    }
                }
                if (i3 >= length || i >= length2 || (i2 != 0 && z)) {
                    break;
                }
            }
            i2 = i3;
        }
        if (i2 < length || i < length2) {
            function4.invoke(Integer.valueOf(i2), Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(length2));
        }
    }

    public static final void forEachChange(TextFieldBuffer.ChangeList changeList, Function2 function2) {
        for (int i = 0; i < changeList.getChangeCount(); i++) {
            ChangeTracker changeTracker = (ChangeTracker) changeList;
            function2.invoke(TextRange.m4211boximpl(changeTracker.m827getRangejx7JFs(i)), TextRange.m4211boximpl(changeTracker.m826getOriginalRangejx7JFs(i)));
        }
    }

    public static final void forEachChangeReversed(TextFieldBuffer.ChangeList changeList, Function2 function2) {
        for (int changeCount = changeList.getChangeCount() - 1; changeCount >= 0; changeCount--) {
            ChangeTracker changeTracker = (ChangeTracker) changeList;
            function2.invoke(TextRange.m4211boximpl(changeTracker.m827getRangejx7JFs(changeCount)), TextRange.m4211boximpl(changeTracker.m826getOriginalRangejx7JFs(changeCount)));
        }
    }

    public static final void insert(TextFieldBuffer textFieldBuffer, int i, String str) {
        textFieldBuffer.replace(i, i, str);
    }

    public static final void placeCursorAtEnd(TextFieldBuffer textFieldBuffer) {
        int length = textFieldBuffer.getLength();
        int length2 = textFieldBuffer.getLength() + 1;
        if (length < 0 || length >= length2) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected " + length + " to be in [0, " + length2 + ')');
        }
        textFieldBuffer.selectionInChars = TextRangeKt.TextRange(length, length);
    }

    public static final void selectAll(TextFieldBuffer textFieldBuffer) {
        textFieldBuffer.m809setSelection5zctL8(TextRangeKt.TextRange(0, textFieldBuffer.getLength()));
    }

    public static final void setSelectionCoerced(TextFieldBuffer textFieldBuffer, int i, int i2) {
        textFieldBuffer.m809setSelection5zctL8(TextRangeKt.TextRange(RangesKt___RangesKt.coerceIn(i, 0, textFieldBuffer.getLength()), RangesKt___RangesKt.coerceIn(i2, 0, textFieldBuffer.getLength())));
    }
}
