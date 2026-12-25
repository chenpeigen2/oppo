package com.android.systemui.common.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PagerDotsKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PagerState pagerState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        PagerDotsKt$$ExternalSyntheticLambda1 pagerDotsKt$$ExternalSyntheticLambda1 = new PagerDotsKt$$ExternalSyntheticLambda1(2);
        pagerDotsKt$$ExternalSyntheticLambda1.f$1 = pagerState;
        pagerDotsKt$$ExternalSyntheticLambda1.f$0 = coroutineScope;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.pageLeft(semanticsPropertyReceiver, null, pagerDotsKt$$ExternalSyntheticLambda1);
        PagerDotsKt$$ExternalSyntheticLambda1 pagerDotsKt$$ExternalSyntheticLambda12 = new PagerDotsKt$$ExternalSyntheticLambda1(3);
        pagerDotsKt$$ExternalSyntheticLambda12.f$1 = pagerState;
        pagerDotsKt$$ExternalSyntheticLambda12.f$0 = coroutineScope;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.pageRight(semanticsPropertyReceiver, null, pagerDotsKt$$ExternalSyntheticLambda12);
        SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, "Page " + (pagerState.getSettledPage() + 1) + " of " + pagerState.getPageCount());
        return Unit.INSTANCE;
    }
}
