package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.window.DialogProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda34 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ DialogProperties f$1;
    public /* synthetic */ Function4 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SearchBarState searchBarState = this.f$0;
                DialogProperties dialogProperties = this.f$1;
                Function4 function4 = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                SearchBarKt.ExpandedFullScreenSearchBarImpl(searchBarState, dialogProperties, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                SearchBarState searchBarState2 = this.f$0;
                DialogProperties dialogProperties2 = this.f$1;
                Function4 function42 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                SearchBarKt.ExpandedFullScreenSearchBarImpl(searchBarState2, dialogProperties2, function42, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
