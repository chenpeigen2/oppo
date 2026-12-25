package com.oplus.systemui.statusbar.pipeline.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStackedMobileIconViewModelImpl$networkTypeTextInfo_delegate$lambda$9$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusStackedMobileIconViewModelImpl$networkTypeTextInfo_delegate$lambda$9$$inlined$combine$1$3 oplusStackedMobileIconViewModelImpl$networkTypeTextInfo_delegate$lambda$9$$inlined$combine$1$3 = new OplusStackedMobileIconViewModelImpl$networkTypeTextInfo_delegate$lambda$9$$inlined$combine$1$3(3, (Continuation) obj3);
        oplusStackedMobileIconViewModelImpl$networkTypeTextInfo_delegate$lambda$9$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        oplusStackedMobileIconViewModelImpl$networkTypeTextInfo_delegate$lambda$9$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return oplusStackedMobileIconViewModelImpl$networkTypeTextInfo_delegate$lambda$9$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object objFirstOrNull = ArraysKt___ArraysKt.firstOrNull((OplusNetworkTypeTextModel[]) objArr);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(objFirstOrNull, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
