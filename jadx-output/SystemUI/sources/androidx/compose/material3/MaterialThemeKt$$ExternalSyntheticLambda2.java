package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MaterialThemeKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ColorScheme f$0;
    public /* synthetic */ Shapes f$1;
    public /* synthetic */ Typography f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ColorScheme colorScheme = this.f$0;
        Shapes shapes = this.f$1;
        Typography typography = this.f$2;
        Function2 function2 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        MaterialThemeKt.MaterialTheme(colorScheme, shapes, typography, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
