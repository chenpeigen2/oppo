package androidx.compose.foundation.pager;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutPagerKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PagerState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int pageCount;
        int i = this.$r8$classId;
        PagerState pagerState = this.f$0;
        switch (i) {
            case 0:
                pageCount = pagerState.getPageCount();
                break;
            default:
                pageCount = pagerState.getPageCount();
                break;
        }
        return Integer.valueOf(pageCount);
    }
}
