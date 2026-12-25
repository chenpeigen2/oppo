package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda24 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function0 f$10;
    public /* synthetic */ Function0 f$11;
    public /* synthetic */ String f$12;
    public /* synthetic */ MutableInteractionSource f$13;
    public /* synthetic */ ListItemColors f$14;
    public /* synthetic */ ListItemShapes f$15;
    public /* synthetic */ ListItemElevation f$16;
    public /* synthetic */ PaddingValues f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Alignment.Vertical f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Function2 function2 = this.f$1;
        Function2 function22 = this.f$2;
        Function2 function23 = this.f$3;
        Function2 function24 = this.f$4;
        Function2 function25 = this.f$5;
        Alignment.Vertical vertical = this.f$6;
        boolean z = this.f$7;
        boolean z2 = this.f$8;
        Function1 function1 = this.f$9;
        Function0 function0 = this.f$10;
        Function0 function02 = this.f$11;
        String str = this.f$12;
        MutableInteractionSource mutableInteractionSource = this.f$13;
        ListItemColors listItemColors = this.f$14;
        ListItemShapes listItemShapes = this.f$15;
        ListItemElevation listItemElevation = this.f$16;
        PaddingValues paddingValues = this.f$17;
        int i = this.f$18;
        int i2 = this.f$19;
        ((Integer) obj2).intValue();
        ListItemKt.InteractiveListItem(modifier, function2, function22, function23, function24, function25, vertical, z, z2, function1, function0, function02, str, mutableInteractionSource, listItemColors, listItemShapes, listItemElevation, paddingValues, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
