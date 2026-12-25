package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LazyGridState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int maxSpan;
        int i = this.$r8$classId;
        LazyGridState lazyGridState = this.f$0;
        switch (i) {
            case 0:
                maxSpan = lazyGridState.getLayoutInfo().getMaxSpan();
                break;
            default:
                maxSpan = (int) (lazyGridState.getLayoutInfo().mo563getViewportSizeYbymL2g() & 4294967295L);
                break;
        }
        return Integer.valueOf(maxSpan);
    }
}
