package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionAdjustmentKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SelectableInfo f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ SelectionLayout f$3;
    public /* synthetic */ Lazy f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SelectableInfo selectableInfo = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        SelectionLayout selectionLayout = this.f$3;
        int iIntValue = ((Number) this.f$4.getValue()).intValue();
        boolean zIsStartHandle = selectionLayout.isStartHandle();
        boolean z = selectionLayout.getCrossStatus() == CrossStatus.CROSSED;
        long jM4206getWordBoundaryjx7JFs = selectableInfo.getTextLayoutResult().m4206getWordBoundaryjx7JFs(i);
        TextLayoutResult textLayoutResult = selectableInfo.getTextLayoutResult();
        TextRange.Companion companion = TextRange.Companion;
        int lineStart = (int) (jM4206getWordBoundaryjx7JFs >> 32);
        if (textLayoutResult.getLineForOffset(lineStart) != iIntValue) {
            lineStart = iIntValue >= selectableInfo.getTextLayoutResult().getLineCount() ? selectableInfo.getTextLayoutResult().getLineStart(selectableInfo.getTextLayoutResult().getLineCount() - 1) : selectableInfo.getTextLayoutResult().getLineStart(iIntValue);
        }
        int lineEnd = (int) (jM4206getWordBoundaryjx7JFs & 4294967295L);
        if (selectableInfo.getTextLayoutResult().getLineForOffset(lineEnd) != iIntValue) {
            lineEnd = iIntValue >= selectableInfo.getTextLayoutResult().getLineCount() ? selectableInfo.getTextLayoutResult().multiParagraph.getLineEnd(selectableInfo.getTextLayoutResult().getLineCount() - 1, false) : selectableInfo.getTextLayoutResult().multiParagraph.getLineEnd(iIntValue, false);
        }
        if (lineStart == i2) {
            return selectableInfo.anchorForOffset(lineEnd);
        }
        if (lineEnd == i2) {
            return selectableInfo.anchorForOffset(lineStart);
        }
        if (!(zIsStartHandle ^ z) ? i >= lineStart : i > lineEnd) {
            lineStart = lineEnd;
        }
        return selectableInfo.anchorForOffset(lineStart);
    }
}
