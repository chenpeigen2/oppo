package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ TextFieldValue f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ ImeOptions f$11;
    public /* synthetic */ KeyboardActions f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ boolean f$14;
    public /* synthetic */ Function3 f$15;
    public /* synthetic */ TextFieldScrollerPosition f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ TextStyle f$3;
    public /* synthetic */ VisualTransformation f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ MutableInteractionSource f$6;
    public /* synthetic */ Brush f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldValue textFieldValue = this.f$0;
        Function1 function1 = this.f$1;
        Modifier modifier = this.f$2;
        TextStyle textStyle = this.f$3;
        VisualTransformation visualTransformation = this.f$4;
        Function1 function12 = this.f$5;
        MutableInteractionSource mutableInteractionSource = this.f$6;
        Brush brush = this.f$7;
        boolean z = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ImeOptions imeOptions = this.f$11;
        KeyboardActions keyboardActions = this.f$12;
        boolean z2 = this.f$13;
        boolean z3 = this.f$14;
        Function3 function3 = this.f$15;
        TextFieldScrollerPosition textFieldScrollerPosition = this.f$16;
        int i3 = this.f$17;
        int i4 = this.f$18;
        int i5 = this.f$19;
        ((Integer) obj2).intValue();
        CoreTextFieldKt.CoreTextField(textFieldValue, function1, modifier, textStyle, visualTransformation, function12, mutableInteractionSource, brush, z, i, i2, imeOptions, keyboardActions, z2, z3, function3, textFieldScrollerPosition, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }
}
