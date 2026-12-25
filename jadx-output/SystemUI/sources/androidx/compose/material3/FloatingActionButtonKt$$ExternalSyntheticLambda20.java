package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FloatingActionButtonKt$$ExternalSyntheticLambda20 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ TextStyle f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Shape f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ long f$7;
    public /* synthetic */ FloatingActionButtonElevation f$8;
    public /* synthetic */ MutableInteractionSource f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        TextStyle textStyle = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        Modifier modifier = this.f$4;
        Shape shape = this.f$5;
        long j = this.f$6;
        long j2 = this.f$7;
        FloatingActionButtonElevation floatingActionButtonElevation = this.f$8;
        MutableInteractionSource mutableInteractionSource = this.f$9;
        Function2 function2 = this.f$10;
        int i = this.f$11;
        int i2 = this.f$12;
        ((Integer) obj2).getClass();
        FloatingActionButtonKt.m1273FloatingActionButtonlFWlFE(function0, textStyle, f, f2, modifier, shape, j, j2, floatingActionButtonElevation, mutableInteractionSource, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
