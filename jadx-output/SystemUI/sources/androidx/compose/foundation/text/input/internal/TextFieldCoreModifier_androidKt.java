package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.text.TextLayoutResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldCoreModifier_androidKt {
    public static final void drawCursor(TextFieldCoreModifierNode textFieldCoreModifierNode, DrawScope drawScope, Brush brush, boolean z, CursorAnimationState cursorAnimationState, TextFieldSelectionState textFieldSelectionState) {
        TextFieldCoreModifierKt.drawDefaultCursor(textFieldCoreModifierNode, drawScope, brush, z, cursorAnimationState, textFieldSelectionState);
    }

    /* renamed from: drawSelectionHighlight-YmzfRxQ, reason: not valid java name */
    public static final void m855drawSelectionHighlightYmzfRxQ(TextFieldCoreModifierNode textFieldCoreModifierNode, DrawScope drawScope, long j, TextLayoutResult textLayoutResult) {
        TextFieldCoreModifierKt.m852drawDefaultSelectionHighlightYmzfRxQ(textFieldCoreModifierNode, drawScope, j, textLayoutResult);
    }
}
