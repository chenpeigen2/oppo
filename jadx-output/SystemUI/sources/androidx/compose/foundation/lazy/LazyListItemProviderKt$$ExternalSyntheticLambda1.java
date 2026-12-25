package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyListItemProviderKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ State f$0;
    public /* synthetic */ LazyListState f$1;
    public /* synthetic */ LazyItemScopeImpl f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        State state = this.f$0;
        LazyListState lazyListState = this.f$1;
        LazyItemScopeImpl lazyItemScopeImpl = this.f$2;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) state.getValue();
        return new LazyListItemProviderImpl(lazyListState, lazyListIntervalContent, lazyItemScopeImpl, new NearestRangeKeyIndexMap(lazyListState.getNearestRange$foundation(), lazyListIntervalContent));
    }
}
