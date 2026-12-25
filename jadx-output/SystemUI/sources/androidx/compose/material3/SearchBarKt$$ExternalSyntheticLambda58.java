package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda58 implements Function2 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ Dp f$5;
    public /* synthetic */ SearchBarColors f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SearchBarState searchBarState = this.f$0;
        Function2 function2 = this.f$1;
        Modifier modifier = this.f$2;
        Shape shape = this.f$3;
        Shape shape2 = this.f$4;
        Dp dp = this.f$5;
        SearchBarColors searchBarColors = this.f$6;
        float f = this.f$7;
        float f2 = this.f$8;
        Function3 function3 = this.f$9;
        int i = this.f$10;
        ((Integer) obj2).getClass();
        SearchBarKt.m1577DockedSearchBarLayoutgLs90yA(searchBarState, function2, modifier, shape, shape2, dp, searchBarColors, f, f2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
