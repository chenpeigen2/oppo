package androidx.compose.material3;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarState$Companion$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SearchBarState searchBarState = (SearchBarState) obj2;
        switch (this.$r8$classId) {
            case 0:
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(searchBarState.getProgress()), Float.valueOf(searchBarState.getContentProgress$material3())});
            default:
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(searchBarState.getProgress()), Float.valueOf(searchBarState.getContentProgress$material3())});
        }
    }
}
