package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda69 implements Function2 {
    public /* synthetic */ Shape f$0;
    public /* synthetic */ SearchBarState f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ SearchBarColors f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Shape shape = this.f$0;
        SearchBarState searchBarState = this.f$1;
        Function2 function2 = this.f$2;
        Modifier modifier = this.f$3;
        SearchBarColors searchBarColors = this.f$4;
        float f = this.f$5;
        float f2 = this.f$6;
        boolean z = this.f$7;
        Function2 function22 = this.f$8;
        int i = this.f$9;
        ((Integer) obj2).intValue();
        SearchBarKt.m1578DockedSearchBarLayoutImpl1tP8Re8(shape, searchBarState, function2, modifier, searchBarColors, f, f2, z, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
