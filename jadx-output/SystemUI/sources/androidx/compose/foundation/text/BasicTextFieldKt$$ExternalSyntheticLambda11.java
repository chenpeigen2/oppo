package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.unit.Density;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda11 implements Function0 {
    public /* synthetic */ TransformedTextFieldState f$0;
    public /* synthetic */ InputTransformation f$1;
    public /* synthetic */ TextFieldSelectionState f$2;
    public /* synthetic */ HapticFeedback f$3;
    public /* synthetic */ Clipboard f$4;
    public /* synthetic */ BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1 f$5;
    public /* synthetic */ Density f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TransformedTextFieldState transformedTextFieldState = this.f$0;
        InputTransformation inputTransformation = this.f$1;
        TextFieldSelectionState textFieldSelectionState = this.f$2;
        HapticFeedback hapticFeedback = this.f$3;
        Clipboard clipboard = this.f$4;
        BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1 basicTextFieldKt$BasicTextField$textToolbarHandler$1$1 = this.f$5;
        Density density = this.f$6;
        boolean z = this.f$7;
        boolean z2 = this.f$8;
        boolean z3 = this.f$9;
        transformedTextFieldState.update(inputTransformation);
        textFieldSelectionState.update(hapticFeedback, clipboard, basicTextFieldKt$BasicTextField$textToolbarHandler$1$1, density, z, z2, z3);
        return Unit.INSTANCE;
    }
}
