package com.android.systemui.common.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PagerDotsKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ PagerState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default(this.f$0, null, null, new PagerDotsKt$PagerDots$3$1$1$1(this.f$1, null), 3);
                return Unit.INSTANCE;
            case 1:
                BuildersKt.launch$default(this.f$0, null, null, new PagerDotsKt$PagerDots$3$5$1$1(this.f$1, null), 3);
                return Unit.INSTANCE;
            case 2:
                PagerState pagerState = this.f$1;
                CoroutineScope coroutineScope = this.f$0;
                if (pagerState.getCanScrollBackward()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new PagerDotsKt$pagerDotsSemantics$1$1$1(pagerState, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                PagerState pagerState2 = this.f$1;
                CoroutineScope coroutineScope2 = this.f$0;
                if (pagerState2.getCanScrollForward()) {
                    BuildersKt.launch$default(coroutineScope2, null, null, new PagerDotsKt$pagerDotsSemantics$1$2$1(pagerState2, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
