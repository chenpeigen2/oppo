package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LazyListState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(((LazyListMeasureResult) this.f$0.getLayoutInfo()).getTotalItemsCount());
    }
}
