package androidx.compose.foundation.text;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.InputTransformationKt;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.CodepointTransformation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicSecureTextFieldKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ InputTransformation f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ MutableInteractionSource f$11;
    public /* synthetic */ Brush f$12;
    public /* synthetic */ CodepointTransformation f$13;
    public /* synthetic */ TextFieldDecorator f$14;
    public /* synthetic */ ScrollState f$15;
    public /* synthetic */ SecureTextFieldController f$2;
    public /* synthetic */ TextFieldState f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ TextStyle f$7;
    public /* synthetic */ KeyboardOptions f$8;
    public /* synthetic */ KeyboardActionHandler f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer;
        boolean z = this.f$0;
        InputTransformation inputTransformation = this.f$1;
        SecureTextFieldController secureTextFieldController = this.f$2;
        TextFieldState textFieldState = this.f$3;
        Modifier modifier = this.f$4;
        boolean z2 = this.f$5;
        boolean z3 = this.f$6;
        TextStyle textStyle = this.f$7;
        KeyboardOptions keyboardOptions = this.f$8;
        KeyboardActionHandler keyboardActionHandler = this.f$9;
        Function2 function2 = this.f$10;
        MutableInteractionSource mutableInteractionSource = this.f$11;
        Brush brush = this.f$12;
        CodepointTransformation codepointTransformation = this.f$13;
        TextFieldDecorator textFieldDecorator = this.f$14;
        ScrollState scrollState = this.f$15;
        Composer composer2 = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                composer = composer2;
                ComposerKt.traceEventStart(135148049, iIntValue, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:192)");
            } else {
                composer = composer2;
            }
            if (z) {
                InputTransformation passwordInputTransformation = secureTextFieldController.getPasswordInputTransformation();
                if (inputTransformation == null) {
                    inputTransformation = passwordInputTransformation;
                } else if (passwordInputTransformation != null) {
                    passwordInputTransformation = InputTransformationKt.then(inputTransformation, passwordInputTransformation);
                    inputTransformation = passwordInputTransformation;
                }
            }
            BasicTextFieldKt.BasicTextField(textFieldState, modifier, z2, z3, inputTransformation, textStyle, keyboardOptions, keyboardActionHandler, TextFieldLineLimits.SingleLine.INSTANCE, function2, mutableInteractionSource, brush, codepointTransformation, null, textFieldDecorator, scrollState, true, composer, 100663296, 1572864, 8192);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
