package androidx.compose.ui.text.input;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextInputSession {
    private final PlatformTextInputService platformTextInputService;
    private final TextInputService textInputService;

    public TextInputSession(TextInputService textInputService, PlatformTextInputService platformTextInputService) {
        this.textInputService = textInputService;
        this.platformTextInputService = platformTextInputService;
    }

    public final void dispose() {
        this.textInputService.stopInput(this);
    }

    public final boolean notifyFocusedRect(Rect rect) {
        boolean zAreEqual = Intrinsics.areEqual(this.textInputService.getCurrentInputSession$ui_text(), this);
        if (zAreEqual) {
            this.platformTextInputService.notifyFocusedRect(rect);
        }
        return zAreEqual;
    }

    public final boolean updateState(TextFieldValue textFieldValue, TextFieldValue textFieldValue2) {
        boolean zAreEqual = Intrinsics.areEqual(this.textInputService.getCurrentInputSession$ui_text(), this);
        if (zAreEqual) {
            this.platformTextInputService.updateState(textFieldValue, textFieldValue2);
        }
        return zAreEqual;
    }

    public final boolean updateTextLayoutResult(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, Function1 function1, Rect rect, Rect rect2) {
        boolean zAreEqual = Intrinsics.areEqual(this.textInputService.getCurrentInputSession$ui_text(), this);
        if (zAreEqual) {
            this.platformTextInputService.updateTextLayoutResult(textFieldValue, offsetMapping, textLayoutResult, function1, rect, rect2);
        }
        return zAreEqual;
    }
}
