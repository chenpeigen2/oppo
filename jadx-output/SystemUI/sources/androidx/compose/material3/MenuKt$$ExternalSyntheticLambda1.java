package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ MenuGroupShapes f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ long f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ BorderStroke f$5;
    public /* synthetic */ PaddingValues f$6;
    public /* synthetic */ MutableInteractionSource f$7;
    public /* synthetic */ Function3 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MenuGroupShapes menuGroupShapes = this.f$0;
        Modifier modifier = this.f$1;
        long j = this.f$2;
        float f = this.f$3;
        float f2 = this.f$4;
        BorderStroke borderStroke = this.f$5;
        PaddingValues paddingValues = this.f$6;
        MutableInteractionSource mutableInteractionSource = this.f$7;
        Function3 function3 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).intValue();
        MenuKt.m1505DropdownMenuGroupBfByrIA(menuGroupShapes, modifier, j, f, f2, borderStroke, paddingValues, mutableInteractionSource, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
