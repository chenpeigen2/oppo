package androidx.compose.ui.platform;

import androidx.compose.ui.text.input.TextInputService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DelegatingSoftwareKeyboardController implements SoftwareKeyboardController {
    private final TextInputService textInputService;

    public DelegatingSoftwareKeyboardController(TextInputService textInputService) {
        this.textInputService = textInputService;
    }

    public final TextInputService getTextInputService() {
        return this.textInputService;
    }

    public final void hide() {
        this.textInputService.hideSoftwareKeyboard();
    }

    public final void show() {
        this.textInputService.showSoftwareKeyboard();
    }
}
