package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EditProcessor {
    private EditingBuffer mBuffer;
    private TextFieldValue mBufferState;

    public EditProcessor() {
        TextFieldValue textFieldValue = new TextFieldValue(AnnotatedStringKt.emptyAnnotatedString(), TextRange.Companion.m4221getZerod9O1mEE(), (TextRange) null);
        this.mBufferState = textFieldValue;
        this.mBuffer = new EditingBuffer(textFieldValue.getAnnotatedString(), this.mBufferState.m4363getSelectiond9O1mEE());
    }

    public final TextFieldValue apply(List<? extends EditCommand> list) {
        EditCommand editCommand;
        Exception e;
        EditCommand editCommand2;
        try {
            int size = list.size();
            int i = 0;
            editCommand = null;
            while (i < size) {
                try {
                    editCommand2 = list.get(i);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    editCommand2.applyTo(this.mBuffer);
                    i++;
                    editCommand = editCommand2;
                } catch (Exception e3) {
                    e = e3;
                    editCommand = editCommand2;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Error while applying EditCommand batch to buffer (length=" + this.mBuffer.getLength$ui_text() + ", composition=" + this.mBuffer.m4299getCompositionMzsxiRA$ui_text() + ", selection=" + ((Object) TextRange.m4220toStringimpl(this.mBuffer.m4300getSelectiond9O1mEE$ui_text())) + "):");
                    sb.append('\n');
                    EditProcessor$$ExternalSyntheticLambda0 editProcessor$$ExternalSyntheticLambda0 = new EditProcessor$$ExternalSyntheticLambda0();
                    editProcessor$$ExternalSyntheticLambda0.f$0 = editCommand;
                    editProcessor$$ExternalSyntheticLambda0.f$1 = this;
                    VarHandle.storeStoreFence();
                    CollectionsKt___CollectionsKt.joinTo$default(list, sb, OplusKeyguardSimInputViewController.LINE_BREAKS, editProcessor$$ExternalSyntheticLambda0, 60);
                    throw new RuntimeException(sb.toString(), e);
                }
            }
            AnnotatedString annotatedString$ui_text = this.mBuffer.toAnnotatedString$ui_text();
            long jM4300getSelectiond9O1mEE$ui_text = this.mBuffer.m4300getSelectiond9O1mEE$ui_text();
            TextRange textRangeM4211boximpl = TextRange.m4219getReversedimpl(this.mBufferState.m4363getSelectiond9O1mEE()) ? null : TextRange.m4211boximpl(jM4300getSelectiond9O1mEE$ui_text);
            TextFieldValue textFieldValue = new TextFieldValue(annotatedString$ui_text, textRangeM4211boximpl != null ? textRangeM4211boximpl.packedValue : TextRangeKt.TextRange(TextRange.m4217getMaximpl(jM4300getSelectiond9O1mEE$ui_text), TextRange.m4218getMinimpl(jM4300getSelectiond9O1mEE$ui_text)), this.mBuffer.m4299getCompositionMzsxiRA$ui_text());
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (Exception e4) {
            editCommand = null;
            e = e4;
        }
    }

    public final EditingBuffer getMBuffer$ui_text() {
        return this.mBuffer;
    }

    public final TextFieldValue getMBufferState$ui_text() {
        return this.mBufferState;
    }

    public final void reset(TextFieldValue textFieldValue, TextInputSession textInputSession) {
        boolean zAreEqual = Intrinsics.areEqual(textFieldValue.m4362getCompositionMzsxiRA(), this.mBuffer.m4299getCompositionMzsxiRA$ui_text());
        boolean z = true;
        boolean z2 = false;
        if (!Intrinsics.areEqual(this.mBufferState.getAnnotatedString().getText(), textFieldValue.getAnnotatedString().getText())) {
            this.mBuffer = new EditingBuffer(textFieldValue.getAnnotatedString(), textFieldValue.m4363getSelectiond9O1mEE());
        } else if (TextRange.m4214equalsimpl0(this.mBufferState.m4363getSelectiond9O1mEE(), textFieldValue.m4363getSelectiond9O1mEE())) {
            z = false;
        } else {
            this.mBuffer.setSelection$ui_text(TextRange.m4218getMinimpl(textFieldValue.m4363getSelectiond9O1mEE()), TextRange.m4217getMaximpl(textFieldValue.m4363getSelectiond9O1mEE()));
            z2 = true;
            z = false;
        }
        if (textFieldValue.m4362getCompositionMzsxiRA() == null) {
            EditingBuffer editingBuffer = this.mBuffer;
            editingBuffer.compositionStart = -1;
            editingBuffer.compositionEnd = -1;
        } else if (!TextRange.m4215getCollapsedimpl(textFieldValue.m4362getCompositionMzsxiRA().packedValue)) {
            this.mBuffer.setComposition$ui_text(TextRange.m4218getMinimpl(textFieldValue.m4362getCompositionMzsxiRA().packedValue), TextRange.m4217getMaximpl(textFieldValue.m4362getCompositionMzsxiRA().packedValue));
        }
        if (z || (!z2 && !zAreEqual)) {
            EditingBuffer editingBuffer2 = this.mBuffer;
            editingBuffer2.compositionStart = -1;
            editingBuffer2.compositionEnd = -1;
            textFieldValue = TextFieldValue.m4358copy3r_uNRQ$default(textFieldValue, null, 0L, 3);
        }
        TextFieldValue textFieldValue2 = this.mBufferState;
        this.mBufferState = textFieldValue;
        if (textInputSession != null) {
            textInputSession.updateState(textFieldValue2, textFieldValue);
        }
    }

    public final TextFieldValue toTextFieldValue() {
        return this.mBufferState;
    }
}
