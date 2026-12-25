package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function f$1;
    public /* synthetic */ PaddingValues f$10;
    public /* synthetic */ MutableInteractionSource f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ MenuItemShapes f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ MenuItemColors f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Function1 function1 = (Function1) this.f$1;
                Function2 function2 = this.f$2;
                MenuItemShapes menuItemShapes = this.f$3;
                Modifier modifier = this.f$4;
                Function2 function22 = this.f$5;
                Function2 function23 = this.f$6;
                Function2 function24 = this.f$7;
                boolean z2 = this.f$8;
                MenuItemColors menuItemColors = this.f$9;
                PaddingValues paddingValues = this.f$10;
                MutableInteractionSource mutableInteractionSource = this.f$11;
                Function2 function25 = this.f$12;
                int i = this.f$13;
                int i2 = this.f$14;
                int i3 = this.f$15;
                ((Integer) obj2).intValue();
                MenuKt.DropdownMenuItem(z, function1, function2, menuItemShapes, modifier, function22, function23, function24, z2, menuItemColors, paddingValues, mutableInteractionSource, function25, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                break;
            default:
                boolean z3 = this.f$0;
                Function0 function0 = (Function0) this.f$1;
                Function2 function26 = this.f$2;
                MenuItemShapes menuItemShapes2 = this.f$3;
                Modifier modifier2 = this.f$4;
                Function2 function27 = this.f$5;
                Function2 function28 = this.f$6;
                Function2 function29 = this.f$7;
                boolean z4 = this.f$8;
                MenuItemColors menuItemColors2 = this.f$9;
                PaddingValues paddingValues2 = this.f$10;
                MutableInteractionSource mutableInteractionSource2 = this.f$11;
                Function2 function210 = this.f$12;
                int i4 = this.f$13;
                int i5 = this.f$14;
                int i6 = this.f$15;
                ((Integer) obj2).intValue();
                MenuKt.DropdownMenuItem(z3, function0, function26, menuItemShapes2, modifier2, function27, function28, function29, z4, menuItemColors2, paddingValues2, mutableInteractionSource2, function210, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
