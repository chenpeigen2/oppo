package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Shape f$0;
    public /* synthetic */ SearchBarColors f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Shape shape = this.f$0;
        SearchBarColors searchBarColors = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1304392981, iIntValue, -1, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:3056)");
            }
            SurfaceKt.m1638SurfaceT9BRK9s(null, shape, searchBarColors.m1563getContainerColor0d7_KjU(), ColorSchemeKt.m1205contentColorForek8zF_U(searchBarColors.m1563getContainerColor0d7_KjU(), composer, 0), f, f2, null, ComposableSingletons$SearchBarKt.INSTANCE.getLambda$1165377840$material3(), composer, 12582912, 65);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
