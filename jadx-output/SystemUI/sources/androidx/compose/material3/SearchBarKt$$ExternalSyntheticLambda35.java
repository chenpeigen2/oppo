package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda35 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SearchBarKt$$ExternalSyntheticLambda35(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default((CoroutineScope) this.f$0, null, null, new SearchBarKt$ExpandedFullScreenSearchBarImpl$2$1$1((SearchBarState) this.f$1, null), 3);
                return Unit.INSTANCE;
            case 1:
                BuildersKt.launch$default((CoroutineScope) this.f$0, null, null, new SearchBarKt$ExpandedDockedSearchBarImpl$onDismiss$1$1$1((SearchBarState) this.f$1, null), 3);
                return Unit.INSTANCE;
            case 2:
                BuildersKt.launch$default((CoroutineScope) this.f$0, null, null, new SearchBarKt$DockedSearchBarLayoutImpl$1$1$1((SearchBarState) this.f$1, null), 3);
                return Unit.INSTANCE;
            default:
                SearchBarScrollBehavior searchBarScrollBehavior = (SearchBarScrollBehavior) this.f$0;
                AppBarWithSearchColors appBarWithSearchColors = (AppBarWithSearchColors) this.f$1;
                float f = (searchBarScrollBehavior != null ? SearchBarKt.overlappedFraction(searchBarScrollBehavior) : 0.0f) > 0.01f ? 1.0f : 0.0f;
                return new Pair(Color.m2994boximpl(SearchBarKt.appBarContainerColor(appBarWithSearchColors, f)), Color.m2994boximpl(SearchBarKt.searchBarContainerColor(appBarWithSearchColors, f)));
        }
    }
}
