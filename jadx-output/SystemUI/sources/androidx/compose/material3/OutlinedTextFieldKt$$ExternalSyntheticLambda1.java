package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ VisualTransformation f$14;
    public /* synthetic */ KeyboardOptions f$15;
    public /* synthetic */ KeyboardActions f$16;
    public /* synthetic */ boolean f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ MutableInteractionSource f$20;
    public /* synthetic */ Shape f$21;
    public /* synthetic */ TextFieldColors f$22;
    public /* synthetic */ int f$23;
    public /* synthetic */ int f$24;
    public /* synthetic */ int f$25;
    public /* synthetic */ int f$26;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ TextStyle f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    public /* synthetic */ OutlinedTextFieldKt$$ExternalSyntheticLambda1(int i) {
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
                Function2 function2 = this.f$6;
                Function2 function22 = this.f$7;
                Function2 function23 = this.f$8;
                Function2 function24 = this.f$9;
                Function2 function25 = this.f$10;
                Function2 function26 = this.f$11;
                Function2 function27 = this.f$12;
                boolean z3 = this.f$13;
                VisualTransformation visualTransformation = this.f$14;
                KeyboardOptions keyboardOptions = this.f$15;
                KeyboardActions keyboardActions = this.f$16;
                boolean z4 = this.f$17;
                int i = this.f$18;
                int i2 = this.f$19;
                MutableInteractionSource mutableInteractionSource = this.f$20;
                Shape shape = this.f$21;
                TextFieldColors textFieldColors = this.f$22;
                int i3 = this.f$23;
                int i4 = this.f$24;
                int i5 = this.f$25;
                int i6 = this.f$26;
                ((Integer) obj2).intValue();
                OutlinedTextFieldKt.OutlinedTextField(textFieldValue, function1, modifier, z, z2, textStyle, function2, function22, function23, function24, function25, function26, function27, z3, visualTransformation, keyboardOptions, keyboardActions, z4, i, i2, mutableInteractionSource, shape, textFieldColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
            default:
                String str = (String) this.f$0;
                Function1 function12 = this.f$1;
                Modifier modifier2 = this.f$2;
                boolean z5 = this.f$3;
                boolean z6 = this.f$4;
                TextStyle textStyle2 = this.f$5;
                Function2 function28 = this.f$6;
                Function2 function29 = this.f$7;
                Function2 function210 = this.f$8;
                Function2 function211 = this.f$9;
                Function2 function212 = this.f$10;
                Function2 function213 = this.f$11;
                Function2 function214 = this.f$12;
                boolean z7 = this.f$13;
                VisualTransformation visualTransformation2 = this.f$14;
                KeyboardOptions keyboardOptions2 = this.f$15;
                KeyboardActions keyboardActions2 = this.f$16;
                boolean z8 = this.f$17;
                int i7 = this.f$18;
                int i8 = this.f$19;
                MutableInteractionSource mutableInteractionSource2 = this.f$20;
                Shape shape2 = this.f$21;
                TextFieldColors textFieldColors2 = this.f$22;
                int i9 = this.f$23;
                int i10 = this.f$24;
                int i11 = this.f$25;
                int i12 = this.f$26;
                ((Integer) obj2).intValue();
                OutlinedTextFieldKt.OutlinedTextField(str, function12, modifier2, z5, z6, textStyle2, function28, function29, function210, function211, function212, function213, function214, z7, visualTransformation2, keyboardOptions2, keyboardActions2, z8, i7, i8, mutableInteractionSource2, shape2, textFieldColors2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i9 | 1), RecomposeScopeImplKt.updateChangedFlags(i10), RecomposeScopeImplKt.updateChangedFlags(i11), i12);
                break;
        }
        return Unit.INSTANCE;
    }
}
