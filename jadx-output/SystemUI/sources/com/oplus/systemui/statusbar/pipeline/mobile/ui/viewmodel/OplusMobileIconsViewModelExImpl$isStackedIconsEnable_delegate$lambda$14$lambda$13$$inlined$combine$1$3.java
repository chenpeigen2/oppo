package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMobileIconsViewModelExImpl$isStackedIconsEnable_delegate$lambda$14$lambda$13$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusMobileIconsViewModelExImpl$isStackedIconsEnable_delegate$lambda$14$lambda$13$$inlined$combine$1$3 oplusMobileIconsViewModelExImpl$isStackedIconsEnable_delegate$lambda$14$lambda$13$$inlined$combine$1$3 = new OplusMobileIconsViewModelExImpl$isStackedIconsEnable_delegate$lambda$14$lambda$13$$inlined$combine$1$3(3, (Continuation) obj3);
        oplusMobileIconsViewModelExImpl$isStackedIconsEnable_delegate$lambda$14$lambda$13$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        oplusMobileIconsViewModelExImpl$isStackedIconsEnable_delegate$lambda$14$lambda$13$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return oplusMobileIconsViewModelExImpl$isStackedIconsEnable_delegate$lambda$14$lambda$13$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (SignalIconModel signalIconModel : (SignalIconModel[]) objArr) {
                if (signalIconModel instanceof SignalIconModel.CellularTypeIconModel.Cellular) {
                    arrayList.add(signalIconModel);
                }
            }
            if (arrayList.size() == 2 && ((SignalIconModel.CellularTypeIconModel.Cellular) arrayList.get(0)).getNumberOfLevels() == ((SignalIconModel.CellularTypeIconModel.Cellular) arrayList.get(1)).getNumberOfLevels()) {
                z = true;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
