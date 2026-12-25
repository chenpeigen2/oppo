package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridItemProviderKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ State f$0;
    public /* synthetic */ LazyGridState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        State state = this.f$0;
        LazyGridState lazyGridState = this.f$1;
        LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) state.getValue();
        return new LazyGridItemProviderImpl(lazyGridState, lazyGridIntervalContent, new NearestRangeKeyIndexMap(lazyGridState.getNearestRange$foundation(), lazyGridIntervalContent));
    }
}
