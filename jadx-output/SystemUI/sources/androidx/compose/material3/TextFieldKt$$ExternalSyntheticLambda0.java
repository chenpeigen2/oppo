package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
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
public final /* synthetic */ class TextFieldKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ VisualTransformation f$13;
    public /* synthetic */ MutableInteractionSource f$14;
    public /* synthetic */ Function2 f$15;
    public /* synthetic */ Function2 f$16;
    public /* synthetic */ Function2 f$17;
    public /* synthetic */ Function2 f$18;
    public /* synthetic */ Function2 f$19;
    public /* synthetic */ TextFieldColors f$2;
    public /* synthetic */ Function2 f$20;
    public /* synthetic */ Function2 f$21;
    public /* synthetic */ Shape f$22;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ TextStyle f$7;
    public /* synthetic */ KeyboardOptions f$8;
    public /* synthetic */ KeyboardActions f$9;

    public /* synthetic */ TextFieldKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2;
        Function2 function22;
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                boolean z = this.f$1;
                TextFieldColors textFieldColors = this.f$2;
                TextFieldValue textFieldValue = (TextFieldValue) this.f$3;
                Function1 function1 = this.f$4;
                boolean z2 = this.f$5;
                boolean z3 = this.f$6;
                TextStyle textStyle = this.f$7;
                KeyboardOptions keyboardOptions = this.f$8;
                KeyboardActions keyboardActions = this.f$9;
                boolean z4 = this.f$10;
                int i = this.f$11;
                int i2 = this.f$12;
                VisualTransformation visualTransformation = this.f$13;
                MutableInteractionSource mutableInteractionSource = this.f$14;
                Function2 function23 = this.f$15;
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
                        ComposerKt.traceEventStart(-306109195, iIntValue, -1, "androidx.compose.material3.TextField.<anonymous> (TextField.kt:605)");
                    } else {
                        function2 = function26;
                    }
                    Modifier modifierDefaultErrorSemantics = TextFieldImplKt.defaultErrorSemantics(modifier, z, Strings_androidKt.m1938getString2EP1pXo(R.string.default_error_message, composer, 0));
                    TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
                    Modifier modifierM489defaultMinSizeVpY3zN4 = SizeKt.m489defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics, textFieldDefaults.m1724getMinWidthD9Ej5fM(), textFieldDefaults.m1723getMinHeightD9Ej5fM());
                    SolidColor solidColor = new SolidColor(textFieldColors.m1667cursorColorvNxB06k(z));
                    TextFieldKt$$ExternalSyntheticLambda8 textFieldKt$$ExternalSyntheticLambda8 = new TextFieldKt$$ExternalSyntheticLambda8(1);
                    textFieldKt$$ExternalSyntheticLambda8.f$0 = textFieldValue;
                    textFieldKt$$ExternalSyntheticLambda8.f$1 = z2;
                    textFieldKt$$ExternalSyntheticLambda8.f$2 = z4;
                    textFieldKt$$ExternalSyntheticLambda8.f$3 = visualTransformation;
                    textFieldKt$$ExternalSyntheticLambda8.f$4 = mutableInteractionSource;
                    textFieldKt$$ExternalSyntheticLambda8.f$5 = z;
                    textFieldKt$$ExternalSyntheticLambda8.f$6 = function23;
                    textFieldKt$$ExternalSyntheticLambda8.f$7 = function24;
                    textFieldKt$$ExternalSyntheticLambda8.f$8 = function25;
                    textFieldKt$$ExternalSyntheticLambda8.f$9 = function2;
                    textFieldKt$$ExternalSyntheticLambda8.f$10 = function27;
                    textFieldKt$$ExternalSyntheticLambda8.f$11 = function28;
                    textFieldKt$$ExternalSyntheticLambda8.f$12 = function29;
                    textFieldKt$$ExternalSyntheticLambda8.f$13 = shape;
                    textFieldKt$$ExternalSyntheticLambda8.f$14 = textFieldColors;
                    VarHandle.storeStoreFence();
                    BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifierM489defaultMinSizeVpY3zN4, z2, z3, textStyle, keyboardOptions, keyboardActions, z4, i, i2, visualTransformation, (Function1) null, mutableInteractionSource, solidColor, ComposableLambdaKt.rememberComposableLambda(-609710734, true, textFieldKt$$ExternalSyntheticLambda8, composer, 54), composer, 0, 196608, 4096);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Modifier modifier2 = this.f$0;
                boolean z5 = this.f$1;
                TextFieldColors textFieldColors2 = this.f$2;
                String str = (String) this.f$3;
                Function1 function12 = this.f$4;
                boolean z6 = this.f$5;
                boolean z7 = this.f$6;
                TextStyle textStyle2 = this.f$7;
                KeyboardOptions keyboardOptions2 = this.f$8;
                KeyboardActions keyboardActions2 = this.f$9;
                boolean z8 = this.f$10;
                int i3 = this.f$11;
                int i4 = this.f$12;
                VisualTransformation visualTransformation2 = this.f$13;
                MutableInteractionSource mutableInteractionSource2 = this.f$14;
                Function2 function210 = this.f$15;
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
                        ComposerKt.traceEventStart(1459735400, iIntValue2, -1, "androidx.compose.material3.TextField.<anonymous> (TextField.kt:455)");
                    } else {
                        function22 = function213;
                    }
                    Modifier modifierDefaultErrorSemantics2 = TextFieldImplKt.defaultErrorSemantics(modifier2, z5, Strings_androidKt.m1938getString2EP1pXo(R.string.default_error_message, composer2, 0));
                    TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.INSTANCE;
                    Modifier modifierM489defaultMinSizeVpY3zN42 = SizeKt.m489defaultMinSizeVpY3zN4(modifierDefaultErrorSemantics2, textFieldDefaults2.m1724getMinWidthD9Ej5fM(), textFieldDefaults2.m1723getMinHeightD9Ej5fM());
                    SolidColor solidColor2 = new SolidColor(textFieldColors2.m1667cursorColorvNxB06k(z5));
                    TextFieldKt$$ExternalSyntheticLambda8 textFieldKt$$ExternalSyntheticLambda82 = new TextFieldKt$$ExternalSyntheticLambda8(0);
                    textFieldKt$$ExternalSyntheticLambda82.f$0 = str;
                    textFieldKt$$ExternalSyntheticLambda82.f$1 = z6;
                    textFieldKt$$ExternalSyntheticLambda82.f$2 = z8;
                    textFieldKt$$ExternalSyntheticLambda82.f$3 = visualTransformation2;
                    textFieldKt$$ExternalSyntheticLambda82.f$4 = mutableInteractionSource2;
                    textFieldKt$$ExternalSyntheticLambda82.f$5 = z5;
                    textFieldKt$$ExternalSyntheticLambda82.f$6 = function210;
                    textFieldKt$$ExternalSyntheticLambda82.f$7 = function211;
                    textFieldKt$$ExternalSyntheticLambda82.f$8 = function212;
                    textFieldKt$$ExternalSyntheticLambda82.f$9 = function22;
                    textFieldKt$$ExternalSyntheticLambda82.f$10 = function214;
                    textFieldKt$$ExternalSyntheticLambda82.f$11 = function215;
                    textFieldKt$$ExternalSyntheticLambda82.f$12 = function216;
                    textFieldKt$$ExternalSyntheticLambda82.f$13 = shape2;
                    textFieldKt$$ExternalSyntheticLambda82.f$14 = textFieldColors2;
                    VarHandle.storeStoreFence();
                    BasicTextFieldKt.BasicTextField(str, function12, modifierM489defaultMinSizeVpY3zN42, z6, z7, textStyle2, keyboardOptions2, keyboardActions2, z8, i3, i4, visualTransformation2, (Function1) null, mutableInteractionSource2, solidColor2, ComposableLambdaKt.rememberComposableLambda(1451491557, true, textFieldKt$$ExternalSyntheticLambda82, composer2, 54), composer2, 0, 196608, 4096);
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
