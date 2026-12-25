package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldCoreModifierKt {
    public static final float DefaultCursorThickness = Dp.m4514constructorimpl(2.0f);

    public static final void drawDefaultCursor(TextFieldCoreModifierNode textFieldCoreModifierNode, DrawScope drawScope, Brush brush, boolean z, CursorAnimationState cursorAnimationState, TextFieldSelectionState textFieldSelectionState) {
        float cursorAlpha = cursorAnimationState != null ? cursorAnimationState.getCursorAlpha() : 0.0f;
        if (cursorAlpha != 0.0f && z) {
            Rect cursorRect = textFieldSelectionState.getCursorRect();
            drawScope.mo3217drawLine1RTmtNc(brush, cursorRect.m2855getTopCenterF1C5BW0(), cursorRect.m2848getBottomCenterF1C5BW0(), cursorRect.getRight() - cursorRect.getLeft(), Stroke.Companion.m3262getDefaultCapKaPHkGw(), null, cursorAlpha, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
        }
    }

    /* renamed from: drawDefaultSelectionHighlight-YmzfRxQ, reason: not valid java name */
    public static final void m852drawDefaultSelectionHighlightYmzfRxQ(TextFieldCoreModifierNode textFieldCoreModifierNode, DrawScope drawScope, long j, TextLayoutResult textLayoutResult) {
        int iM4218getMinimpl = TextRange.m4218getMinimpl(j);
        int iM4217getMaximpl = TextRange.m4217getMaximpl(j);
        if (iM4218getMinimpl != iM4217getMaximpl) {
            DrawScope.m3251drawPathLG529CI$default(drawScope, textLayoutResult.getPathForRange(iM4218getMinimpl, iM4217getMaximpl), ((TextSelectionColors) CompositionLocalConsumerModifierNodeKt.currentValueOf(textFieldCoreModifierNode, TextSelectionColorsKt.getLocalTextSelectionColors())).m1022getBackgroundColor0d7_KjU(), null, 0, 60);
        }
    }
}
