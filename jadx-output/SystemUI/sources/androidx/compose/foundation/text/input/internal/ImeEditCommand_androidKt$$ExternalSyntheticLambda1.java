package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ImeEditCommand_androidKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ImeEditCommandScope f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ ImeEditCommand_androidKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ImeEditCommandScope imeEditCommandScope = this.f$0;
                int i = this.f$1;
                int i2 = this.f$2;
                TextFieldBuffer textFieldBuffer = (TextFieldBuffer) obj;
                long jMo825mapToTransformedGEjPoXI = imeEditCommandScope.mo825mapToTransformedGEjPoXI(TextRangeKt.TextRange(0, textFieldBuffer.getLength()));
                int iM4218getMinimpl = TextRange.m4218getMinimpl(jMo825mapToTransformedGEjPoXI);
                int iM4217getMaximpl = TextRange.m4217getMaximpl(jMo825mapToTransformedGEjPoXI);
                if (i < iM4218getMinimpl) {
                    i = iM4218getMinimpl;
                }
                if (i <= iM4217getMaximpl) {
                    iM4217getMaximpl = i;
                }
                int iM4218getMinimpl2 = TextRange.m4218getMinimpl(jMo825mapToTransformedGEjPoXI);
                int iM4217getMaximpl2 = TextRange.m4217getMaximpl(jMo825mapToTransformedGEjPoXI);
                if (i2 < iM4218getMinimpl2) {
                    i2 = iM4218getMinimpl2;
                }
                if (i2 <= iM4217getMaximpl2) {
                    iM4217getMaximpl2 = i2;
                }
                textFieldBuffer.m809setSelection5zctL8(imeEditCommandScope.mo824mapFromTransformedGEjPoXI(TextRangeKt.TextRange(iM4217getMaximpl, iM4217getMaximpl2)));
                break;
            case 1:
                int i3 = this.f$1;
                int i4 = this.f$2;
                ImeEditCommandScope imeEditCommandScope2 = this.f$0;
                TextFieldBuffer textFieldBuffer2 = (TextFieldBuffer) obj;
                if (i3 < 0 || i4 < 0) {
                    InlineClassHelperKt.throwIllegalArgumentException("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i4 + " respectively.");
                }
                long jMo825mapToTransformedGEjPoXI2 = imeEditCommandScope2.mo825mapToTransformedGEjPoXI(textFieldBuffer2.m807getSelectiond9O1mEE());
                int iM4217getMaximpl3 = TextRange.m4217getMaximpl(jMo825mapToTransformedGEjPoXI2);
                int transformedLength = iM4217getMaximpl3 + i4;
                if (((i4 ^ transformedLength) & (iM4217getMaximpl3 ^ transformedLength)) < 0) {
                    transformedLength = imeEditCommandScope2.getTransformedLength();
                }
                long jMo824mapFromTransformedGEjPoXI = imeEditCommandScope2.mo824mapFromTransformedGEjPoXI(TextRangeKt.TextRange(TextRange.m4217getMaximpl(jMo825mapToTransformedGEjPoXI2), Math.min(transformedLength, imeEditCommandScope2.getTransformedLength())));
                ImeEditCommand_androidKt.imeDelete(textFieldBuffer2, TextRange.m4218getMinimpl(jMo824mapFromTransformedGEjPoXI), TextRange.m4217getMaximpl(jMo824mapFromTransformedGEjPoXI));
                int iM4218getMinimpl3 = TextRange.m4218getMinimpl(jMo825mapToTransformedGEjPoXI2);
                int i5 = iM4218getMinimpl3 - i3;
                if (((i3 ^ iM4218getMinimpl3) & (iM4218getMinimpl3 ^ i5)) < 0) {
                    i5 = 0;
                }
                long jMo824mapFromTransformedGEjPoXI2 = imeEditCommandScope2.mo824mapFromTransformedGEjPoXI(TextRangeKt.TextRange(Math.max(0, i5), TextRange.m4218getMinimpl(jMo825mapToTransformedGEjPoXI2)));
                ImeEditCommand_androidKt.imeDelete(textFieldBuffer2, TextRange.m4218getMinimpl(jMo824mapFromTransformedGEjPoXI2), TextRange.m4217getMaximpl(jMo824mapFromTransformedGEjPoXI2));
                break;
            default:
                int i6 = this.f$1;
                int i7 = this.f$2;
                ImeEditCommandScope imeEditCommandScope3 = this.f$0;
                TextFieldBuffer textFieldBuffer3 = (TextFieldBuffer) obj;
                if (textFieldBuffer3.hasComposition$foundation()) {
                    textFieldBuffer3.commitComposition$foundation();
                }
                if (i6 < 0) {
                    i6 = 0;
                }
                if (i7 < 0) {
                    i7 = 0;
                }
                long jMo824mapFromTransformedGEjPoXI3 = imeEditCommandScope3.mo824mapFromTransformedGEjPoXI(TextRangeKt.TextRange(i6, i7));
                int iCoerceIn = RangesKt___RangesKt.coerceIn(TextRange.m4218getMinimpl(jMo824mapFromTransformedGEjPoXI3), 0, textFieldBuffer3.getLength());
                int iCoerceIn2 = RangesKt___RangesKt.coerceIn(TextRange.m4217getMaximpl(jMo824mapFromTransformedGEjPoXI3), 0, textFieldBuffer3.getLength());
                if (iCoerceIn != iCoerceIn2) {
                    if (iCoerceIn < iCoerceIn2) {
                        textFieldBuffer3.setComposition$foundation(iCoerceIn, iCoerceIn2, null);
                    } else {
                        textFieldBuffer3.setComposition$foundation(iCoerceIn2, iCoerceIn, null);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
