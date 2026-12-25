package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda17 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ Shape f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ MenuItemColors f$7;
    public /* synthetic */ PaddingValues f$8;
    public /* synthetic */ MutableInteractionSource f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Function2 function2 = this.f$1;
        Shape shape = this.f$2;
        Modifier modifier = this.f$3;
        Function2 function22 = this.f$4;
        Function2 function23 = this.f$5;
        boolean z = this.f$6;
        MenuItemColors menuItemColors = this.f$7;
        PaddingValues paddingValues = this.f$8;
        MutableInteractionSource mutableInteractionSource = this.f$9;
        Function2 function24 = this.f$10;
        int i = this.f$11;
        int i2 = this.f$12;
        int i3 = this.f$13;
        ((Integer) obj2).intValue();
        MenuKt.DropdownMenuItem(function0, function2, shape, modifier, function22, function23, z, menuItemColors, paddingValues, mutableInteractionSource, function24, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
