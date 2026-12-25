package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StackedMobileIconViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2(StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = stackedMobileIconViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2 stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2 = new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) obj2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((MobileIconViewModelCommon) it.next()).getContentDescription());
            }
            Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
            StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl = this.this$0;
            StackedMobileIconViewModelImpl$special$$inlined$map$4 stackedMobileIconViewModelImpl$special$$inlined$map$4 = new StackedMobileIconViewModelImpl$special$$inlined$map$4(2);
            stackedMobileIconViewModelImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = flowArr;
            stackedMobileIconViewModelImpl$special$$inlined$map$4.this$0 = stackedMobileIconViewModelImpl;
            VarHandle.storeStoreFence();
            StackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1 stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1 = new StackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1(i2);
            stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1.$flowArray$inlined = stackedMobileIconViewModelImpl$special$$inlined$map$4;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1, this) == coroutine_suspended) {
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
