package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.text.input.TextFieldValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSelectionManager$handleDragObserver$1 implements TextDragObserver {
    public /* synthetic */ boolean $isStartHandle;
    public /* synthetic */ TextFieldSelectionManager this$0;

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDown-k-4lQ0M */
    public final void mo761onDownk4lQ0M() {
        TextLayoutResultProxy layoutResult;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        boolean z = this.$isStartHandle;
        textFieldSelectionManager.setDraggingHandle(z ? Handle.SelectionStart : Handle.SelectionEnd);
        long jM976getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m976getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager.m1016getHandlePositiontuRUvjQ$foundation(z));
        LegacyTextFieldState state$foundation = textFieldSelectionManager.getState$foundation();
        if (state$foundation == null || (layoutResult = state$foundation.getLayoutResult()) == null) {
            return;
        }
        long jM786translateInnerToDecorationCoordinatesMKHz9U$foundation = layoutResult.m786translateInnerToDecorationCoordinatesMKHz9U$foundation(jM976getAdjustedCoordinatesk4lQ0M);
        textFieldSelectionManager.dragBeginPosition = jM786translateInnerToDecorationCoordinatesMKHz9U$foundation;
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(Offset.m2828boximpl(jM786translateInnerToDecorationCoordinatesMKHz9U$foundation));
        textFieldSelectionManager.dragTotalDistance = Offset.Companion.m2843getZeroF1C5BW0();
        textFieldSelectionManager.previousRawDragOffset = -1;
        LegacyTextFieldState state$foundation2 = textFieldSelectionManager.getState$foundation();
        if (state$foundation2 != null) {
            state$foundation2.setInTouchMode(true);
        }
        textFieldSelectionManager.updateFloatingToolbar(false);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDrag-k-4lQ0M */
    public final void mo762onDragk4lQ0M(long j) {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(textFieldSelectionManager.dragTotalDistance, j);
        textFieldSelectionManager.dragTotalDistance = jM2835plusMKHz9U;
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(Offset.m2828boximpl(Offset.m2835plusMKHz9U(textFieldSelectionManager.dragBeginPosition, jM2835plusMKHz9U)));
        TextFieldValue value$foundation = textFieldSelectionManager.getValue$foundation();
        Offset offsetM1014getCurrentDragPosition_m7T9E = textFieldSelectionManager.m1014getCurrentDragPosition_m7T9E();
        offsetM1014getCurrentDragPosition_m7T9E.getClass();
        TextFieldSelectionManager.m1010access$updateSelectionjSglsI8(textFieldSelectionManager, value$foundation, offsetM1014getCurrentDragPosition_m7T9E.packedValue, false, this.$isStartHandle, SelectionAdjustment.Companion.getCharacterWithWordAccelerate(), true, HapticFeedbackType.m3350boximpl(HapticFeedbackType.Companion.m3361getTextHandleMove5zf0vsI()));
        textFieldSelectionManager.updateFloatingToolbar(false);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onStart-3MmeM6k */
    public final void mo763onStart3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.setDraggingHandle(null);
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(null);
        textFieldSelectionManager.updateFloatingToolbar(true);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.setDraggingHandle(null);
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(null);
        textFieldSelectionManager.updateFloatingToolbar(true);
    }
}
