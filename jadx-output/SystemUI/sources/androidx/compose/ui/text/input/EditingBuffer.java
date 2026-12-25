package androidx.compose.ui.text.input;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EditingBuffer {
    public static final Companion Companion = new Companion();
    private final PartialGapBuffer gapBuffer;
    public int selectionEnd;
    public int selectionStart;
    public int compositionStart = -1;
    public int compositionEnd = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public EditingBuffer(AnnotatedString annotatedString, long j) {
        this.gapBuffer = new PartialGapBuffer(annotatedString.getText());
        this.selectionStart = TextRange.m4218getMinimpl(j);
        this.selectionEnd = TextRange.m4217getMaximpl(j);
        int iM4218getMinimpl = TextRange.m4218getMinimpl(j);
        int iM4217getMaximpl = TextRange.m4217getMaximpl(j);
        if (iM4218getMinimpl < 0 || iM4218getMinimpl > annotatedString.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(annotatedString.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(iM4218getMinimpl, "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iM4217getMaximpl < 0 || iM4217getMaximpl > annotatedString.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(annotatedString.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(iM4217getMaximpl, "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iM4218getMinimpl <= iM4217getMaximpl) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(TextFieldBuffer$$ExternalSyntheticOutline0.m(iM4218getMinimpl, iM4217getMaximpl, "Do not set reversed range: ", " > "));
        throw null;
    }

    private final void setSelectionEnd(int i) {
        if (!(i >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot set selectionEnd to a negative value: " + i);
        }
        this.selectionEnd = i;
    }

    private final void setSelectionStart(int i) {
        if (!(i >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot set selectionStart to a negative value: " + i);
        }
        this.selectionStart = i;
    }

    public final void delete$ui_text(int i, int i2) {
        long jTextRange = TextRangeKt.TextRange(i, i2);
        this.gapBuffer.replace(i, i2, "");
        long jM4301updateRangeAfterDeletepWDy79M = EditingBufferKt.m4301updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(this.selectionStart, this.selectionEnd), jTextRange);
        setSelectionStart(TextRange.m4218getMinimpl(jM4301updateRangeAfterDeletepWDy79M));
        setSelectionEnd(TextRange.m4217getMaximpl(jM4301updateRangeAfterDeletepWDy79M));
        int i3 = this.compositionStart;
        if (i3 != -1) {
            long jM4301updateRangeAfterDeletepWDy79M2 = EditingBufferKt.m4301updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(i3, this.compositionEnd), jTextRange);
            if (TextRange.m4215getCollapsedimpl(jM4301updateRangeAfterDeletepWDy79M2)) {
                this.compositionStart = -1;
                this.compositionEnd = -1;
            } else {
                this.compositionStart = TextRange.m4218getMinimpl(jM4301updateRangeAfterDeletepWDy79M2);
                this.compositionEnd = TextRange.m4217getMaximpl(jM4301updateRangeAfterDeletepWDy79M2);
            }
        }
    }

    public final char get$ui_text(int i) {
        return this.gapBuffer.get(i);
    }

    /* renamed from: getComposition-MzsxiRA$ui_text, reason: not valid java name */
    public final TextRange m4299getCompositionMzsxiRA$ui_text() {
        int i = this.compositionStart;
        if (i != -1) {
            return TextRange.m4211boximpl(TextRangeKt.TextRange(i, this.compositionEnd));
        }
        return null;
    }

    public final int getCompositionEnd$ui_text() {
        return this.compositionEnd;
    }

    public final int getCompositionStart$ui_text() {
        return this.compositionStart;
    }

    public final int getCursor$ui_text() {
        int i = this.selectionStart;
        int i2 = this.selectionEnd;
        if (i == i2) {
            return i2;
        }
        return -1;
    }

    public final int getLength$ui_text() {
        return this.gapBuffer.getLength();
    }

    /* renamed from: getSelection-d9O1mEE$ui_text, reason: not valid java name */
    public final long m4300getSelectiond9O1mEE$ui_text() {
        return TextRangeKt.TextRange(this.selectionStart, this.selectionEnd);
    }

    public final int getSelectionEnd$ui_text() {
        return this.selectionEnd;
    }

    public final int getSelectionStart$ui_text() {
        return this.selectionStart;
    }

    public final void replace$ui_text(int i, int i2, String str) {
        if (i < 0 || i > this.gapBuffer.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(this.gapBuffer.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > this.gapBuffer.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(this.gapBuffer.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "end (", ") offset is outside of text region "));
        } else {
            if (i > i2) {
                Path$$ExternalSyntheticBUOutline0.m(TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "Do not set reversed range: ", " > "));
                return;
            }
            this.gapBuffer.replace(i, i2, str);
            setSelectionStart(str.length() + i);
            setSelectionEnd(str.length() + i);
            this.compositionStart = -1;
            this.compositionEnd = -1;
        }
    }

    public final void setComposition$ui_text(int i, int i2) {
        if (i < 0 || i > this.gapBuffer.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(this.gapBuffer.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "start (", ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > this.gapBuffer.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(this.gapBuffer.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            Path$$ExternalSyntheticBUOutline0.m(TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.compositionStart = i;
            this.compositionEnd = i2;
        }
    }

    public final void setCursor$ui_text(int i) {
        setSelection$ui_text(i, i);
    }

    public final void setSelection$ui_text(int i, int i2) {
        if (i < 0 || i > this.gapBuffer.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(this.gapBuffer.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "start (", ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > this.gapBuffer.getLength()) {
            Regex$$ExternalSyntheticBUOutline0.m(this.gapBuffer.getLength(), ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            Path$$ExternalSyntheticBUOutline0.m(TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "Do not set reversed range: ", " > "));
        } else {
            setSelectionStart(i);
            setSelectionEnd(i2);
        }
    }

    public final AnnotatedString toAnnotatedString$ui_text() {
        return new AnnotatedString(toString());
    }

    public String toString() {
        return this.gapBuffer.toString();
    }

    public final void replace$ui_text(int i, int i2, AnnotatedString annotatedString) {
        replace$ui_text(i, i2, annotatedString.getText());
    }
}
