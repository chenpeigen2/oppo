package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class AutoAddInteractor$collectAutoAddSignalsForUser$3$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoAddInteractor$collectAutoAddSignalsForUser$3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoAddInteractor$collectAutoAddSignalsForUser$3$emit$1(AutoAddInteractor$collectAutoAddSignalsForUser$3 autoAddInteractor$collectAutoAddSignalsForUser$3, Continuation continuation) {
        super(continuation);
        this.this$0 = autoAddInteractor$collectAutoAddSignalsForUser$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((AutoAddSignal) null, (Continuation) this);
    }
}
