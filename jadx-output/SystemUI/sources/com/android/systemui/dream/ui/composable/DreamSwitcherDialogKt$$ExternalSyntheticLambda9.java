package com.android.systemui.dream.ui.composable;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LazyListState f$0;
    public /* synthetic */ float f$1;

    public /* synthetic */ DreamSwitcherDialogKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r7 = this;
            int r0 = r7.$r8$classId
            r1 = 1073741824(0x40000000, float:2.0)
            r2 = 1
            r3 = 0
            switch(r0) {
                case 0: goto L49;
                default: goto L9;
            }
        L9:
            androidx.compose.foundation.lazy.LazyListState r0 = r7.f$0
            float r7 = r7.f$1
            androidx.compose.foundation.lazy.LazyListLayoutInfo r0 = r0.getLayoutInfo()
            androidx.compose.foundation.lazy.LazyListMeasureResult r0 = (androidx.compose.foundation.lazy.LazyListMeasureResult) r0
            java.util.List r4 = r0.getVisibleItemsInfo()
            java.lang.Object r4 = kotlin.collections.CollectionsKt___CollectionsKt.lastOrNull(r4)
            androidx.compose.foundation.lazy.LazyListItemInfo r4 = (androidx.compose.foundation.lazy.LazyListItemInfo) r4
            if (r4 != 0) goto L20
            goto L43
        L20:
            androidx.compose.foundation.lazy.LazyListMeasuredItem r4 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r4
            int r5 = r4.getIndex()
            int r6 = r0.getTotalItemsCount()
            int r6 = r6 - r2
            if (r5 >= r6) goto L2e
            goto L44
        L2e:
            int r5 = r4.getOffset()
            int r4 = r4.getSize()
            int r4 = r4 + r5
            int r0 = r0.getViewportEndOffset()
            int r4 = r4 - r0
            float r0 = (float) r4
            float r7 = r7 / r1
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 < 0) goto L43
            goto L44
        L43:
            r2 = r3
        L44:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            return r7
        L49:
            androidx.compose.foundation.lazy.LazyListState r0 = r7.f$0
            float r7 = r7.f$1
            int r4 = r0.getFirstVisibleItemIndex()
            if (r4 > 0) goto L5f
            int r0 = r0.getFirstVisibleItemScrollOffset()
            float r0 = (float) r0
            float r7 = r7 / r1
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 < 0) goto L5e
            goto L5f
        L5e:
            r2 = r3
        L5f:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$$ExternalSyntheticLambda9.invoke():java.lang.Object");
    }
}
