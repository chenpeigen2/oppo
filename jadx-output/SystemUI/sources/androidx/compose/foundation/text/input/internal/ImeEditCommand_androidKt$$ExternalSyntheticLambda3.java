package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ImeEditCommand_androidKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        int i = this.f$1;
        TextFieldBuffer textFieldBuffer = (TextFieldBuffer) obj;
        TextRange textRangeM805getCompositionMzsxiRA$foundation = textFieldBuffer.m805getCompositionMzsxiRA$foundation();
        if (textRangeM805getCompositionMzsxiRA$foundation != null) {
            long j = textRangeM805getCompositionMzsxiRA$foundation.packedValue;
            ImeEditCommand_androidKt.imeReplace(textFieldBuffer, (int) (j >> 32), (int) (j & 4294967295L), str);
        } else {
            ImeEditCommand_androidKt.imeReplace(textFieldBuffer, TextRange.m4218getMinimpl(textFieldBuffer.m807getSelectiond9O1mEE()), TextRange.m4217getMaximpl(textFieldBuffer.m807getSelectiond9O1mEE()), str);
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i > 0 ? (r1 + i) - 1 : (TextRange.m4218getMinimpl(textFieldBuffer.m807getSelectiond9O1mEE()) + i) - str.length(), 0, textFieldBuffer.getLength());
        textFieldBuffer.m809setSelection5zctL8(TextRangeKt.TextRange(iCoerceIn, iCoerceIn));
        return Unit.INSTANCE;
    }
}
