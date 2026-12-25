package com.oplus.systemui.qs.pipeline.domain.interactor;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AirplaneModeConfirmInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$1(AirplaneModeConfirmInteractor airplaneModeConfirmInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = airplaneModeConfirmInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AirplaneModeConfirmInteractor.access$collectAirplaneModeConfirmEvent(this.this$0, this);
    }
}
