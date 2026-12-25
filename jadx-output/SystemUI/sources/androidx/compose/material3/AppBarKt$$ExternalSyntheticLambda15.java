package androidx.compose.material3;

import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda15 implements Function0 {
    public /* synthetic */ LazyListState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LazyListState lazyListState = this.f$0;
        return Boolean.valueOf(!((LazyListMeasureResult) lazyListState.getLayoutInfo()).getReverseLayout() ? lazyListState.getCanScrollBackward() : lazyListState.getCanScrollForward());
    }
}
