package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSelectionManager$mouseSelectionObserver$1 implements MouseSelectionObserver {
    public TextRange initialSelection;
    public boolean isDoubleOrTripleClickSelectionOnly;
    public /* synthetic */ TextFieldSelectionManager this$0;

    public final TextRange getInitialSelection() {
        return this.initialSelection;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onDrag-3MmeM6k */
    public final boolean mo914onDrag3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
        LegacyTextFieldState state$foundation;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().getText().length() == 0 || (state$foundation = textFieldSelectionManager.getState$foundation()) == null || state$foundation.getLayoutResult() == null) {
            return false;
        }
        updateMouseSelection(textFieldSelectionManager.getValue$foundation(), j, false, selectionAdjustment);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    public final void onDragDone() {
        if (this.isDoubleOrTripleClickSelectionOnly) {
            TextFieldSelectionManager.m1008access$maybeSuggestSelectionOEnZFl4(this.this$0, this.initialSelection);
        }
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onExtend-k-4lQ0M */
    public final boolean mo915onExtendk4lQ0M(long j) {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        LegacyTextFieldState state$foundation = textFieldSelectionManager.getState$foundation();
        if (state$foundation == null || state$foundation.getLayoutResult() == null || !textFieldSelectionManager.getEnabled()) {
            return false;
        }
        textFieldSelectionManager.previousRawDragOffset = -1;
        FocusRequester focusRequester = textFieldSelectionManager.getFocusRequester();
        if (focusRequester != null) {
            FocusRequester.m2779requestFocus3ESFkO8$default(focusRequester);
        }
        updateMouseSelection(textFieldSelectionManager.getValue$foundation(), j, false, SelectionAdjustment.Companion.getNone());
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onExtendDrag-k-4lQ0M */
    public final boolean mo916onExtendDragk4lQ0M(long j) {
        LegacyTextFieldState state$foundation;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().getText().length() == 0 || (state$foundation = textFieldSelectionManager.getState$foundation()) == null || state$foundation.getLayoutResult() == null) {
            return false;
        }
        updateMouseSelection(textFieldSelectionManager.getValue$foundation(), j, false, SelectionAdjustment.Companion.getNone());
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onStart-9KIMszo */
    public final boolean mo917onStart9KIMszo(long j, SelectionAdjustment selectionAdjustment, int i) {
        LegacyTextFieldState state$foundation;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().getText().length() == 0 || (state$foundation = textFieldSelectionManager.getState$foundation()) == null || state$foundation.getLayoutResult() == null) {
            return false;
        }
        FocusRequester focusRequester = textFieldSelectionManager.getFocusRequester();
        if (focusRequester != null) {
            FocusRequester.m2779requestFocus3ESFkO8$default(focusRequester);
        }
        textFieldSelectionManager.dragBeginPosition = j;
        textFieldSelectionManager.previousRawDragOffset = -1;
        textFieldSelectionManager.enterSelectionMode$foundation(true);
        long jUpdateMouseSelection = updateMouseSelection(textFieldSelectionManager.getValue$foundation(), textFieldSelectionManager.dragBeginPosition, true, selectionAdjustment);
        if (i >= 2) {
            this.isDoubleOrTripleClickSelectionOnly = true;
            this.initialSelection = TextRange.m4211boximpl(jUpdateMouseSelection);
        }
        return true;
    }

    public final void setDoubleOrTripleClickSelectionOnly(boolean z) {
        this.isDoubleOrTripleClickSelectionOnly = z;
    }

    public final void setInitialSelection(TextRange textRange) {
        this.initialSelection = textRange;
    }

    public final long updateMouseSelection(TextFieldValue textFieldValue, long j, boolean z, SelectionAdjustment selectionAdjustment) {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        long jM1010access$updateSelectionjSglsI8 = TextFieldSelectionManager.m1010access$updateSelectionjSglsI8(textFieldSelectionManager, textFieldValue, j, z, false, selectionAdjustment, false, null);
        if (!TextRange.m4213equalsimpl(jM1010access$updateSelectionjSglsI8, this.initialSelection)) {
            this.isDoubleOrTripleClickSelectionOnly = false;
        }
        textFieldSelectionManager.setHandleState(TextRange.m4215getCollapsedimpl(jM1010access$updateSelectionjSglsI8) ? HandleState.Cursor : HandleState.Selection);
        return jM1010access$updateSelectionjSglsI8;
    }
}
