package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SecureTextFieldKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ InputTransformation f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ char f$15;
    public /* synthetic */ KeyboardOptions f$16;
    public /* synthetic */ KeyboardActionHandler f$17;
    public /* synthetic */ Function2 f$18;
    public /* synthetic */ Shape f$19;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ TextFieldColors f$20;
    public /* synthetic */ PaddingValues f$21;
    public /* synthetic */ MutableInteractionSource f$22;
    public /* synthetic */ int f$23;
    public /* synthetic */ int f$24;
    public /* synthetic */ int f$25;
    public /* synthetic */ int f$26;
    public /* synthetic */ TextStyle f$3;
    public /* synthetic */ TextFieldLabelPosition f$4;
    public /* synthetic */ Function3 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                TextFieldState textFieldState = this.f$0;
                Modifier modifier = this.f$1;
                boolean z = this.f$2;
                TextStyle textStyle = this.f$3;
                TextFieldLabelPosition textFieldLabelPosition = this.f$4;
                Function3 function3 = this.f$5;
                Function2 function2 = this.f$6;
                Function2 function22 = this.f$7;
                Function2 function23 = this.f$8;
                Function2 function24 = this.f$9;
                Function2 function25 = this.f$10;
                Function2 function26 = this.f$11;
                boolean z2 = this.f$12;
                InputTransformation inputTransformation = this.f$13;
                int i = this.f$14;
                char c = this.f$15;
                KeyboardOptions keyboardOptions = this.f$16;
                KeyboardActionHandler keyboardActionHandler = this.f$17;
                Function2 function27 = this.f$18;
                Shape shape = this.f$19;
                TextFieldColors textFieldColors = this.f$20;
                PaddingValues paddingValues = this.f$21;
                MutableInteractionSource mutableInteractionSource = this.f$22;
                int i2 = this.f$23;
                int i3 = this.f$24;
                int i4 = this.f$25;
                int i5 = this.f$26;
                ((Integer) obj2).intValue();
                SecureTextFieldKt.m1590OutlinedSecureTextFieldXvU6IwQ(textFieldState, modifier, z, textStyle, textFieldLabelPosition, function3, function2, function22, function23, function24, function25, function26, z2, inputTransformation, i, c, keyboardOptions, keyboardActionHandler, function27, shape, textFieldColors, paddingValues, mutableInteractionSource, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                break;
            default:
                TextFieldState textFieldState2 = this.f$0;
                Modifier modifier2 = this.f$1;
                boolean z3 = this.f$2;
                TextStyle textStyle2 = this.f$3;
                TextFieldLabelPosition textFieldLabelPosition2 = this.f$4;
                Function3 function32 = this.f$5;
                Function2 function28 = this.f$6;
                Function2 function29 = this.f$7;
                Function2 function210 = this.f$8;
                Function2 function211 = this.f$9;
                Function2 function212 = this.f$10;
                Function2 function213 = this.f$11;
                boolean z4 = this.f$12;
                InputTransformation inputTransformation2 = this.f$13;
                int i6 = this.f$14;
                char c2 = this.f$15;
                KeyboardOptions keyboardOptions2 = this.f$16;
                KeyboardActionHandler keyboardActionHandler2 = this.f$17;
                Function2 function214 = this.f$18;
                Shape shape2 = this.f$19;
                TextFieldColors textFieldColors2 = this.f$20;
                PaddingValues paddingValues2 = this.f$21;
                MutableInteractionSource mutableInteractionSource2 = this.f$22;
                int i7 = this.f$23;
                int i8 = this.f$24;
                int i9 = this.f$25;
                int i10 = this.f$26;
                ((Integer) obj2).intValue();
                SecureTextFieldKt.m1591SecureTextFieldXvU6IwQ(textFieldState2, modifier2, z3, textStyle2, textFieldLabelPosition2, function32, function28, function29, function210, function211, function212, function213, z4, inputTransformation2, i6, c2, keyboardOptions2, keyboardActionHandler2, function214, shape2, textFieldColors2, paddingValues2, mutableInteractionSource2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i7 | 1), RecomposeScopeImplKt.updateChangedFlags(i8), RecomposeScopeImplKt.updateChangedFlags(i9), i10);
                break;
        }
        return Unit.INSTANCE;
    }
}
