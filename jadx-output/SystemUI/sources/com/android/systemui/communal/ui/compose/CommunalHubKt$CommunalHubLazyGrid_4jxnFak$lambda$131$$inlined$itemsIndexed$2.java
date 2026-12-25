package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$2 implements Function2 {
    public /* synthetic */ List $items;
    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda30 $span;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        return GridItemSpan.m557boximpl(((GridItemSpan) this.$span.invoke((LazyGridItemSpanScope) obj, Integer.valueOf(iIntValue), this.$items.get(iIntValue))).packedValue);
    }
}
