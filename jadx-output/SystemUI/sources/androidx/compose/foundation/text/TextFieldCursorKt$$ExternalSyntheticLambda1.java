package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldCursorKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ CursorAnimationState f$0;
    public /* synthetic */ OffsetMapping f$1;
    public /* synthetic */ TextFieldValue f$2;
    public /* synthetic */ LegacyTextFieldState f$3;
    public /* synthetic */ Brush f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rect rect;
        TextLayoutResult value;
        CursorAnimationState cursorAnimationState = this.f$0;
        OffsetMapping offsetMapping = this.f$1;
        TextFieldValue textFieldValue = this.f$2;
        LegacyTextFieldState legacyTextFieldState = this.f$3;
        Brush brush = this.f$4;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        float cursorAlpha = cursorAnimationState.getCursorAlpha();
        if (cursorAlpha != 0.0f) {
            long jM4363getSelectiond9O1mEE = textFieldValue.m4363getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (jM4363getSelectiond9O1mEE >> 32));
            TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
            if (layoutResult == null || (value = layoutResult.getValue()) == null || (rect = value.getCursorRect(iOriginalToTransformed)) == null) {
                rect = new Rect(0.0f, 0.0f, 0.0f, 0.0f);
            }
            float fFloor = (float) Math.floor(layoutNodeDrawScope.mo239toPx0680j_4(TextFieldCursor_androidKt.getDefaultCursorThickness()));
            float f = fFloor < 1.0f ? 1.0f : fFloor;
            float f2 = f / 2.0f;
            float left = rect.getLeft() + f2;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32)) - f2;
            if (left > fIntBitsToFloat) {
                left = fIntBitsToFloat;
            }
            if (left >= f2) {
                f2 = left;
            }
            float fFloor2 = ((int) f) % 2 == 1 ? ((float) Math.floor(f2)) + 0.5f : (float) Math.rint(f2);
            layoutNodeDrawScope.mo3217drawLine1RTmtNc(brush, (Float.floatToRawIntBits(rect.getTop()) & 4294967295L) | (Float.floatToRawIntBits(fFloor2) << 32), (Float.floatToRawIntBits(fFloor2) << 32) | (Float.floatToRawIntBits(rect.getBottom()) & 4294967295L), f, Stroke.Companion.m3262getDefaultCapKaPHkGw(), null, cursorAlpha, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
        }
        return Unit.INSTANCE;
    }
}
