package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSelectionManager$touchSelectionObserver$1 implements TextDragObserver {
    public boolean isLongPressSelectionOnly;
    public TextRange runningSelection;
    public SelectionAdjustment selectionAdjustmentMode;
    public /* synthetic */ TextFieldSelectionManager this$0;

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
        onEnd();
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDown-k-4lQ0M */
    public final void mo761onDownk4lQ0M() {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDrag-k-4lQ0M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo762onDragk4lQ0M(long r10) {
        /*
            r9 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r0 = r9.this$0
            boolean r1 = r0.getEnabled()
            if (r1 == 0) goto L103
            androidx.compose.ui.text.input.TextFieldValue r1 = r0.getValue$foundation()
            java.lang.String r1 = r1.getText()
            int r1 = r1.length()
            if (r1 != 0) goto L18
            goto L103
        L18:
            long r1 = r0.dragTotalDistance
            long r10 = androidx.compose.ui.geometry.Offset.m2835plusMKHz9U(r1, r10)
            r0.dragTotalDistance = r10
            androidx.compose.foundation.text.LegacyTextFieldState r10 = r0.getState$foundation()
            r11 = 0
            if (r10 == 0) goto L100
            androidx.compose.foundation.text.TextLayoutResultProxy r10 = r10.getLayoutResult()
            if (r10 == 0) goto L100
            long r1 = r0.dragBeginPosition
            long r3 = r0.dragTotalDistance
            long r1 = androidx.compose.ui.geometry.Offset.m2835plusMKHz9U(r1, r3)
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.m2828boximpl(r1)
            androidx.compose.foundation.text.selection.TextFieldSelectionManager.m1009access$setCurrentDragPosition_kEHs6E(r0, r1)
            androidx.compose.ui.text.TextRange r1 = androidx.compose.foundation.text.selection.TextFieldSelectionManager.access$getDragBeginSelection$p(r0)
            if (r1 != 0) goto La5
            androidx.compose.ui.geometry.Offset r1 = r0.m1014getCurrentDragPosition_m7T9E()
            r1.getClass()
            long r1 = r1.packedValue
            boolean r1 = r10.m784isPositionOnTextk4lQ0M(r1)
            if (r1 != 0) goto La5
            androidx.compose.ui.text.input.OffsetMapping r1 = r0.getOffsetMapping$foundation()
            long r2 = r0.dragBeginPosition
            r4 = 1
            int r2 = r10.m783getOffsetForPosition3MmeM6k(r2, r4)
            int r1 = r1.transformedToOriginal(r2)
            androidx.compose.ui.text.input.OffsetMapping r2 = r0.getOffsetMapping$foundation()
            androidx.compose.ui.geometry.Offset r3 = r0.m1014getCurrentDragPosition_m7T9E()
            r3.getClass()
            long r5 = r3.packedValue
            int r10 = r10.m783getOffsetForPosition3MmeM6k(r5, r4)
            int r10 = r2.transformedToOriginal(r10)
            if (r1 != r10) goto L7f
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r10 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r10 = r10.getNone()
        L7d:
            r6 = r10
            goto L86
        L7f:
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r10 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r10 = r10.getWord()
            goto L7d
        L86:
            androidx.compose.ui.text.input.TextFieldValue r1 = r0.getValue$foundation()
            androidx.compose.ui.geometry.Offset r10 = r0.m1014getCurrentDragPosition_m7T9E()
            r10.getClass()
            long r2 = r10.packedValue
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r10 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r10 = r10.m3361getTextHandleMove5zf0vsI()
            androidx.compose.ui.hapticfeedback.HapticFeedbackType r8 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.m3350boximpl(r10)
            r4 = 0
            r5 = 0
            r7 = 1
            long r1 = androidx.compose.foundation.text.selection.TextFieldSelectionManager.m1010access$updateSelectionjSglsI8(r0, r1, r2, r4, r5, r6, r7, r8)
            goto Lee
        La5:
            androidx.compose.ui.text.TextRange r1 = androidx.compose.foundation.text.selection.TextFieldSelectionManager.access$getDragBeginSelection$p(r0)
            if (r1 == 0) goto Lb2
            long r1 = r1.packedValue
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            goto Lb8
        Lb2:
            long r1 = r0.dragBeginPosition
            int r1 = r10.m783getOffsetForPosition3MmeM6k(r1, r11)
        Lb8:
            androidx.compose.ui.geometry.Offset r2 = r0.m1014getCurrentDragPosition_m7T9E()
            r2.getClass()
            long r2 = r2.packedValue
            int r10 = r10.m783getOffsetForPosition3MmeM6k(r2, r11)
            androidx.compose.ui.text.TextRange r2 = androidx.compose.foundation.text.selection.TextFieldSelectionManager.access$getDragBeginSelection$p(r0)
            if (r2 != 0) goto Lce
            if (r1 != r10) goto Lce
            goto L103
        Lce:
            androidx.compose.ui.text.input.TextFieldValue r1 = r0.getValue$foundation()
            androidx.compose.ui.geometry.Offset r10 = r0.m1014getCurrentDragPosition_m7T9E()
            r10.getClass()
            long r2 = r10.packedValue
            androidx.compose.foundation.text.selection.SelectionAdjustment r6 = r9.selectionAdjustmentMode
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r10 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r10 = r10.m3361getTextHandleMove5zf0vsI()
            androidx.compose.ui.hapticfeedback.HapticFeedbackType r8 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.m3350boximpl(r10)
            r4 = 0
            r5 = 0
            r7 = 1
            long r1 = androidx.compose.foundation.text.selection.TextFieldSelectionManager.m1010access$updateSelectionjSglsI8(r0, r1, r2, r4, r5, r6, r7, r8)
        Lee:
            androidx.compose.ui.text.TextRange r10 = androidx.compose.ui.text.TextRange.m4211boximpl(r1)
            r9.runningSelection = r10
            androidx.compose.ui.text.TextRange r10 = androidx.compose.foundation.text.selection.TextFieldSelectionManager.access$getDragBeginSelection$p(r0)
            boolean r10 = androidx.compose.ui.text.TextRange.m4213equalsimpl(r1, r10)
            if (r10 != 0) goto L100
            r9.isLongPressSelectionOnly = r11
        L100:
            r0.updateFloatingToolbar(r11)
        L103:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1.mo762onDragk4lQ0M(long):void");
    }

    public final void onEnd() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.setDraggingHandle(null);
        textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(null);
        this.selectionAdjustmentMode = SelectionAdjustment.Companion.getNone();
        textFieldSelectionManager.updateFloatingToolbar(true);
        TextRange textRange = this.runningSelection;
        boolean zM4215getCollapsedimpl = TextRange.m4215getCollapsedimpl(textRange != null ? textRange.packedValue : textFieldSelectionManager.getValue$foundation().m4363getSelectiond9O1mEE());
        textFieldSelectionManager.setHandleState(zM4215getCollapsedimpl ? HandleState.Cursor : HandleState.Selection);
        LegacyTextFieldState state$foundation = textFieldSelectionManager.getState$foundation();
        if (state$foundation != null) {
            state$foundation.setShowSelectionHandleStart(!zM4215getCollapsedimpl && TextFieldSelectionManager_androidKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true));
        }
        LegacyTextFieldState state$foundation2 = textFieldSelectionManager.getState$foundation();
        if (state$foundation2 != null) {
            state$foundation2.setShowSelectionHandleEnd(!zM4215getCollapsedimpl && TextFieldSelectionManager_androidKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false));
        }
        LegacyTextFieldState state$foundation3 = textFieldSelectionManager.getState$foundation();
        if (state$foundation3 != null) {
            state$foundation3.setShowCursorHandle(zM4215getCollapsedimpl && TextFieldSelectionManager_androidKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true));
        }
        if (this.isLongPressSelectionOnly) {
            TextFieldSelectionManager.m1008access$maybeSuggestSelectionOEnZFl4(textFieldSelectionManager, textFieldSelectionManager.dragBeginSelection);
        }
        textFieldSelectionManager.dragBeginSelection = null;
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onStart-3MmeM6k */
    public final void mo763onStart3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
        long j2;
        TextLayoutResultProxy layoutResult;
        TextLayoutResultProxy layoutResult2;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        if (textFieldSelectionManager.getEnabled() && textFieldSelectionManager.getDraggingHandle() == null) {
            textFieldSelectionManager.setDraggingHandle(Handle.SelectionEnd);
            textFieldSelectionManager.previousRawDragOffset = -1;
            this.isLongPressSelectionOnly = true;
            this.selectionAdjustmentMode = selectionAdjustment;
            textFieldSelectionManager.hideSelectionToolbar$foundation();
            LegacyTextFieldState state$foundation = textFieldSelectionManager.getState$foundation();
            if (state$foundation == null || (layoutResult2 = state$foundation.getLayoutResult()) == null || !layoutResult2.m784isPositionOnTextk4lQ0M(j)) {
                j2 = j;
                LegacyTextFieldState state$foundation2 = textFieldSelectionManager.getState$foundation();
                if (state$foundation2 != null && (layoutResult = state$foundation2.getLayoutResult()) != null) {
                    int iTransformedToOriginal = textFieldSelectionManager.getOffsetMapping$foundation().transformedToOriginal(layoutResult.m783getOffsetForPosition3MmeM6k(j2, true));
                    TextFieldValue textFieldValueM1011createTextFieldValueFDrldGo = TextFieldSelectionManager.m1011createTextFieldValueFDrldGo(textFieldSelectionManager.getValue$foundation().getAnnotatedString(), TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal));
                    textFieldSelectionManager.enterSelectionMode$foundation(false);
                    HapticFeedback hapticFeedBack = textFieldSelectionManager.getHapticFeedBack();
                    if (hapticFeedBack != null) {
                        ((PlatformHapticFeedback) hapticFeedBack).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3357getLongPress5zf0vsI());
                    }
                    textFieldSelectionManager.getOnValueChange$foundation().invoke(textFieldValueM1011createTextFieldValueFDrldGo);
                    textFieldSelectionManager.m1019setLatestSelectionOEnZFl4$foundation(TextRange.m4211boximpl(textFieldValueM1011createTextFieldValueFDrldGo.m4363getSelectiond9O1mEE()));
                }
                this.isLongPressSelectionOnly = false;
            } else {
                if (textFieldSelectionManager.getValue$foundation().getText().length() == 0) {
                    return;
                }
                textFieldSelectionManager.enterSelectionMode$foundation(false);
                long jM1010access$updateSelectionjSglsI8 = TextFieldSelectionManager.m1010access$updateSelectionjSglsI8(textFieldSelectionManager, TextFieldValue.m4358copy3r_uNRQ$default(textFieldSelectionManager.getValue$foundation(), null, TextRange.Companion.m4221getZerod9O1mEE(), 5), j, true, false, this.selectionAdjustmentMode, true, HapticFeedbackType.m3350boximpl(HapticFeedbackType.Companion.m3357getLongPress5zf0vsI()));
                j2 = j;
                textFieldSelectionManager.dragBeginSelection = TextRange.m4211boximpl(jM1010access$updateSelectionjSglsI8);
                this.runningSelection = TextRange.m4211boximpl(jM1010access$updateSelectionjSglsI8);
            }
            textFieldSelectionManager.setHandleState(HandleState.None);
            textFieldSelectionManager.dragBeginPosition = j2;
            textFieldSelectionManager.m1012setCurrentDragPosition_kEHs6E(Offset.m2828boximpl(j2));
            textFieldSelectionManager.dragTotalDistance = Offset.Companion.m2843getZeroF1C5BW0();
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        onEnd();
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
    }
}
