package androidx.compose.material3;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda11 implements Function0 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SearchBarState searchBarState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        if (!SearchBarKt.isExpanded(searchBarState)) {
            BuildersKt.launch$default(coroutineScope, null, null, new SearchBarDefaults$InputField$9$1$1(searchBarState, null), 3);
        }
        return Unit.INSTANCE;
    }
}
