package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSelectionManager$cursorDragObserver$1 implements TextDragObserver {
    public /* synthetic */ TextFieldSelectionManager this$0;

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDown-k-4lQ0M */
    public final void mo761onDownk4lQ0M() {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDrag-k-4lQ0M */
    public final void mo762onDragk4lQ0M(long j) {
        TextLayoutResultProxy layoutResult;
        HapticFeedback hapticFeedBack;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.dragTotalDistance = Offset.m2835plusMKHz9U(textFieldSelectionManager.dragTotalDistance, j);
        LegacyTextFieldState state$foundation = textFieldSelectionManager.getState$foundation();
        if (state$foundation == null || (layoutResult = state$foundation.getLayoutResult()) == null) {
            return;
        }
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(Offset.m2828boximpl(Offset.m2835plusMKHz9U(textFieldSelectionManager.dragBeginPosition, textFieldSelectionManager.dragTotalDistance)));
        OffsetMapping offsetMapping$foundation = textFieldSelectionManager.getOffsetMapping$foundation();
        Offset offsetM1014getCurrentDragPosition_m7T9E = textFieldSelectionManager.m1014getCurrentDragPosition_m7T9E();
        offsetM1014getCurrentDragPosition_m7T9E.getClass();
        int iTransformedToOriginal = offsetMapping$foundation.transformedToOriginal(layoutResult.m783getOffsetForPosition3MmeM6k(offsetM1014getCurrentDragPosition_m7T9E.packedValue, true));
        long jTextRange = TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal);
        if (TextRange.m4214equalsimpl0(jTextRange, textFieldSelectionManager.getValue$foundation().m4363getSelectiond9O1mEE())) {
            return;
        }
        LegacyTextFieldState state$foundation2 = textFieldSelectionManager.getState$foundation();
        if ((state$foundation2 == null || state$foundation2.isInTouchMode()) && (hapticFeedBack = textFieldSelectionManager.getHapticFeedBack()) != null) {
            ((PlatformHapticFeedback) hapticFeedBack).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3361getTextHandleMove5zf0vsI());
        }
        textFieldSelectionManager.getOnValueChange$foundation().invoke(TextFieldSelectionManager.m1011createTextFieldValueFDrldGo(textFieldSelectionManager.getValue$foundation().getAnnotatedString(), jTextRange));
        textFieldSelectionManager.m1019setLatestSelectionOEnZFl4$foundation(TextRange.m4211boximpl(jTextRange));
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onStart-3MmeM6k */
    public final void mo763onStart3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
        TextLayoutResultProxy layoutResult;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        long jM976getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m976getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager.m1016getHandlePositiontuRUvjQ$foundation(true));
        LegacyTextFieldState state$foundation = textFieldSelectionManager.getState$foundation();
        if (state$foundation == null || (layoutResult = state$foundation.getLayoutResult()) == null) {
            return;
        }
        long jM786translateInnerToDecorationCoordinatesMKHz9U$foundation = layoutResult.m786translateInnerToDecorationCoordinatesMKHz9U$foundation(jM976getAdjustedCoordinatesk4lQ0M);
        textFieldSelectionManager.dragBeginPosition = jM786translateInnerToDecorationCoordinatesMKHz9U$foundation;
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(Offset.m2828boximpl(jM786translateInnerToDecorationCoordinatesMKHz9U$foundation));
        textFieldSelectionManager.dragTotalDistance = Offset.Companion.m2843getZeroF1C5BW0();
        textFieldSelectionManager.setDraggingHandle(Handle.Cursor);
        textFieldSelectionManager.updateFloatingToolbar(false);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.setDraggingHandle(null);
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(null);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.setDraggingHandle(null);
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(null);
    }
}
