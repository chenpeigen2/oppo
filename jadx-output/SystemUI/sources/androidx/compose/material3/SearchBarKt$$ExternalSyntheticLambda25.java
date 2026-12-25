package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda25 implements Function2 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ SearchBarColors f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SearchBarState searchBarState = this.f$0;
        Function2 function2 = this.f$1;
        Modifier modifier = this.f$2;
        Shape shape = this.f$3;
        SearchBarColors searchBarColors = this.f$4;
        float f = this.f$5;
        float f2 = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        SearchBarKt.m1587SearchBarnbWgWpA(searchBarState, function2, modifier, shape, searchBarColors, f, f2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
