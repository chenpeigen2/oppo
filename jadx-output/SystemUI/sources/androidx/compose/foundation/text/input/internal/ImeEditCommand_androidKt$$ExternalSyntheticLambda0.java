package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.ui.text.TextRange;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ImeEditCommand_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        TextFieldBuffer textFieldBuffer = (TextFieldBuffer) obj;
        if (i < 0 || i2 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
        }
        int i3 = 0;
        int i4 = 0;
        int iM4218getMinimpl = 0;
        while (true) {
            if (i4 < i) {
                int i5 = iM4218getMinimpl + 1;
                if (TextRange.m4218getMinimpl(textFieldBuffer.m807getSelectiond9O1mEE()) <= i5) {
                    iM4218getMinimpl = TextRange.m4218getMinimpl(textFieldBuffer.m807getSelectiond9O1mEE());
                    break;
                }
                iM4218getMinimpl = (Character.isHighSurrogate(textFieldBuffer.asCharSequence().charAt((TextRange.m4218getMinimpl(textFieldBuffer.m807getSelectiond9O1mEE()) - i5) + (-1))) && Character.isLowSurrogate(textFieldBuffer.asCharSequence().charAt(TextRange.m4218getMinimpl(textFieldBuffer.m807getSelectiond9O1mEE()) - i5))) ? iM4218getMinimpl + 2 : i5;
                i4++;
            } else {
                break;
            }
        }
        int length = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i6 = length + 1;
            if (TextRange.m4217getMaximpl(textFieldBuffer.m807getSelectiond9O1mEE()) + i6 >= textFieldBuffer.getLength()) {
                length = textFieldBuffer.getLength() - TextRange.m4217getMaximpl(textFieldBuffer.m807getSelectiond9O1mEE());
                break;
            }
            length = (Character.isHighSurrogate(textFieldBuffer.asCharSequence().charAt((TextRange.m4217getMaximpl(textFieldBuffer.m807getSelectiond9O1mEE()) + i6) + (-1))) && Character.isLowSurrogate(textFieldBuffer.asCharSequence().charAt(TextRange.m4217getMaximpl(textFieldBuffer.m807getSelectiond9O1mEE()) + i6))) ? length + 2 : i6;
            i3++;
        }
        ImeEditCommand_androidKt.imeDelete(textFieldBuffer, TextRange.m4217getMaximpl(textFieldBuffer.m807getSelectiond9O1mEE()), TextRange.m4217getMaximpl(textFieldBuffer.m807getSelectiond9O1mEE()) + length);
        ImeEditCommand_androidKt.imeDelete(textFieldBuffer, TextRange.m4218getMinimpl(textFieldBuffer.m807getSelectiond9O1mEE()) - iM4218getMinimpl, TextRange.m4218getMinimpl(textFieldBuffer.m807getSelectiond9O1mEE()));
        return Unit.INSTANCE;
    }
}
