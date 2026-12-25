package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda9 implements TextRangeScopeMeasurePolicy {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ AnnotatedString.Range f$1;

    @Override // androidx.compose.foundation.text.TextRangeScopeMeasurePolicy
    public final TextRangeLayoutMeasureResult measure(TextRangeLayoutMeasureScope textRangeLayoutMeasureScope) {
        TextLinkScope textLinkScope = this.f$0;
        AnnotatedString.Range range = this.f$1;
        TextLayoutResult textLayoutResult = textLinkScope.getTextLayoutResult();
        final int i = 0;
        if (textLayoutResult == null) {
            return textRangeLayoutMeasureScope.layout(0, 0, new Function0() { // from class: androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i) {
                    }
                    return IntOffset.m4547boximpl(IntOffset.Companion.m4554getZeronOccac());
                }
            });
        }
        AnnotatedString.Range rangeCalculateVisibleLinkRange = TextLinkScope.calculateVisibleLinkRange(range, textLayoutResult);
        final int i2 = 1;
        if (rangeCalculateVisibleLinkRange == null) {
            return textRangeLayoutMeasureScope.layout(0, 0, new Function0() { // from class: androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i2) {
                    }
                    return IntOffset.m4547boximpl(IntOffset.Companion.m4554getZeronOccac());
                }
            });
        }
        IntRect intRectRoundToIntRect = IntRectKt.roundToIntRect(textLayoutResult.getPathForRange(rangeCalculateVisibleLinkRange.getStart(), rangeCalculateVisibleLinkRange.getEnd()).getBounds());
        int width = intRectRoundToIntRect.getWidth();
        int height = intRectRoundToIntRect.getHeight();
        TextLinkScope$$ExternalSyntheticLambda5 textLinkScope$$ExternalSyntheticLambda5 = new TextLinkScope$$ExternalSyntheticLambda5(1);
        textLinkScope$$ExternalSyntheticLambda5.f$0 = intRectRoundToIntRect;
        VarHandle.storeStoreFence();
        return textRangeLayoutMeasureScope.layout(width, height, textLinkScope$$ExternalSyntheticLambda5);
    }
}
