package androidx.compose.foundation.text.input;

import androidx.compose.ui.text.TextRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldCharSequenceKt {
    public static final CharSequence getSelectedText(TextFieldCharSequence textFieldCharSequence) {
        return textFieldCharSequence.subSequence(TextRange.m4218getMinimpl(textFieldCharSequence.m813getSelectiond9O1mEE()), TextRange.m4217getMaximpl(textFieldCharSequence.m813getSelectiond9O1mEE()));
    }

    public static final CharSequence getTextAfterSelection(TextFieldCharSequence textFieldCharSequence, int i) {
        int iM4217getMaximpl = TextRange.m4217getMaximpl(textFieldCharSequence.m813getSelectiond9O1mEE());
        int iM4217getMaximpl2 = TextRange.m4217getMaximpl(textFieldCharSequence.m813getSelectiond9O1mEE());
        int length = iM4217getMaximpl2 + i;
        if (((i ^ length) & (iM4217getMaximpl2 ^ length)) < 0) {
            length = textFieldCharSequence.getLength();
        }
        return textFieldCharSequence.subSequence(iM4217getMaximpl, Math.min(length, textFieldCharSequence.getLength()));
    }

    public static final CharSequence getTextBeforeSelection(TextFieldCharSequence textFieldCharSequence, int i) {
        int iM4218getMinimpl = TextRange.m4218getMinimpl(textFieldCharSequence.m813getSelectiond9O1mEE());
        int i2 = iM4218getMinimpl - i;
        if (((i ^ iM4218getMinimpl) & (iM4218getMinimpl ^ i2)) < 0) {
            i2 = 0;
        }
        return textFieldCharSequence.subSequence(Math.max(0, i2), TextRange.m4218getMinimpl(textFieldCharSequence.m813getSelectiond9O1mEE()));
    }
}
