package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RecordingInputConnection_androidKt {
    private static final String DEBUG_CLASS = "RecordingInputConnection";
    public static final String TAG = "RecordingIC";

    public static final ExtractedText access$toExtractedText(TextFieldValue textFieldValue) {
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
