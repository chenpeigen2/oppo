package androidx.compose.foundation.pager;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PagerState$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PagerState f$0;

    public /* synthetic */ PagerState$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i$r8$lambda$iYVODT2LRFvRnKeTgJ2rwlIR9FM;
        int i = this.$r8$classId;
        PagerState pagerState = this.f$0;
        switch (i) {
            case 0:
                i$r8$lambda$iYVODT2LRFvRnKeTgJ2rwlIR9FM = PagerState.settledPage_delegate$lambda$0(pagerState);
                break;
            case 1:
                i$r8$lambda$iYVODT2LRFvRnKeTgJ2rwlIR9FM = PagerState.$r8$lambda$iYVODT2LRFvRnKeTgJ2rwlIR9FM(pagerState);
                break;
            default:
                i$r8$lambda$iYVODT2LRFvRnKeTgJ2rwlIR9FM = pagerState.getPageCount();
                break;
        }
        return Integer.valueOf(i$r8$lambda$iYVODT2LRFvRnKeTgJ2rwlIR9FM);
    }
}
