package androidx.compose.foundation.pager;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PagerKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                PagerState pagerState = this.f$0;
                CoroutineScope coroutineScope = this.f$1;
                if (pagerState.getCanScrollBackward()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1(pagerState, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                PagerState pagerState2 = this.f$0;
                CoroutineScope coroutineScope2 = this.f$1;
                if (pagerState2.getCanScrollForward()) {
                    BuildersKt.launch$default(coroutineScope2, null, null, new PagerKt$pagerSemantics$performForwardPaging$1(pagerState2, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                PagerState pagerState3 = this.f$0;
                CoroutineScope coroutineScope3 = this.f$1;
                if (pagerState3.getCanScrollBackward()) {
                    BuildersKt.launch$default(coroutineScope3, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1(pagerState3, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                PagerState pagerState4 = this.f$0;
                CoroutineScope coroutineScope4 = this.f$1;
                if (pagerState4.getCanScrollForward()) {
                    BuildersKt.launch$default(coroutineScope4, null, null, new PagerKt$pagerSemantics$performForwardPaging$1(pagerState4, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
