package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda45 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ PopupProperties f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SearchBarState searchBarState = this.f$0;
                PopupProperties popupProperties = this.f$1;
                long j = this.f$2;
                Function3 function3 = this.f$3;
                int i = this.f$4;
                ((Integer) obj2).intValue();
                SearchBarKt.m1580ExpandedDockedSearchBarImplFNF3uiM(searchBarState, popupProperties, j, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                SearchBarState searchBarState2 = this.f$0;
                PopupProperties popupProperties2 = this.f$1;
                long j2 = this.f$2;
                Function3 function32 = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                SearchBarKt.m1580ExpandedDockedSearchBarImplFNF3uiM(searchBarState2, popupProperties2, j2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
