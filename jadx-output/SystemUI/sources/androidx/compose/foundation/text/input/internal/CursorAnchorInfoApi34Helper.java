package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CursorAnchorInfoApi34Helper {
    public static final CursorAnchorInfoApi34Helper INSTANCE = new CursorAnchorInfoApi34Helper();

    public static final CursorAnchorInfo.Builder addVisibleLineBounds(CursorAnchorInfo.Builder builder, TextLayoutResult textLayoutResult, Rect rect) {
        if (!rect.isEmpty()) {
            int lineCount = textLayoutResult.getLineCount() - 1;
            if (lineCount < 0) {
                lineCount = 0;
            }
            int iCoerceIn = RangesKt___RangesKt.coerceIn(textLayoutResult.getLineForVerticalPosition(rect.getTop()), 0, lineCount);
            int iCoerceIn2 = RangesKt___RangesKt.coerceIn(textLayoutResult.getLineForVerticalPosition(rect.getBottom()), 0, lineCount);
            if (iCoerceIn <= iCoerceIn2) {
                while (true) {
                    builder.addVisibleLineBounds(textLayoutResult.getLineLeft(iCoerceIn), textLayoutResult.getLineTop(iCoerceIn), textLayoutResult.getLineRight(iCoerceIn), textLayoutResult.getLineBottom(iCoerceIn));
                    if (iCoerceIn == iCoerceIn2) {
                        break;
                    }
                    iCoerceIn++;
                }
            }
        }
        return builder;
    }
}
