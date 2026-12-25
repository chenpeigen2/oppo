package androidx.compose.ui.text.input;

import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.text.TextRange;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InputState_androidKt {
    public static final ExtractedText toExtractedText(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldValue.getText();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldValue.getText().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = TextRange.m4218getMinimpl(textFieldValue.m4363getSelectiond9O1mEE());
        extractedText.selectionEnd = TextRange.m4217getMaximpl(textFieldValue.m4363getSelectiond9O1mEE());
        extractedText.flags = !StringsKt__StringsKt.contains((CharSequence) textFieldValue.getText(), '\n', false) ? 1 : 0;
        return extractedText;
    }
}
