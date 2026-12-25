package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.ui.text.TextRange;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0 implements TextFieldState.NotifyImeListener {
    public /* synthetic */ ComposeInputMethodManager f$0;

    @Override // androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener
    public final void onChange(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, boolean z) {
        ComposeInputMethodManager composeInputMethodManager = this.f$0;
        long jM813getSelectiond9O1mEE = textFieldCharSequence.m813getSelectiond9O1mEE();
        TextRange textRangeM812getCompositionMzsxiRA = textFieldCharSequence.m812getCompositionMzsxiRA();
        long jM813getSelectiond9O1mEE2 = textFieldCharSequence2.m813getSelectiond9O1mEE();
        TextRange textRangeM812getCompositionMzsxiRA2 = textFieldCharSequence2.m812getCompositionMzsxiRA();
        if (z) {
            ((ComposeInputMethodManagerImpl) composeInputMethodManager).restartInput();
        } else {
            if (TextRange.m4214equalsimpl0(jM813getSelectiond9O1mEE, jM813getSelectiond9O1mEE2) && Intrinsics.areEqual(textRangeM812getCompositionMzsxiRA, textRangeM812getCompositionMzsxiRA2)) {
                return;
            }
            ((ComposeInputMethodManagerImpl) composeInputMethodManager).updateSelection(TextRange.m4218getMinimpl(jM813getSelectiond9O1mEE2), TextRange.m4217getMaximpl(jM813getSelectiond9O1mEE2), textRangeM812getCompositionMzsxiRA2 != null ? TextRange.m4218getMinimpl(textRangeM812getCompositionMzsxiRA2.packedValue) : -1, textRangeM812getCompositionMzsxiRA2 != null ? TextRange.m4217getMaximpl(textRangeM812getCompositionMzsxiRA2.packedValue) : -1);
        }
    }
}
