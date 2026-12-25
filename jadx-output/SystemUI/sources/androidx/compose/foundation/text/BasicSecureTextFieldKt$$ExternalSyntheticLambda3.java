package androidx.compose.foundation.text;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicSecureTextFieldKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ TextFieldState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Brush f$10;
    public /* synthetic */ TextFieldDecorator f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ char f$13;
    public /* synthetic */ ScrollState f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ InputTransformation f$4;
    public /* synthetic */ TextStyle f$5;
    public /* synthetic */ KeyboardOptions f$6;
    public /* synthetic */ KeyboardActionHandler f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ MutableInteractionSource f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldState textFieldState = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        InputTransformation inputTransformation = this.f$4;
        TextStyle textStyle = this.f$5;
        KeyboardOptions keyboardOptions = this.f$6;
        KeyboardActionHandler keyboardActionHandler = this.f$7;
        Function2 function2 = this.f$8;
        MutableInteractionSource mutableInteractionSource = this.f$9;
        Brush brush = this.f$10;
        TextFieldDecorator textFieldDecorator = this.f$11;
        int i = this.f$12;
        char c = this.f$13;
        ScrollState scrollState = this.f$14;
        int i2 = this.f$15;
        int i3 = this.f$16;
        int i4 = this.f$17;
        ((Integer) obj2).intValue();
        BasicSecureTextFieldKt.m676BasicSecureTextFieldltb6GB4(textFieldState, modifier, z, z2, inputTransformation, textStyle, keyboardOptions, keyboardActionHandler, function2, mutableInteractionSource, brush, textFieldDecorator, i, c, scrollState, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
