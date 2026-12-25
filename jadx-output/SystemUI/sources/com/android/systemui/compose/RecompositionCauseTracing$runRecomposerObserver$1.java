package com.android.systemui.compose;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class RecompositionCauseTracing$runRecomposerObserver$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecompositionCauseTracing this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecompositionCauseTracing$runRecomposerObserver$1(RecompositionCauseTracing recompositionCauseTracing, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = recompositionCauseTracing;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return RecompositionCauseTracing.access$runRecomposerObserver(this.this$0, this);
    }
}
