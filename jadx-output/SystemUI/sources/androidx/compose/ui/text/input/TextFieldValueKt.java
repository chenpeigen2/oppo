package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldValueKt {
    public static final AnnotatedString getSelectedText(TextFieldValue textFieldValue) {
        return textFieldValue.getAnnotatedString().m4120subSequence5zctL8(textFieldValue.m4363getSelectiond9O1mEE());
    }

    public static final AnnotatedString getTextAfterSelection(TextFieldValue textFieldValue, int i) {
        AnnotatedString annotatedString = textFieldValue.getAnnotatedString();
        int iM4217getMaximpl = TextRange.m4217getMaximpl(textFieldValue.m4363getSelectiond9O1mEE());
        int iM4217getMaximpl2 = TextRange.m4217getMaximpl(textFieldValue.m4363getSelectiond9O1mEE());
        int length = iM4217getMaximpl2 + i;
        if (((i ^ length) & (iM4217getMaximpl2 ^ length)) < 0) {
            length = textFieldValue.getText().length();
        }
        return annotatedString.subSequence(iM4217getMaximpl, Math.min(length, textFieldValue.getText().length()));
    }

    public static final AnnotatedString getTextBeforeSelection(TextFieldValue textFieldValue, int i) {
        AnnotatedString annotatedString = textFieldValue.getAnnotatedString();
        int iM4218getMinimpl = TextRange.m4218getMinimpl(textFieldValue.m4363getSelectiond9O1mEE());
        int i2 = iM4218getMinimpl - i;
        if (((i ^ iM4218getMinimpl) & (iM4218getMinimpl ^ i2)) < 0) {
            i2 = 0;
        }
        return annotatedString.subSequence(Math.max(0, i2), TextRange.m4218getMinimpl(textFieldValue.m4363getSelectiond9O1mEE()));
    }
}
