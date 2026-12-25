package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldDefaults$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ OutlinedTextFieldDefaults f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ InteractionSource f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ TextFieldColors f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        OutlinedTextFieldDefaults outlinedTextFieldDefaults = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        InteractionSource interactionSource = this.f$3;
        Modifier modifier = this.f$4;
        TextFieldColors textFieldColors = this.f$5;
        Shape shape = this.f$6;
        float f = this.f$7;
        float f2 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).getClass();
        outlinedTextFieldDefaults.m1511Container4EFweAY(z, z2, interactionSource, modifier, textFieldColors, shape, f, f2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
