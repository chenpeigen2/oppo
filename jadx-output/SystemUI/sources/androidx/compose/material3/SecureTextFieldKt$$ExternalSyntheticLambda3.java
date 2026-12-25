package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicSecureTextFieldKt;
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
public final /* synthetic */ class SecureTextFieldKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ Function2 f$13;
    public /* synthetic */ PaddingValues f$14;
    public /* synthetic */ InputTransformation f$15;
    public /* synthetic */ TextStyle f$16;
    public /* synthetic */ KeyboardOptions f$17;
    public /* synthetic */ KeyboardActionHandler f$18;
    public /* synthetic */ Function2 f$19;
    public /* synthetic */ TextFieldLabelPosition f$2;
    public /* synthetic */ int f$20;
    public /* synthetic */ char f$21;
    public /* synthetic */ Shape f$22;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ TextFieldColors f$4;
    public /* synthetic */ TextFieldState f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ MutableInteractionSource f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    public /* synthetic */ SecureTextFieldKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2;
        Modifier modifierM468paddingqDBjuR0$default;
        Function2 function22;
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                Function3 function3 = this.f$1;
                TextFieldLabelPosition textFieldLabelPosition = this.f$2;
                boolean z = this.f$3;
                TextFieldColors textFieldColors = this.f$4;
                TextFieldState textFieldState = this.f$5;
                boolean z2 = this.f$6;
                MutableInteractionSource mutableInteractionSource = this.f$7;
                Function2 function23 = this.f$8;
                Function2 function24 = this.f$9;
                Function2 function25 = this.f$10;
                Function2 function26 = this.f$11;
                Function2 function27 = this.f$12;
                Function2 function28 = this.f$13;
                PaddingValues paddingValues = this.f$14;
                InputTransformation inputTransformation = this.f$15;
                TextStyle textStyle = this.f$16;
                KeyboardOptions keyboardOptions = this.f$17;
                KeyboardActionHandler keyboardActionHandler = this.f$18;
                Function2 function29 = this.f$19;
                int i = this.f$20;
                char c = this.f$21;
                Shape shape = this.f$22;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        function2 = function25;
                        ComposerKt.traceEventStart(1147500080, iIntValue, -1, "androidx.compose.material3.OutlinedSecureTextField.<anonymous> (SecureTextField.kt:327)");
                    } else {
                        function2 = function25;
                    }
                    if (function3 == null || (textFieldLabelPosition instanceof TextFieldLabelPosition.Above)) {
                        composer.startReplaceGroup(1530795410);
                        composer.endReplaceGroup();
                        modifierM468paddingqDBjuR0$default = Modifier.Companion;
                    } else {
                        composer.startReplaceGroup(1530411723);
                        Modifier.Companion companion = Modifier.Companion;
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new SecureTextFieldKt$$ExternalSyntheticLambda0();
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SemanticsModifierKt.semantics(companion, true, (Function1) objRememberedValue), 0.0f, TextFieldImplKt.minimizedLabelHalfHeight(composer, 0), 0.0f, 0.0f, 13, null);
                        composer.endReplaceGroup();
                    }
                    Modifier modifierDefaultErrorSemantics = TextFieldImplKt.defaultErrorSemantics(modifier.then(modifierM468paddingqDBjuR0$default), z, Strings_androidKt.m1938getString2EP1pXo(R.string.default_error_message, composer, 0));
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                    Modifier modifierM489defaultMinSizeVpY3zN4 = SizeKt.m489defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics, outlinedTextFieldDefaults.m1517getMinWidthD9Ej5fM(), outlinedTextFieldDefaults.m1516getMinHeightD9Ej5fM());
                    SolidColor solidColor = new SolidColor(textFieldColors.m1667cursorColorvNxB06k(z));
                    TextFieldLineLimits.SingleLine singleLine = TextFieldLineLimits.SingleLine.INSTANCE;
                    SecureTextFieldKt$$ExternalSyntheticLambda1 secureTextFieldKt$$ExternalSyntheticLambda1 = new SecureTextFieldKt$$ExternalSyntheticLambda1(0);
                    secureTextFieldKt$$ExternalSyntheticLambda1.f$0 = z2;
                    secureTextFieldKt$$ExternalSyntheticLambda1.f$1 = z;
                    secureTextFieldKt$$ExternalSyntheticLambda1.f$2 = mutableInteractionSource;
                    secureTextFieldKt$$ExternalSyntheticLambda1.f$3 = textFieldColors;
                    secureTextFieldKt$$ExternalSyntheticLambda1.f$4 = shape;
                    VarHandle.storeStoreFence();
                    BasicSecureTextFieldKt.m676BasicSecureTextFieldltb6GB4(textFieldState, modifierM489defaultMinSizeVpY3zN4, z2, false, inputTransformation, textStyle, keyboardOptions, keyboardActionHandler, function29, mutableInteractionSource, solidColor, outlinedTextFieldDefaults.decorator(textFieldState, z2, singleLine, null, mutableInteractionSource, textFieldLabelPosition, function3, function23, function24, function2, function26, function27, function28, z, textFieldColors, paddingValues, ComposableLambdaKt.rememberComposableLambda(-1406782897, true, secureTextFieldKt$$ExternalSyntheticLambda1, composer, 54), composer, 3456, 14155776, 0), i, c, null, composer, 0, 0, 16392);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Modifier modifier2 = this.f$0;
                boolean z3 = this.f$3;
                TextFieldColors textFieldColors2 = this.f$4;
                TextFieldState textFieldState2 = this.f$5;
                boolean z4 = this.f$6;
                MutableInteractionSource mutableInteractionSource2 = this.f$7;
                TextFieldLabelPosition textFieldLabelPosition2 = this.f$2;
                Function3 function32 = this.f$1;
                Function2 function210 = this.f$8;
                Function2 function211 = this.f$9;
                Function2 function212 = this.f$10;
                Function2 function213 = this.f$11;
                Function2 function214 = this.f$12;
                Function2 function215 = this.f$13;
                PaddingValues paddingValues2 = this.f$14;
                InputTransformation inputTransformation2 = this.f$15;
                TextStyle textStyle2 = this.f$16;
                KeyboardOptions keyboardOptions2 = this.f$17;
                KeyboardActionHandler keyboardActionHandler2 = this.f$18;
                Function2 function216 = this.f$19;
                int i2 = this.f$20;
                char c2 = this.f$21;
                Shape shape2 = this.f$22;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        function22 = function212;
                        ComposerKt.traceEventStart(-2072926674, iIntValue2, -1, "androidx.compose.material3.SecureTextField.<anonymous> (SecureTextField.kt:167)");
                    } else {
                        function22 = function212;
                    }
                    Modifier modifierDefaultErrorSemantics2 = TextFieldImplKt.defaultErrorSemantics(modifier2, z3, Strings_androidKt.m1938getString2EP1pXo(R.string.default_error_message, composer2, 0));
                    TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
                    Modifier modifierM489defaultMinSizeVpY3zN42 = SizeKt.m489defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics2, textFieldDefaults.m1724getMinWidthD9Ej5fM(), textFieldDefaults.m1723getMinHeightD9Ej5fM());
                    SolidColor solidColor2 = new SolidColor(textFieldColors2.m1667cursorColorvNxB06k(z3));
                    TextFieldLineLimits.SingleLine singleLine2 = TextFieldLineLimits.SingleLine.INSTANCE;
                    SecureTextFieldKt$$ExternalSyntheticLambda1 secureTextFieldKt$$ExternalSyntheticLambda12 = new SecureTextFieldKt$$ExternalSyntheticLambda1(1);
                    secureTextFieldKt$$ExternalSyntheticLambda12.f$0 = z4;
                    secureTextFieldKt$$ExternalSyntheticLambda12.f$1 = z3;
                    secureTextFieldKt$$ExternalSyntheticLambda12.f$2 = mutableInteractionSource2;
                    secureTextFieldKt$$ExternalSyntheticLambda12.f$3 = textFieldColors2;
                    secureTextFieldKt$$ExternalSyntheticLambda12.f$4 = shape2;
                    VarHandle.storeStoreFence();
                    BasicSecureTextFieldKt.m676BasicSecureTextFieldltb6GB4(textFieldState2, modifierM489defaultMinSizeVpY3zN42, z4, false, inputTransformation2, textStyle2, keyboardOptions2, keyboardActionHandler2, function216, mutableInteractionSource2, solidColor2, textFieldDefaults.decorator(textFieldState2, z4, singleLine2, null, mutableInteractionSource2, textFieldLabelPosition2, function32, function210, function211, function22, function213, function214, function215, z3, textFieldColors2, paddingValues2, ComposableLambdaKt.rememberComposableLambda(-43781811, true, secureTextFieldKt$$ExternalSyntheticLambda12, composer2, 54), composer2, 3456, 14155776, 0), i2, c2, null, composer2, 0, 0, 16392);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
