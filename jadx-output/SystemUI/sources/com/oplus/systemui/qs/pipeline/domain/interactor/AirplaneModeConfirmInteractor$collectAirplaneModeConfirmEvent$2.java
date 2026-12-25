package com.oplus.systemui.qs.pipeline.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$2 implements FlowCollector {
    public /* synthetic */ AirplaneModeConfirmInteractor this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        AirplaneModeConfirmInteractor.access$showDialog(this.this$0);
        return Unit.INSTANCE;
    }
}
