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
public final /* synthetic */ class AndroidMenu_androidKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ MenuItemColors f$6;
    public /* synthetic */ PaddingValues f$7;
    public /* synthetic */ MutableInteractionSource f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        Function2 function22 = this.f$3;
        Function2 function23 = this.f$4;
        boolean z = this.f$5;
        MenuItemColors menuItemColors = this.f$6;
        PaddingValues paddingValues = this.f$7;
        MutableInteractionSource mutableInteractionSource = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).intValue();
        AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier, function22, function23, z, menuItemColors, paddingValues, mutableInteractionSource, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
