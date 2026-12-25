package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.text.input.OffsetMapping;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldPointerModifier_commonKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LegacyTextFieldState f$0;
    public /* synthetic */ FocusRequester f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ TextFieldSelectionManager f$4;
    public /* synthetic */ OffsetMapping f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        FocusRequester focusRequester = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        TextFieldSelectionManager textFieldSelectionManager = this.f$4;
        OffsetMapping offsetMapping = this.f$5;
        Offset offset = (Offset) obj;
        CoreTextFieldKt.requestFocusAndShowKeyboardIfNeeded(legacyTextFieldState, focusRequester, !z);
        if (legacyTextFieldState.getHasFocus() && z2) {
            if (legacyTextFieldState.getHandleState() != HandleState.Selection) {
                TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                if (layoutResult != null) {
                    TextFieldDelegate.Companion.m771setCursorOffsetULxng0E$foundation(offset.packedValue, layoutResult, legacyTextFieldState.getProcessor(), offsetMapping, legacyTextFieldState.getOnValueChange());
                    if (legacyTextFieldState.getTextDelegate().getText().length() > 0) {
                        legacyTextFieldState.setHandleState(HandleState.Cursor);
                    }
                }
            } else {
                textFieldSelectionManager.m1013deselect_kEHs6E$foundation(offset);
            }
        }
        return Unit.INSTANCE;
    }
}
