package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda32 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ SearchBarColors f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ Function3 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        boolean z = this.f$1;
        Function1 function1 = this.f$2;
        Modifier modifier = this.f$3;
        Shape shape = this.f$4;
        SearchBarColors searchBarColors = this.f$5;
        float f = this.f$6;
        float f2 = this.f$7;
        Function3 function3 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).intValue();
        SearchBarKt.m1575DockedSearchBarEQC0FA8(function2, z, function1, modifier, shape, searchBarColors, f, f2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
