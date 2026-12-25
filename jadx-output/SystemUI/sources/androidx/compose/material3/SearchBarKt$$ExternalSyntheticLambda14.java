package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda14 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SearchBarKt$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case 0:
                int iIntValue = num.intValue();
                composer.startReplaceGroup(-685482430);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-685482430, iIntValue, -1, "androidx.compose.material3.ExpandedFullScreenContainedSearchBar.<anonymous> (SearchBar.kt:550)");
                }
                WindowInsets fullScreenWindowInsets = SearchBarDefaults.INSTANCE.getFullScreenWindowInsets(composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return fullScreenWindowInsets;
            default:
                int iIntValue2 = num.intValue();
                composer.startReplaceGroup(-2028768625);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2028768625, iIntValue2, -1, "androidx.compose.material3.ExpandedFullScreenSearchBar.<anonymous> (SearchBar.kt:619)");
                }
                WindowInsets fullScreenWindowInsets2 = SearchBarDefaults.INSTANCE.getFullScreenWindowInsets(composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return fullScreenWindowInsets2;
        }
    }
}
