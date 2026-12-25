package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ VisualTransformation f$11;
    public /* synthetic */ Function1 f$12;
    public /* synthetic */ MutableInteractionSource f$13;
    public /* synthetic */ Brush f$14;
    public /* synthetic */ Function3 f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ TextStyle f$5;
    public /* synthetic */ KeyboardOptions f$6;
    public /* synthetic */ KeyboardActions f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ int f$9;

    public /* synthetic */ BasicTextFieldKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                TextFieldValue textFieldValue = (TextFieldValue) this.f$0;
                Function1 function1 = this.f$1;
                Modifier modifier = this.f$2;
                boolean z = this.f$3;
                boolean z2 = this.f$4;
                TextStyle textStyle = this.f$5;
                KeyboardOptions keyboardOptions = this.f$6;
                KeyboardActions keyboardActions = this.f$7;
                boolean z3 = this.f$8;
                int i = this.f$9;
                int i2 = this.f$10;
                VisualTransformation visualTransformation = this.f$11;
                Function1 function12 = this.f$12;
                MutableInteractionSource mutableInteractionSource = this.f$13;
                Brush brush = this.f$14;
                Function3 function3 = this.f$15;
                int i3 = this.f$16;
                int i4 = this.f$17;
                int i5 = this.f$18;
                ((Integer) obj2).intValue();
                BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i, i2, visualTransformation, function12, mutableInteractionSource, brush, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                break;
            default:
                String str = (String) this.f$0;
                Function1 function13 = this.f$1;
                Modifier modifier2 = this.f$2;
                boolean z4 = this.f$3;
                boolean z5 = this.f$4;
                TextStyle textStyle2 = this.f$5;
                KeyboardOptions keyboardOptions2 = this.f$6;
                KeyboardActions keyboardActions2 = this.f$7;
                boolean z6 = this.f$8;
                int i6 = this.f$9;
                int i7 = this.f$10;
                VisualTransformation visualTransformation2 = this.f$11;
                Function1 function14 = this.f$12;
                MutableInteractionSource mutableInteractionSource2 = this.f$13;
                Brush brush2 = this.f$14;
                Function3 function32 = this.f$15;
                int i8 = this.f$16;
                int i9 = this.f$17;
                int i10 = this.f$18;
                ((Integer) obj2).intValue();
                BasicTextFieldKt.BasicTextField(str, function13, modifier2, z4, z5, textStyle2, keyboardOptions2, keyboardActions2, z6, i6, i7, visualTransformation2, function14, mutableInteractionSource2, brush2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i8 | 1), RecomposeScopeImplKt.updateChangedFlags(i9), i10);
                break;
        }
        return Unit.INSTANCE;
    }
}
