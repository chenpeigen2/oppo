package com.android.systemui.qs.pipeline.domain.interactor;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class AutoAddInteractor$collectAutoAddSignalsForUser$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoAddInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoAddInteractor$collectAutoAddSignalsForUser$1(AutoAddInteractor autoAddInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = autoAddInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AutoAddInteractor.access$collectAutoAddSignalsForUser(this.this$0, null, 0, this);
    }
}
