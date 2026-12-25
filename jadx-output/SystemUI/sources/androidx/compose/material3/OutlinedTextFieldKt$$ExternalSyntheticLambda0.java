package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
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
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ KeyboardActions f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ VisualTransformation f$14;
    public /* synthetic */ MutableInteractionSource f$15;
    public /* synthetic */ Function2 f$16;
    public /* synthetic */ Function2 f$17;
    public /* synthetic */ Function2 f$18;
    public /* synthetic */ Function2 f$19;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function2 f$20;
    public /* synthetic */ Function2 f$21;
    public /* synthetic */ Shape f$22;
    public /* synthetic */ TextFieldColors f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ TextStyle f$8;
    public /* synthetic */ KeyboardOptions f$9;

    public /* synthetic */ OutlinedTextFieldKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2;
        Modifier modifierM468paddingqDBjuR0$default;
        boolean z;
        Function2 function22;
        Modifier modifierM468paddingqDBjuR0$default2;
        int i;
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                Function2 function23 = this.f$1;
                boolean z2 = this.f$2;
                TextFieldColors textFieldColors = this.f$3;
                TextFieldValue textFieldValue = (TextFieldValue) this.f$4;
                Function1 function1 = this.f$5;
                boolean z3 = this.f$6;
                boolean z4 = this.f$7;
                TextStyle textStyle = this.f$8;
                KeyboardOptions keyboardOptions = this.f$9;
                KeyboardActions keyboardActions = this.f$10;
                boolean z5 = this.f$11;
                int i2 = this.f$12;
                int i3 = this.f$13;
                VisualTransformation visualTransformation = this.f$14;
                MutableInteractionSource mutableInteractionSource = this.f$15;
                Function2 function24 = this.f$16;
                Function2 function25 = this.f$17;
                Function2 function26 = this.f$18;
                Function2 function27 = this.f$19;
                Function2 function28 = this.f$20;
                Function2 function29 = this.f$21;
                Shape shape = this.f$22;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        function2 = function26;
                        ComposerKt.traceEventStart(-2094276683, iIntValue, -1, "androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:572)");
                    } else {
                        function2 = function26;
                    }
                    if (function23 != null) {
                        composer.startReplaceGroup(-1901539802);
                        Modifier.Companion companion = Modifier.Companion;
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            z = true;
                            objRememberedValue = new OutlinedTextFieldKt$$ExternalSyntheticLambda9(1);
                            composer.updateRememberedValue(objRememberedValue);
                        } else {
                            z = true;
                        }
                        modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SemanticsModifierKt.semantics(companion, z, (Function1) objRememberedValue), 0.0f, TextFieldImplKt.minimizedLabelHalfHeight(composer, 0), 0.0f, 0.0f, 13, null);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-1901156115);
                        composer.endReplaceGroup();
                        modifierM468paddingqDBjuR0$default = Modifier.Companion;
                    }
                    Modifier modifierDefaultErrorSemantics = TextFieldImplKt.defaultErrorSemantics(modifier.then(modifierM468paddingqDBjuR0$default), z2, Strings_androidKt.m1938getString2EP1pXo(R.string.default_error_message, composer, 0));
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                    Modifier modifierM489defaultMinSizeVpY3zN4 = SizeKt.m489defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics, outlinedTextFieldDefaults.m1517getMinWidthD9Ej5fM(), outlinedTextFieldDefaults.m1516getMinHeightD9Ej5fM());
                    SolidColor solidColor = new SolidColor(textFieldColors.m1667cursorColorvNxB06k(z2));
                    OutlinedTextFieldKt$$ExternalSyntheticLambda10 outlinedTextFieldKt$$ExternalSyntheticLambda10 = new OutlinedTextFieldKt$$ExternalSyntheticLambda10(1);
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$0 = textFieldValue;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$1 = z3;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$2 = z5;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$3 = visualTransformation;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$4 = mutableInteractionSource;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$5 = z2;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$6 = function23;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$7 = function24;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$8 = function25;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$9 = function2;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$10 = function27;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$11 = function28;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$12 = function29;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$13 = textFieldColors;
                    outlinedTextFieldKt$$ExternalSyntheticLambda10.f$14 = shape;
                    VarHandle.storeStoreFence();
                    BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifierM489defaultMinSizeVpY3zN4, z3, z4, textStyle, keyboardOptions, keyboardActions, z5, i2, i3, visualTransformation, (Function1) null, mutableInteractionSource, solidColor, ComposableLambdaKt.rememberComposableLambda(674541106, true, outlinedTextFieldKt$$ExternalSyntheticLambda10, composer, 54), composer, 0, 196608, 4096);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Modifier modifier2 = this.f$0;
                Function2 function210 = this.f$1;
                boolean z6 = this.f$2;
                TextFieldColors textFieldColors2 = this.f$3;
                String str = (String) this.f$4;
                Function1 function12 = this.f$5;
                boolean z7 = this.f$6;
                boolean z8 = this.f$7;
                TextStyle textStyle2 = this.f$8;
                KeyboardOptions keyboardOptions2 = this.f$9;
                KeyboardActions keyboardActions2 = this.f$10;
                boolean z9 = this.f$11;
                int i4 = this.f$12;
                int i5 = this.f$13;
                VisualTransformation visualTransformation2 = this.f$14;
                MutableInteractionSource mutableInteractionSource2 = this.f$15;
                Function2 function211 = this.f$16;
                Function2 function212 = this.f$17;
                Function2 function213 = this.f$18;
                Function2 function214 = this.f$19;
                Function2 function215 = this.f$20;
                Function2 function216 = this.f$21;
                Shape shape2 = this.f$22;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        function22 = function213;
                        ComposerKt.traceEventStart(1874034984, iIntValue2, -1, "androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:405)");
                    } else {
                        function22 = function213;
                    }
                    if (function210 != null) {
                        composer2.startReplaceGroup(-903490605);
                        Modifier.Companion companion2 = Modifier.Companion;
                        Object objRememberedValue2 = composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            i = 0;
                            objRememberedValue2 = new OutlinedTextFieldKt$$ExternalSyntheticLambda9(0);
                            composer2.updateRememberedValue(objRememberedValue2);
                        } else {
                            i = 0;
                        }
                        modifierM468paddingqDBjuR0$default2 = PaddingKt.m468paddingqDBjuR0$default(SemanticsModifierKt.semantics(companion2, true, (Function1) objRememberedValue2), 0.0f, TextFieldImplKt.minimizedLabelHalfHeight(composer2, i), 0.0f, 0.0f, 13, null);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-903106918);
                        composer2.endReplaceGroup();
                        modifierM468paddingqDBjuR0$default2 = Modifier.Companion;
                    }
                    Modifier modifierDefaultErrorSemantics2 = TextFieldImplKt.defaultErrorSemantics(modifier2.then(modifierM468paddingqDBjuR0$default2), z6, Strings_androidKt.m1938getString2EP1pXo(R.string.default_error_message, composer2, 0));
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults2 = OutlinedTextFieldDefaults.INSTANCE;
                    Modifier modifierM489defaultMinSizeVpY3zN42 = SizeKt.m489defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics2, outlinedTextFieldDefaults2.m1517getMinWidthD9Ej5fM(), outlinedTextFieldDefaults2.m1516getMinHeightD9Ej5fM());
                    SolidColor solidColor2 = new SolidColor(textFieldColors2.m1667cursorColorvNxB06k(z6));
                    OutlinedTextFieldKt$$ExternalSyntheticLambda10 outlinedTextFieldKt$$ExternalSyntheticLambda102 = new OutlinedTextFieldKt$$ExternalSyntheticLambda10(0);
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$0 = str;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$1 = z7;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$2 = z9;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$3 = visualTransformation2;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$4 = mutableInteractionSource2;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$5 = z6;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$6 = function210;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$7 = function211;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$8 = function212;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$9 = function22;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$10 = function214;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$11 = function215;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$12 = function216;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$13 = textFieldColors2;
                    outlinedTextFieldKt$$ExternalSyntheticLambda102.f$14 = shape2;
                    VarHandle.storeStoreFence();
                    BasicTextFieldKt.BasicTextField(str, function12, modifierM489defaultMinSizeVpY3zN42, z7, z8, textStyle2, keyboardOptions2, keyboardActions2, z9, i4, i5, visualTransformation2, (Function1) null, mutableInteractionSource2, solidColor2, ComposableLambdaKt.rememberComposableLambda(-1189274459, true, outlinedTextFieldKt$$ExternalSyntheticLambda102, composer2, 54), composer2, 0, 196608, 4096);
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
