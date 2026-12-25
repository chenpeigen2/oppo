package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ LegacyTextFieldState f$0;
    public /* synthetic */ TextInputService f$1;
    public /* synthetic */ TextFieldValue f$2;
    public /* synthetic */ ImeOptions f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        TextInputService textInputService = this.f$1;
        TextFieldValue textFieldValue = this.f$2;
        ImeOptions imeOptions = this.f$3;
        if (legacyTextFieldState.getHasFocus()) {
            legacyTextFieldState.setInputSession(TextFieldDelegate.Companion.restartInput$foundation(textInputService, textFieldValue, legacyTextFieldState.getProcessor(), imeOptions, legacyTextFieldState.getOnValueChange(), legacyTextFieldState.getOnImeActionPerformed()));
        }
        return new CoreTextFieldKt$CoreTextField$lambda$18$0$$inlined$onDispose$1();
    }
}
