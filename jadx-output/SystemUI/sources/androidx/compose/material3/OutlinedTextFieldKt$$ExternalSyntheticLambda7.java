package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.material3.TextFieldLabelPosition;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ Function2 f$13;
    public /* synthetic */ Function2 f$14;
    public /* synthetic */ Function2 f$15;
    public /* synthetic */ PaddingValues f$16;
    public /* synthetic */ boolean f$17;
    public /* synthetic */ InputTransformation f$18;
    public /* synthetic */ TextStyle f$19;
    public /* synthetic */ TextFieldLabelPosition f$2;
    public /* synthetic */ KeyboardOptions f$20;
    public /* synthetic */ KeyboardActionHandler f$21;
    public /* synthetic */ Function2 f$22;
    public /* synthetic */ ScrollState f$23;
    public /* synthetic */ Shape f$24;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ TextFieldColors f$4;
    public /* synthetic */ TextFieldState f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ TextFieldLineLimits f$7;
    public /* synthetic */ MutableInteractionSource f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2;
        Modifier modifierM468paddingqDBjuR0$default;
        Modifier modifier = this.f$0;
        Function3 function3 = this.f$1;
        TextFieldLabelPosition textFieldLabelPosition = this.f$2;
        boolean z = this.f$3;
        TextFieldColors textFieldColors = this.f$4;
        TextFieldState textFieldState = this.f$5;
        boolean z2 = this.f$6;
        TextFieldLineLimits textFieldLineLimits = this.f$7;
        MutableInteractionSource mutableInteractionSource = this.f$9;
        Function2 function22 = this.f$10;
        Function2 function23 = this.f$11;
        Function2 function24 = this.f$12;
        Function2 function25 = this.f$13;
        Function2 function26 = this.f$14;
        Function2 function27 = this.f$15;
        PaddingValues paddingValues = this.f$16;
        boolean z3 = this.f$17;
        InputTransformation inputTransformation = this.f$18;
        TextStyle textStyle = this.f$19;
        KeyboardOptions keyboardOptions = this.f$20;
        KeyboardActionHandler keyboardActionHandler = this.f$21;
        Function2 function28 = this.f$22;
        ScrollState scrollState = this.f$23;
        Shape shape = this.f$24;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                function2 = function23;
                ComposerKt.traceEventStart(-416142558, iIntValue, -1, "androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:240)");
            } else {
                function2 = function23;
            }
            if (function3 == null || (textFieldLabelPosition instanceof TextFieldLabelPosition.Above)) {
                composer.startReplaceGroup(-2026714080);
                composer.endReplaceGroup();
                modifierM468paddingqDBjuR0$default = Modifier.Companion;
            } else {
                composer.startReplaceGroup(-2027097767);
                Modifier.Companion companion = Modifier.Companion;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new OutlinedTextFieldKt$$ExternalSyntheticLambda9(2);
                    composer.updateRememberedValue(objRememberedValue);
                }
                modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SemanticsModifierKt.semantics(companion, true, (Function1) objRememberedValue), 0.0f, TextFieldImplKt.minimizedLabelHalfHeight(composer, 0), 0.0f, 0.0f, 13, null);
                composer.endReplaceGroup();
            }
            Modifier modifierDefaultErrorSemantics = TextFieldImplKt.defaultErrorSemantics(modifier.then(modifierM468paddingqDBjuR0$default), z, Strings_androidKt.m1938getString2EP1pXo(R.string.default_error_message, composer, 0));
            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
            Modifier modifierM489defaultMinSizeVpY3zN4 = SizeKt.m489defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics, outlinedTextFieldDefaults.m1517getMinWidthD9Ej5fM(), outlinedTextFieldDefaults.m1516getMinHeightD9Ej5fM());
            SolidColor solidColor = new SolidColor(textFieldColors.m1667cursorColorvNxB06k(z));
            OutlinedTextFieldKt$$ExternalSyntheticLambda14 outlinedTextFieldKt$$ExternalSyntheticLambda14 = new OutlinedTextFieldKt$$ExternalSyntheticLambda14(0);
            outlinedTextFieldKt$$ExternalSyntheticLambda14.f$0 = z2;
            outlinedTextFieldKt$$ExternalSyntheticLambda14.f$1 = z;
            outlinedTextFieldKt$$ExternalSyntheticLambda14.f$2 = mutableInteractionSource;
            outlinedTextFieldKt$$ExternalSyntheticLambda14.f$3 = textFieldColors;
            outlinedTextFieldKt$$ExternalSyntheticLambda14.f$4 = shape;
            VarHandle.storeStoreFence();
            BasicTextFieldKt.BasicTextField(textFieldState, modifierM489defaultMinSizeVpY3zN4, z2, z3, inputTransformation, textStyle, keyboardOptions, keyboardActionHandler, textFieldLineLimits, function28, mutableInteractionSource, solidColor, null, outlinedTextFieldDefaults.decorator(textFieldState, z2, textFieldLineLimits, null, mutableInteractionSource, textFieldLabelPosition, function3, function22, function2, function24, function25, function26, function27, z, textFieldColors, paddingValues, ComposableLambdaKt.rememberComposableLambda(-98391231, true, outlinedTextFieldKt$$ExternalSyntheticLambda14, composer, 54), composer, 0, 14155776, 0), scrollState, composer, 0, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
