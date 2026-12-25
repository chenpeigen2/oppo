package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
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
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ TextFieldState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ InputTransformation f$14;
    public /* synthetic */ KeyboardOptions f$16;
    public /* synthetic */ KeyboardActionHandler f$17;
    public /* synthetic */ TextFieldLineLimits f$18;
    public /* synthetic */ Function2 f$19;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ ScrollState f$20;
    public /* synthetic */ Shape f$21;
    public /* synthetic */ TextFieldColors f$22;
    public /* synthetic */ PaddingValues f$23;
    public /* synthetic */ MutableInteractionSource f$24;
    public /* synthetic */ int f$25;
    public /* synthetic */ int f$26;
    public /* synthetic */ int f$27;
    public /* synthetic */ int f$28;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ TextStyle f$4;
    public /* synthetic */ TextFieldLabelPosition f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldState textFieldState = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        TextStyle textStyle = this.f$4;
        TextFieldLabelPosition textFieldLabelPosition = this.f$5;
        Function3 function3 = this.f$6;
        Function2 function2 = this.f$7;
        Function2 function22 = this.f$8;
        Function2 function23 = this.f$9;
        Function2 function24 = this.f$10;
        Function2 function25 = this.f$11;
        Function2 function26 = this.f$12;
        boolean z3 = this.f$13;
        InputTransformation inputTransformation = this.f$14;
        KeyboardOptions keyboardOptions = this.f$16;
        KeyboardActionHandler keyboardActionHandler = this.f$17;
        TextFieldLineLimits textFieldLineLimits = this.f$18;
        Function2 function27 = this.f$19;
        ScrollState scrollState = this.f$20;
        Shape shape = this.f$21;
        TextFieldColors textFieldColors = this.f$22;
        PaddingValues paddingValues = this.f$23;
        MutableInteractionSource mutableInteractionSource = this.f$24;
        int i = this.f$25;
        int i2 = this.f$26;
        int i3 = this.f$27;
        int i4 = this.f$28;
        ((Integer) obj2).intValue();
        OutlinedTextFieldKt.OutlinedTextField(textFieldState, modifier, z, z2, textStyle, textFieldLabelPosition, function3, function2, function22, function23, function24, function25, function26, z3, inputTransformation, null, keyboardOptions, keyboardActionHandler, textFieldLineLimits, function27, scrollState, shape, textFieldColors, paddingValues, mutableInteractionSource, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
