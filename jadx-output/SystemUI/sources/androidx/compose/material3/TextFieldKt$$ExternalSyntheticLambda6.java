package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.text.TextStyle;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ boolean f$1;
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
    public /* synthetic */ TextFieldColors f$2;
    public /* synthetic */ KeyboardOptions f$20;
    public /* synthetic */ KeyboardActionHandler f$21;
    public /* synthetic */ Function2 f$22;
    public /* synthetic */ ScrollState f$23;
    public /* synthetic */ Shape f$24;
    public /* synthetic */ TextFieldState f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ TextFieldLineLimits f$5;
    public /* synthetic */ MutableInteractionSource f$7;
    public /* synthetic */ TextFieldLabelPosition f$8;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        boolean z = this.f$1;
        TextFieldColors textFieldColors = this.f$2;
        TextFieldState textFieldState = this.f$3;
        boolean z2 = this.f$4;
        TextFieldLineLimits textFieldLineLimits = this.f$5;
        MutableInteractionSource mutableInteractionSource = this.f$7;
        TextFieldLabelPosition textFieldLabelPosition = this.f$8;
        Function3 function3 = this.f$9;
        Function2 function2 = this.f$10;
        Function2 function22 = this.f$11;
        Function2 function23 = this.f$12;
        Function2 function24 = this.f$13;
        Function2 function25 = this.f$14;
        Function2 function26 = this.f$15;
        PaddingValues paddingValues = this.f$16;
        boolean z3 = this.f$17;
        InputTransformation inputTransformation = this.f$18;
        TextStyle textStyle = this.f$19;
        KeyboardOptions keyboardOptions = this.f$20;
        KeyboardActionHandler keyboardActionHandler = this.f$21;
        Function2 function27 = this.f$22;
        ScrollState scrollState = this.f$23;
        Shape shape = this.f$24;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(484558238, iIntValue, -1, "androidx.compose.material3.TextField.<anonymous> (TextField.kt:300)");
            }
            Modifier modifierDefaultErrorSemantics = TextFieldImplKt.defaultErrorSemantics(modifier, z, Strings_androidKt.m1938getString2EP1pXo(R.string.default_error_message, composer, 0));
            TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
            Modifier modifierM489defaultMinSizeVpY3zN4 = SizeKt.m489defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics, textFieldDefaults.m1724getMinWidthD9Ej5fM(), textFieldDefaults.m1723getMinHeightD9Ej5fM());
            SolidColor solidColor = new SolidColor(textFieldColors.m1667cursorColorvNxB06k(z));
            TextFieldKt$$ExternalSyntheticLambda9 textFieldKt$$ExternalSyntheticLambda9 = new TextFieldKt$$ExternalSyntheticLambda9();
            textFieldKt$$ExternalSyntheticLambda9.f$0 = z2;
            textFieldKt$$ExternalSyntheticLambda9.f$1 = z;
            textFieldKt$$ExternalSyntheticLambda9.f$2 = mutableInteractionSource;
            textFieldKt$$ExternalSyntheticLambda9.f$3 = textFieldColors;
            textFieldKt$$ExternalSyntheticLambda9.f$4 = shape;
            VarHandle.storeStoreFence();
            BasicTextFieldKt.BasicTextField(textFieldState, modifierM489defaultMinSizeVpY3zN4, z2, z3, inputTransformation, textStyle, keyboardOptions, keyboardActionHandler, textFieldLineLimits, function27, mutableInteractionSource, solidColor, null, textFieldDefaults.decorator(textFieldState, z2, textFieldLineLimits, null, mutableInteractionSource, textFieldLabelPosition, function3, function2, function22, function23, function24, function25, function26, z, textFieldColors, paddingValues, ComposableLambdaKt.rememberComposableLambda(-2009308227, true, textFieldKt$$ExternalSyntheticLambda9, composer, 54), composer, 0, 14155776, 0), scrollState, composer, 0, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
