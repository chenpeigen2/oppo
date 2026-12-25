package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldDefaults$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ TextFieldDefaults f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ Function2 f$13;
    public /* synthetic */ Function2 f$14;
    public /* synthetic */ Shape f$15;
    public /* synthetic */ TextFieldColors f$16;
    public /* synthetic */ PaddingValues f$17;
    public /* synthetic */ Function2 f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ int f$20;
    public /* synthetic */ int f$21;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ VisualTransformation f$5;
    public /* synthetic */ InteractionSource f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldDefaults textFieldDefaults = this.f$0;
        String str = this.f$1;
        Function2 function2 = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        VisualTransformation visualTransformation = this.f$5;
        InteractionSource interactionSource = this.f$6;
        boolean z3 = this.f$7;
        Function2 function22 = this.f$8;
        Function2 function23 = this.f$9;
        Function2 function24 = this.f$10;
        Function2 function25 = this.f$11;
        Function2 function26 = this.f$12;
        Function2 function27 = this.f$13;
        Function2 function28 = this.f$14;
        Shape shape = this.f$15;
        TextFieldColors textFieldColors = this.f$16;
        PaddingValues paddingValues = this.f$17;
        Function2 function29 = this.f$18;
        int i = this.f$19;
        int i2 = this.f$20;
        int i3 = this.f$21;
        ((Integer) obj2).getClass();
        textFieldDefaults.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z3, function22, function23, function24, function25, function26, function27, function28, shape, textFieldColors, paddingValues, function29, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
