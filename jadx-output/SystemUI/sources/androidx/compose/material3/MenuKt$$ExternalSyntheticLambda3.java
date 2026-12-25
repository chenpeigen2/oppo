package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ MenuItemShapes f$10;
    public /* synthetic */ PaddingValues f$11;
    public /* synthetic */ MutableInteractionSource f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ MenuItemColors f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Function0 function0 = this.f$1;
        Function2 function2 = this.f$2;
        Modifier modifier = this.f$3;
        Function2 function22 = this.f$4;
        Function2 function23 = this.f$5;
        Function2 function24 = this.f$6;
        Function2 function25 = this.f$7;
        boolean z2 = this.f$8;
        MenuItemColors menuItemColors = this.f$9;
        MenuItemShapes menuItemShapes = this.f$10;
        PaddingValues paddingValues = this.f$11;
        MutableInteractionSource mutableInteractionSource = this.f$12;
        int i = this.f$13;
        int i2 = this.f$14;
        ((Integer) obj2).intValue();
        MenuKt.DropdownMenuItemContent(z, function0, function2, modifier, function22, function23, function24, function25, z2, menuItemColors, menuItemShapes, paddingValues, mutableInteractionSource, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
